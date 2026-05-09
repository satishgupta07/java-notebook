package collections;

// ============================================================
// CONCEPT: ArrayList & LinkedList
// ============================================================
// Java's List interface represents an ordered, index-based collection.
// ArrayList   — backed by a dynamic array. Fast random access O(1),
//               slow insert/delete in the middle O(n).
// LinkedList  — doubly-linked nodes. Fast insert/delete at ends O(1),
//               slow random access O(n).
// Both allow duplicates and preserve insertion order.
// ============================================================

import java.util.*;

public class ListDemo {

    public static void main(String[] args) {

        // ── 1. CREATING LISTS ────────────────────────────────────────────

        List<String> arrayList  = new ArrayList<>();   // most common choice
        List<String> linkedList = new LinkedList<>();   // use when many insertions at head/tail

        // ── 2. BASIC OPERATIONS ──────────────────────────────────────────

        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Cherry");
        arrayList.add("Date");

        System.out.println("List: " + arrayList);           // [Apple, Banana, Cherry, Date]

        System.out.println("get(1): "    + arrayList.get(1));        // → Banana (0-indexed)
        System.out.println("size(): "    + arrayList.size());        // → 4
        System.out.println("contains: "  + arrayList.contains("Cherry")); // → true
        System.out.println("indexOf: "   + arrayList.indexOf("Date"));    // → 3
        System.out.println("isEmpty: "   + arrayList.isEmpty());     // → false

        arrayList.set(1, "Blueberry");   // replace index 1
        System.out.println("After set: " + arrayList);   // [Apple, Blueberry, Cherry, Date]

        arrayList.remove("Cherry");      // remove by value
        arrayList.remove(0);             // remove by index — removes "Apple"
        System.out.println("After remove: " + arrayList);  // [Blueberry, Date]

        // ── 3. ITERATION ─────────────────────────────────────────────────

        List<String> fruits = new ArrayList<>(Arrays.asList("Mango", "Peach", "Grape"));

        // for-each (most common, read-only iteration)
        System.out.println("\n-- for-each --");
        for (String fruit : fruits) {
            System.out.println("  " + fruit);
        }

        // index-based for loop (use when you need the index)
        System.out.println("\n-- index for --");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println("  [" + i + "] " + fruits.get(i));
        }

        // iterator (safe removal during iteration)
        System.out.println("\n-- iterator (remove 'Peach') --");
        Iterator<String> it = fruits.iterator();
        while (it.hasNext()) {
            String f = it.next();
            if (f.equals("Peach")) it.remove();  // safe — no ConcurrentModificationException
            else System.out.println("  " + f);
        }
        System.out.println("After iterator remove: " + fruits);  // [Mango, Grape]

        // ListIterator — can traverse forwards AND backwards
        List<String> letters = new ArrayList<>(Arrays.asList("A", "B", "C"));
        ListIterator<String> lit = letters.listIterator(letters.size()); // start at end
        System.out.println("\n-- ListIterator (reverse) --");
        while (lit.hasPrevious()) {
            System.out.print("  " + lit.previous());
        }
        System.out.println();

        // ── 4. SORTING & REVERSING ───────────────────────────────────────

        List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9, 3));
        System.out.println("\nBefore sort: " + numbers);

        Collections.sort(numbers);                         // ascending — natural order
        System.out.println("After sort:  " + numbers);    // [1, 2, 3, 5, 8, 9]

        Collections.reverse(numbers);
        System.out.println("Reversed:    " + numbers);    // [9, 8, 5, 3, 2, 1]

        Collections.sort(numbers, Collections.reverseOrder()); // sort descending directly
        System.out.println("Sort desc:   " + numbers);    // [9, 8, 5, 3, 2, 1]

        // ── 5. IMMUTABLE LIST (Java 9+) ──────────────────────────────────

        List<String> immutable = List.of("Red", "Green", "Blue");
        System.out.println("\nImmutable: " + immutable);
        // immutable.add("Yellow"); // ❌ UnsupportedOperationException — cannot modify List.of()

        // copy into a mutable list when you need to modify it
        List<String> mutable = new ArrayList<>(immutable);
        mutable.add("Yellow");
        System.out.println("Mutable copy: " + mutable);

        // ── 6. ARRAYLIST vs LINKEDLIST ───────────────────────────────────

        // ArrayList  → use when: random access is frequent, mostly add to end
        // LinkedList → use when: frequent insert/delete at front or middle,
        //              or when used as a Queue / Deque (see 03_queue_stack.java)

        List<Integer> linked = new LinkedList<>();
        linked.add(10);
        linked.add(20);
        linked.add(30);
        ((LinkedList<Integer>) linked).addFirst(0);   // O(1) — head insert
        System.out.println("\nLinkedList addFirst: " + linked);   // [0, 10, 20, 30]

        // ── 7. UTILITY SNIPPETS ──────────────────────────────────────────

        List<Integer> nums = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6));
        System.out.println("\nMin: " + Collections.min(nums));   // → 1
        System.out.println("Max: " + Collections.max(nums));     // → 9

        Collections.shuffle(nums);    // random order — useful for games, tests
        System.out.println("Shuffled: " + nums);

        List<String> repeated = Collections.nCopies(4, "Java");  // immutable
        System.out.println("nCopies: " + repeated);   // [Java, Java, Java, Java]
    }
}
