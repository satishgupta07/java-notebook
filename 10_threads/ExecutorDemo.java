package threads;

// ============================================================
// CONCEPT: ExecutorService & CompletableFuture
// ============================================================
// Creating raw Thread objects is low-level and wasteful.
// ExecutorService manages a pool of reusable threads.
// CompletableFuture builds asynchronous pipelines without
// blocking, and supports chaining, combining, and error handling.
// ============================================================

import java.util.List;
import java.util.concurrent.*;

public class ExecutorDemo {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

        // ══ ExecutorService ═══════════════════════════════════

        // ── Fixed thread pool ─────────────────────────────────
        // Always keeps exactly N threads alive, queues excess tasks
        ExecutorService fixed = Executors.newFixedThreadPool(3);

        System.out.println("-- Fixed thread pool (3 threads, 6 tasks) --");
        for (int i = 1; i <= 6; i++) {
            final int taskId = i;
            fixed.submit(() -> {
                System.out.println("  Task " + taskId + " on " + Thread.currentThread().getName());
                try { Thread.sleep(100); } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        fixed.shutdown();                        // no new tasks accepted
        fixed.awaitTermination(5, TimeUnit.SECONDS); // wait until all tasks done

        // ── Cached thread pool ────────────────────────────────
        // Creates threads on demand, reuses idle ones, kills idle threads after 60s
        // Good for many short-lived tasks; dangerous for CPU-bound work (can spawn too many)
        ExecutorService cached = Executors.newCachedThreadPool();
        System.out.println("\n-- Cached thread pool --");
        for (int i = 1; i <= 4; i++) {
            final int id = i;
            cached.submit(() -> System.out.println("  Cached task " + id));
        }
        cached.shutdown();
        cached.awaitTermination(5, TimeUnit.SECONDS);

        // ── Single thread executor ────────────────────────────
        // One thread only; tasks run sequentially in submission order
        // Useful when you need ordered, serial execution without raw threads
        ExecutorService single = Executors.newSingleThreadExecutor();
        System.out.println("\n-- Single thread executor (sequential) --");
        for (int i = 1; i <= 4; i++) {
            final int id = i;
            single.submit(() -> System.out.println("  Serial task " + id));
        }
        single.shutdown();
        single.awaitTermination(5, TimeUnit.SECONDS);

        // ── submit() returns Future<T> ────────────────────────
        // Future represents a computation that will complete in the future
        ExecutorService pool = Executors.newFixedThreadPool(2);

        System.out.println("\n-- Future<T> --");
        Future<Integer> futureResult = pool.submit(() -> {
            Thread.sleep(200);          // simulate work
            return 42;
        });

        System.out.println("Future done? " + futureResult.isDone());   // → false (still running)
        int value = futureResult.get();  // BLOCKS until the result is ready
        System.out.println("Future done? " + futureResult.isDone());   // → true
        System.out.println("Result: " + value);                        // → 42

        // Submit multiple Callables and wait for all
        Callable<String> task1 = () -> { Thread.sleep(150); return "first";  };
        Callable<String> task2 = () -> { Thread.sleep( 50); return "second"; };
        Callable<String> task3 = () -> { Thread.sleep(100); return "third";  };

        List<Future<String>> futures = pool.invokeAll(List.of(task1, task2, task3));
        System.out.println("\ninvokeAll results (in submission order):");
        for (Future<String> f : futures) {
            System.out.println("  " + f.get()); // → first, second, third
        }

        // ── shutdown vs shutdownNow ───────────────────────────
        // shutdown()     → stops accepting new tasks; waits for running tasks to finish
        // shutdownNow()  → tries to cancel running tasks (sends interrupt); returns unstarted
        pool.shutdown();
        // pool.shutdownNow(); // more aggressive — use when you need immediate stop

        // ══ CompletableFuture ═════════════════════════════════
        System.out.println("\n-- CompletableFuture --");

        // ── supplyAsync — start async computation ─────────────
        CompletableFuture<String> cf = CompletableFuture.supplyAsync(() -> {
            // Runs on ForkJoinPool.commonPool() by default
            return "raw data";
        });

        // ── thenApply — transform result (like map) ───────────
        CompletableFuture<String> upper = cf.thenApply(String::toUpperCase);
        System.out.println("thenApply: " + upper.get());               // → RAW DATA

        // ── thenAccept — consume result (no return) ───────────
        CompletableFuture<Void> consumer = upper.thenAccept(s ->
            System.out.println("thenAccept: received = " + s)
        );
        consumer.get(); // wait for it

        // ── Chaining ─────────────────────────────────────────
        String result = CompletableFuture
            .supplyAsync(() -> "  hello world  ")       // async supply
            .thenApply(String::trim)                    // transform
            .thenApply(String::toUpperCase)             // transform
            .get();
        System.out.println("Chained: " + result);       // → HELLO WORLD

        // ── thenCombine — combine two independent futures ─────
        CompletableFuture<Integer> price    = CompletableFuture.supplyAsync(() -> 100);
        CompletableFuture<Integer> discount = CompletableFuture.supplyAsync(() -> 20);

        CompletableFuture<Integer> finalPrice = price.thenCombine(
            discount,
            (p, d) -> p - d         // combine function: runs when BOTH are done
        );
        System.out.println("Final price: " + finalPrice.get());        // → 80

        // ── exceptionally — error handling ───────────────────
        CompletableFuture<String> failing = CompletableFuture
            .supplyAsync(() -> {
                if (true) throw new RuntimeException("something went wrong");
                return "ok";
            })
            .exceptionally(ex -> "fallback: " + ex.getMessage());

        System.out.println("Exceptional: " + failing.get());           // → fallback: something went wrong

        // ── thenCompose — flat-map (avoids CompletableFuture<CompletableFuture<T>>) ──
        CompletableFuture<String> composed = CompletableFuture
            .supplyAsync(() -> "user123")
            .thenCompose(userId -> CompletableFuture.supplyAsync(
                () -> "Profile of " + userId   // simulates async DB lookup
            ));
        System.out.println("Composed: " + composed.get());             // → Profile of user123

        // ── allOf — wait for all to complete ─────────────────
        CompletableFuture<String> a = CompletableFuture.supplyAsync(() -> "A");
        CompletableFuture<String> b = CompletableFuture.supplyAsync(() -> "B");
        CompletableFuture<String> c = CompletableFuture.supplyAsync(() -> "C");

        CompletableFuture.allOf(a, b, c).get(); // blocks until all done
        System.out.println("allOf: " + a.get() + b.get() + c.get());   // → ABC

        // ── anyOf — first to complete wins ───────────────────
        CompletableFuture<Object> first = CompletableFuture.anyOf(
            CompletableFuture.supplyAsync(() -> { try { Thread.sleep(300); } catch (Exception e){} return "slow"; }),
            CompletableFuture.supplyAsync(() -> "fast")
        );
        System.out.println("anyOf winner: " + first.get());            // → fast

        System.out.println("\nAll executor demos complete.");
    }
}
