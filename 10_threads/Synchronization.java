package threads;

// ============================================================
// CONCEPT: Synchronization
// ============================================================
// When multiple threads share mutable state, race conditions
// occur: threads read/write in overlapping sequences, producing
// wrong results. Synchronization enforces mutual exclusion.
// ============================================================

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

// ── Unsynchronized counter — demonstrates race condition ──────
class UnsafeCounter {
    int count = 0; // shared mutable state

    void increment() {
        count++;   // NOT atomic: read count, add 1, write back — 3 steps!
    }
}

// ── Synchronized method — coarse-grained lock on `this` ───────
class SyncMethodCounter {
    private int count = 0;

    // synchronized acquires the monitor lock on `this` before executing
    // Only one thread can be inside ANY synchronized method at a time
    synchronized void increment() {
        count++;    // now atomic with respect to this object's lock
    }

    synchronized int getCount() {
        return count;
    }
}

// ── Synchronized block — fine-grained lock ───────────────────
class SyncBlockCounter {
    private int    count     = 0;
    private String lastActor = "none";
    private final Object lock = new Object(); // dedicated lock object

    void increment(String actor) {
        // Only the minimum critical section is locked — better throughput
        synchronized (lock) {
            count++;
            lastActor = actor;
        }
        // Code outside the block runs concurrently — only count/lastActor is protected
        System.out.println("  " + actor + " incremented");
    }

    int getCount() { return count; }
}

// ── volatile — visibility, NOT atomicity ──────────────────────
class VolatileFlag {
    // volatile ensures ALL threads see the latest write immediately.
    // Without volatile, the JVM may cache the value in a CPU register.
    // → volatile does NOT make compound operations (like count++) atomic.
    volatile boolean running = true;

    void stop() {
        running = false; // write immediately visible to all threads
    }
}

// ── AtomicInteger — lock-free thread safety ───────────────────
class AtomicCounter {
    private final AtomicInteger count = new AtomicInteger(0);

    void increment() {
        count.incrementAndGet(); // uses CPU-level CAS (Compare-And-Swap) — no lock
    }

    void addFive() {
        count.addAndGet(5);
    }

    int getCount() {
        return count.get();
    }
}

// ── Deadlock example and avoidance ───────────────────────────
class DeadlockDemo {
    final Object lockA = new Object();
    final Object lockB = new Object();

    // Thread 1 acquires lockA then lockB
    void thread1Work() {
        synchronized (lockA) {
            System.out.println("  T1 holds A, waiting for B...");
            try { Thread.sleep(50); } catch (InterruptedException e) { }
            synchronized (lockB) {        // waits here if T2 holds lockB
                System.out.println("  T1 holds A + B");
            }
        }
    }

    // Thread 2 acquires lockB then lockA — opposite order = DEADLOCK
    void thread2WorkDeadlock() {
        synchronized (lockB) {            // acquires B
            System.out.println("  T2 holds B, waiting for A...");
            try { Thread.sleep(50); } catch (InterruptedException e) { }
            synchronized (lockA) {        // waits for A — but T1 holds A waiting for B!
                System.out.println("  T2 holds B + A");
            }
        }
    }

    // Fix: always acquire locks in the SAME ORDER
    void thread2WorkFixed() {
        synchronized (lockA) {            // same order as thread1Work: A then B
            System.out.println("  T2(fixed) holds A, waiting for B...");
            try { Thread.sleep(50); } catch (InterruptedException e) { }
            synchronized (lockB) {
                System.out.println("  T2(fixed) holds A + B");
            }
        }
    }
}

public class Synchronization {

    static void runIncrementThreads(Runnable task, int nThreads) throws InterruptedException {
        Thread[] threads = new Thread[nThreads];
        for (int i = 0; i < nThreads; i++) threads[i] = new Thread(task);
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();
    }

    public static void main(String[] args) throws InterruptedException {

        int THREADS = 100;
        int OPS     = 1000;

        // ── Race condition demo ───────────────────────────────
        System.out.println("-- Race condition (unsafe) --");
        UnsafeCounter unsafe = new UnsafeCounter();
        runIncrementThreads(() -> {
            for (int i = 0; i < OPS; i++) unsafe.increment();
        }, THREADS);
        System.out.println("Expected: " + (THREADS * OPS));
        System.out.println("Actual:   " + unsafe.count);
        // → Actual is often LESS than expected due to lost updates

        // ── Synchronized method ───────────────────────────────
        System.out.println("\n-- Synchronized method --");
        SyncMethodCounter safeMethod = new SyncMethodCounter();
        runIncrementThreads(() -> {
            for (int i = 0; i < OPS; i++) safeMethod.increment();
        }, THREADS);
        System.out.println("Expected: " + (THREADS * OPS));
        System.out.println("Actual:   " + safeMethod.getCount());
        // → Always exactly 100,000

        // ── Synchronized block ────────────────────────────────
        System.out.println("\n-- Synchronized block --");
        SyncBlockCounter safeBlock = new SyncBlockCounter();
        Thread ta = new Thread(() -> { for (int i=0;i<5;i++) safeBlock.increment("T-A"); });
        Thread tb = new Thread(() -> { for (int i=0;i<5;i++) safeBlock.increment("T-B"); });
        ta.start(); tb.start();
        ta.join();  tb.join();
        System.out.println("Final count: " + safeBlock.getCount()); // → 10

        // ── volatile flag demo ────────────────────────────────
        System.out.println("\n-- volatile flag --");
        VolatileFlag flag = new VolatileFlag();
        Thread worker = new Thread(() -> {
            int iters = 0;
            while (flag.running) { iters++; } // reads fresh value due to volatile
            System.out.println("Worker stopped after " + iters + " iterations.");
        });
        worker.start();
        Thread.sleep(10);
        flag.stop();      // volatile write — immediately visible to worker thread
        worker.join();
        // → volatile is NOT sufficient for count++: read-modify-write is still 3 steps

        // ── AtomicInteger (lock-free) ─────────────────────────
        System.out.println("\n-- AtomicInteger --");
        AtomicCounter atomic = new AtomicCounter();
        runIncrementThreads(() -> {
            for (int i = 0; i < OPS; i++) atomic.increment();
        }, THREADS);
        System.out.println("Expected: " + (THREADS * OPS));
        System.out.println("Actual:   " + atomic.getCount()); // → always exact

        AtomicLong longCounter = new AtomicLong(0L);
        longCounter.incrementAndGet();
        longCounter.addAndGet(99L);
        System.out.println("AtomicLong: " + longCounter.get()); // → 100

        // ── Deadlock (safe version — fixed ordering) ──────────
        System.out.println("\n-- Deadlock avoidance (consistent lock order) --");
        DeadlockDemo demo = new DeadlockDemo();
        Thread d1 = new Thread(demo::thread1Work, "Locker-1");
        // Use fixed version — avoids deadlock by acquiring locks in same order
        Thread d2 = new Thread(demo::thread2WorkFixed, "Locker-2");
        d1.start(); d2.start();
        d1.join();  d2.join();
        System.out.println("Both threads completed without deadlock.");

        // ── Summary ───────────────────────────────────────────
        System.out.println("\n-- Synchronization summary --");
        System.out.println("synchronized method  → locks 'this', simple but coarse");
        System.out.println("synchronized block   → lock only what you need, better throughput");
        System.out.println("volatile             → visibility only, NOT atomicity");
        System.out.println("AtomicInteger et al. → lock-free CAS, best for single-variable counters");
        System.out.println("Consistent lock order → prevents deadlock");
    }
}
