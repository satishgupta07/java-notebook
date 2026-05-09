package threads;

// ============================================================
// CONCEPT: Threads
// ============================================================
// A thread is the smallest unit of execution in a Java program.
// Java has two ways to create threads:
//   1. Extend Thread and override run()
//   2. Implement Runnable and pass it to a Thread
// The second way is preferred — it separates task from thread.
// ============================================================

// ── Way 1: Extend Thread ──────────────────────────────────────
class CounterThread extends Thread {
    private final String label;
    private final int    count;

    CounterThread(String label, int count) {
        super(label);               // sets the thread's name
        this.label = label;
        this.count = count;
    }

    @Override
    public void run() {             // defines the work this thread does
        for (int i = 1; i <= count; i++) {
            System.out.println("[" + label + "] step " + i);
            try {
                Thread.sleep(50);   // pause 50 ms — lets other threads run
            } catch (InterruptedException e) {
                System.out.println("[" + label + "] interrupted!");
                Thread.currentThread().interrupt(); // restore interrupt flag
                return;
            }
        }
        System.out.println("[" + label + "] done.");
    }
}

// ── Way 2: Implement Runnable ─────────────────────────────────
class PrintTask implements Runnable {
    private final String message;

    PrintTask(String message) {
        this.message = message;
    }

    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println(Thread.currentThread().getName() + ": " + message);
            try { Thread.sleep(30); } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

// ── Daemon thread task ────────────────────────────────────────
class BackgroundMonitor implements Runnable {
    @Override
    public void run() {
        // Daemon threads are killed automatically when all user threads finish
        while (true) {
            System.out.println("[daemon] monitoring...");
            try { Thread.sleep(200); } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

public class ThreadsDemo {
    public static void main(String[] args) throws InterruptedException {

        // ── Thread Lifecycle ──────────────────────────────────
        // NEW        → created, not yet started
        // RUNNABLE   → started, waiting for CPU or running
        // RUNNING    → actually executing on CPU (subset of RUNNABLE in JVM)
        // BLOCKED    → waiting for a monitor lock (synchronized)
        // WAITING    → waiting indefinitely (wait(), join())
        // TIMED_WAIT → waiting with timeout (sleep(), wait(ms))
        // TERMINATED → run() has returned or threw exception

        Thread t = new Thread(() -> {});
        System.out.println("Before start: " + t.getState()); // → NEW

        // ── start() vs run() ──────────────────────────────────
        // → start() creates a new OS thread and calls run() on it
        // → run()   calls run() directly on the CURRENT thread — NO parallelism
        // t.run();  // ❌ runs synchronously in main thread — defeats the purpose

        // ── Way 1: Extend Thread ─────────────────────────────
        System.out.println("\n-- Extend Thread --");
        CounterThread threadA = new CounterThread("A", 3);
        CounterThread threadB = new CounterThread("B", 3);

        threadA.start(); // → spawns new thread, returns immediately
        threadB.start(); // → spawns another new thread
        // A and B now run concurrently — output may interleave

        threadA.join();  // main thread waits here until A finishes
        threadB.join();  // main thread waits here until B finishes
        System.out.println("Both counter threads finished.");

        // ── Way 2: Runnable + Thread ──────────────────────────
        System.out.println("\n-- Runnable --");
        Runnable task1 = new PrintTask("hello");
        Runnable task2 = new PrintTask("world");

        Thread t1 = new Thread(task1, "Worker-1");
        Thread t2 = new Thread(task2, "Worker-2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        // ── Lambda as Runnable ────────────────────────────────
        System.out.println("\n-- Lambda Runnable --");
        Thread lambdaThread = new Thread(() -> {
            System.out.println("Lambda thread: " + Thread.currentThread().getName());
        }, "Lambda-Thread");
        lambdaThread.start();
        lambdaThread.join();

        // ── Thread info ───────────────────────────────────────
        System.out.println("\n-- Thread info --");
        Thread current = Thread.currentThread();
        System.out.println("Name:      " + current.getName());       // → main
        System.out.println("ID:        " + current.threadId());
        System.out.println("Priority:  " + current.getPriority());   // → 5 (NORM)
        System.out.println("Daemon:    " + current.isDaemon());      // → false
        System.out.println("State:     " + current.getState());      // → RUNNABLE

        // ── Thread naming ─────────────────────────────────────
        Thread named = new Thread(() -> {
            System.out.println("Running as: " + Thread.currentThread().getName());
        });
        named.setName("MyNamedThread");
        named.start();
        named.join();

        // ── sleep() — pause current thread ───────────────────
        System.out.println("\n-- sleep() --");
        System.out.println("Sleeping 100ms...");
        Thread.sleep(100);
        System.out.println("Awake!");

        // ── Daemon thread ─────────────────────────────────────
        // A daemon thread runs in the background and is killed automatically
        // when the JVM has no more non-daemon (user) threads alive.
        System.out.println("\n-- Daemon thread --");
        Thread daemon = new Thread(new BackgroundMonitor(), "Daemon-Monitor");
        daemon.setDaemon(true);         // must be set BEFORE start()
        daemon.start();

        Thread.sleep(250);              // let daemon print a couple of times
        System.out.println("Main thread finishing — daemon will be killed.");
        // → JVM exits here; daemon gets killed automatically
    }
}
