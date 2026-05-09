package collections;

// ============================================================
// CONCEPT: Stack, Queue, Deque, PriorityQueue
// ============================================================
// Stack      — LIFO (Last In, First Out). Think: undo history, call stack.
// Queue      — FIFO (First In, First Out). Think: print queue, task scheduler.
// Deque      — Double-ended queue. Can act as both Stack and Queue.
// PriorityQueue — Elements dequeued by priority (min by default).
//
// Prefer ArrayDeque over the legacy Stack class — it's faster and
// implements both Deque and Queue interfaces cleanly. // →
// ============================================================

import java.util.*;

public class QueueStackDemo {

    public static void main(String[] args) {

        // ── 1. STACK (legacy class — avoid in new code) ──────────────────

        Stack<String> legacyStack = new Stack<>();
        legacyStack.push("First");
        legacyStack.push("Second");
        legacyStack.push("Third");

        System.out.println("Stack peek: " + legacyStack.peek()); // → Third (no remove)
        System.out.println("Stack pop:  " + legacyStack.pop());  // → Third (removes it)
        System.out.println("Stack now:  " + legacyStack);        // [First, Second]
        // → Stack extends Vector (thread-safe overhead even when not needed) // →
        // → Prefer ArrayDeque<> for stack usage instead                      // →

        // ── 2. QUEUE (FIFO) via LinkedList ───────────────────────────────

        Queue<String> queue = new LinkedList<>();

        queue.offer("Task-1");   // offer() — adds to tail, returns false if full (vs add() throws)
        queue.offer("Task-2");
        queue.offer("Task-3");

        System.out.println("\nQueue: " + queue);
        System.out.println("peek (head, no remove): " + queue.peek());   // → Task-1
        System.out.println("poll (head, removes):   " + queue.poll());   // → Task-1
        System.out.println("Queue after poll:       " + queue);          // [Task-2, Task-3]

        // poll() returns null when empty — safe
        // remove() throws NoSuchElementException when empty — only if you want exception on empty
        Queue<String> emptyQ = new LinkedList<>();
        System.out.println("poll empty: " + emptyQ.poll());   // → null (no exception)

        // ── 3. ARRAYDEQUE AS STACK (preferred) ───────────────────────────

        Deque<String> stack = new ArrayDeque<>();   // use Deque interface, ArrayDeque impl

        stack.push("Page-A");     // addFirst()
        stack.push("Page-B");
        stack.push("Page-C");

        System.out.println("\nArrayDeque stack: " + stack);             // [Page-C, Page-B, Page-A]
        System.out.println("peek: " + stack.peek());                    // → Page-C
        System.out.println("pop:  " + stack.pop());                     // → Page-C
        System.out.println("After pop: " + stack);                      // [Page-B, Page-A]

        // ── 4. ARRAYDEQUE AS QUEUE (preferred) ───────────────────────────

        Deque<String> queueDeque = new ArrayDeque<>();

        queueDeque.offer("Alpha");   // addLast()
        queueDeque.offer("Beta");
        queueDeque.offer("Gamma");

        System.out.println("\nArrayDeque queue: " + queueDeque);
        System.out.println("poll: " + queueDeque.poll());               // → Alpha (removes head)
        System.out.println("After poll: " + queueDeque);                // [Beta, Gamma]

        // ── 5. DEQUE — DOUBLE-ENDED OPERATIONS ───────────────────────────

        Deque<Integer> deque = new ArrayDeque<>();

        deque.addFirst(10);    // insert at front
        deque.addLast(20);     // insert at back
        deque.addFirst(5);     // insert at front again
        deque.addLast(30);

        System.out.println("\nDeque: " + deque);                        // [5, 10, 20, 30]
        System.out.println("peekFirst: " + deque.peekFirst());          // → 5
        System.out.println("peekLast:  " + deque.peekLast());           // → 30
        System.out.println("removeFirst: " + deque.removeFirst());      // → 5
        System.out.println("removeLast:  " + deque.removeLast());       // → 30
        System.out.println("Deque after: " + deque);                    // [10, 20]

        // ── 6. PRIORITYQUEUE — MIN-HEAP BY DEFAULT ────────────────────────

        // Elements are dequeued smallest-first (min-heap)
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(30);
        pq.offer(10);
        pq.offer(50);
        pq.offer(20);

        System.out.println("\nPriorityQueue (min-heap):");
        System.out.println("peek (min): " + pq.peek());                 // → 10
        while (!pq.isEmpty()) {
            System.out.print("  " + pq.poll());                         // 10 20 30 50
        }
        System.out.println();

        // Max-heap — reverse order comparator
        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Comparator.reverseOrder());
        maxPQ.offer(30);
        maxPQ.offer(10);
        maxPQ.offer(50);
        maxPQ.offer(20);

        System.out.println("PriorityQueue (max-heap):");
        while (!maxPQ.isEmpty()) {
            System.out.print("  " + maxPQ.poll());                      // 50 30 20 10
        }
        System.out.println();

        // ── 7. PRIORITYQUEUE WITH CUSTOM COMPARATOR ───────────────────────

        // Priority by string length (shortest first)
        PriorityQueue<String> strPQ = new PriorityQueue<>(Comparator.comparingInt(String::length));
        strPQ.offer("Banana");
        strPQ.offer("Fig");
        strPQ.offer("Watermelon");
        strPQ.offer("Kiwi");

        System.out.println("\nPQ by string length:");
        while (!strPQ.isEmpty()) {
            System.out.print("  " + strPQ.poll());   // Fig  Kiwi  Banana  Watermelon
        }
        System.out.println();

        // ── 8. QUICK REFERENCE SUMMARY ───────────────────────────────────

        //  Use case                     Recommended type
        //  ─────────────────────────── ────────────────────────────────────
        //  Stack (LIFO)             →  ArrayDeque (push/pop/peek)       // →
        //  Queue (FIFO)             →  ArrayDeque (offer/poll/peek)     // →
        //  Double-ended queue       →  ArrayDeque (addFirst/addLast)
        //  Priority processing      →  PriorityQueue
        //  Thread-safe queue        →  LinkedBlockingQueue (java.util.concurrent)
    }
}
