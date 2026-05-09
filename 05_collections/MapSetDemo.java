package collections;

// ============================================================
// CONCEPT: HashMap, HashSet, LinkedHashMap, TreeMap
// ============================================================
// Map  — key/value pairs. Keys are unique; values may repeat.
//   HashMap        → no guaranteed order, O(1) avg get/put
//   LinkedHashMap  → preserves insertion order, O(1) avg get/put
//   TreeMap        → sorted by key (natural or Comparator), O(log n)
//
// Set  — unique elements only, no index-based access.
//   HashSet        → no order, O(1) avg add/contains
//   LinkedHashSet  → insertion order preserved
//   TreeSet        → sorted (natural or Comparator)
// ============================================================

import java.util.*;

public class MapSetDemo {

    public static void main(String[] args) {

        // ── 1. HASHMAP BASICS ────────────────────────────────────────────

        Map<String, Integer> scores = new HashMap<>();

        scores.put("Alice", 95);     // add entry
        scores.put("Bob",   82);
        scores.put("Carol", 91);
        scores.put("Alice", 99);     // → overwrites previous value for "Alice"

        System.out.println("Map: " + scores);                         // order not guaranteed
        System.out.println("get Alice: "     + scores.get("Alice"));  // → 99
        System.out.println("containsKey: "   + scores.containsKey("Bob"));     // → true
        System.out.println("containsValue: " + scores.containsValue(100));     // → false
        System.out.println("size: "          + scores.size());        // → 3

        scores.remove("Bob");
        System.out.println("After remove: "  + scores);

        // getOrDefault — safe get with a fallback
        System.out.println("get Dave (default 0): " + scores.getOrDefault("Dave", 0)); // → 0

        // putIfAbsent — only inserts if the key is not already present
        scores.putIfAbsent("Alice", 0);    // Alice exists → no change
        scores.putIfAbsent("Dave",  70);   // Dave absent → inserted
        System.out.println("After putIfAbsent: " + scores);

        // ── 2. ITERATING A MAP ───────────────────────────────────────────

        System.out.println("\n-- entrySet (key + value) --");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println("  " + entry.getKey() + " → " + entry.getValue());
        }

        System.out.println("\n-- keySet --");
        for (String key : scores.keySet()) {
            System.out.println("  key: " + key);
        }

        System.out.println("\n-- values --");
        for (int val : scores.values()) {
            System.out.println("  val: " + val);
        }

        // ── 3. LINKEDHASHMAP — INSERTION ORDER ──────────────────────────

        Map<String, String> capitals = new LinkedHashMap<>();
        capitals.put("France",  "Paris");
        capitals.put("Japan",   "Tokyo");
        capitals.put("Brazil",  "Brasilia");
        capitals.put("Germany", "Berlin");
        System.out.println("\nLinkedHashMap (insertion order): " + capitals);
        // → {France=Paris, Japan=Tokyo, Brazil=Brasilia, Germany=Berlin}

        // ── 4. TREEMAP — SORTED BY KEY ───────────────────────────────────

        Map<String, Integer> ages = new TreeMap<>();   // keys sorted A → Z
        ages.put("Zoe",   25);
        ages.put("Alice", 30);
        ages.put("Mike",  28);
        System.out.println("TreeMap (sorted): " + ages);
        // → {Alice=30, Mike=28, Zoe=25}

        // TreeMap with reverse order
        Map<String, Integer> reversed = new TreeMap<>(Comparator.reverseOrder());
        reversed.putAll(ages);
        System.out.println("TreeMap (reverse): " + reversed);
        // → {Zoe=25, Mike=28, Alice=30}

        // ── 5. HASHSET ───────────────────────────────────────────────────

        Set<String> colors = new HashSet<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Red");    // → duplicate, silently ignored
        System.out.println("\nHashSet (no dupes, no order): " + colors);
        System.out.println("contains Blue: " + colors.contains("Blue"));   // → true
        colors.remove("Green");
        System.out.println("After remove:  " + colors);

        // ── 6. LINKEDHASHSET — INSERTION ORDER ──────────────────────────

        Set<String> orderedColors = new LinkedHashSet<>();
        orderedColors.add("Red");
        orderedColors.add("Green");
        orderedColors.add("Blue");
        orderedColors.add("Red");   // duplicate ignored, order kept
        System.out.println("\nLinkedHashSet: " + orderedColors);  // [Red, Green, Blue]

        // ── 7. TREESET — SORTED ──────────────────────────────────────────

        Set<Integer> sortedNums = new TreeSet<>();
        sortedNums.add(5);
        sortedNums.add(1);
        sortedNums.add(3);
        sortedNums.add(2);
        System.out.println("TreeSet (sorted): " + sortedNums);   // [1, 2, 3, 5]

        // ── 8. SET OPERATIONS ────────────────────────────────────────────

        Set<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> setB = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));

        // union — all elements from both sets
        Set<Integer> union = new HashSet<>(setA);
        union.addAll(setB);
        System.out.println("\nUnion:        " + new TreeSet<>(union));      // [1,2,3,4,5,6,7,8]

        // intersection — elements present in both
        Set<Integer> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);
        System.out.println("Intersection: " + new TreeSet<>(intersection)); // [4, 5]

        // difference — in A but not in B
        Set<Integer> difference = new HashSet<>(setA);
        difference.removeAll(setB);
        System.out.println("Difference:   " + new TreeSet<>(difference));   // [1, 2, 3]

        // ── 9. IMMUTABLE MAP (Java 9+) ───────────────────────────────────

        Map<String, Integer> immutable = Map.of("one", 1, "two", 2, "three", 3);
        System.out.println("\nImmutable map: " + immutable);
        // immutable.put("four", 4); // ❌ UnsupportedOperationException

        // Map.copyOf() to get an immutable copy of an existing map
        Map<String, Integer> copy = Map.copyOf(scores);
        // copy.put("x", 1); // ❌ UnsupportedOperationException

        // ── 10. FREQUENCY COUNT PATTERN ─────────────────────────────────

        // Classic use-case: count character frequencies in a string
        String word = "mississippi";
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : word.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);  // increment or start at 1
        }

        // Sort by key (character) for clean output
        System.out.println("\nChar frequency of \"" + word + "\": " + new TreeMap<>(freq));
        // → {i=4, m=1, p=2, s=4}

        // Same pattern using merge() — more idiomatic
        Map<Character, Integer> freq2 = new HashMap<>();
        for (char c : word.toCharArray()) {
            freq2.merge(c, 1, Integer::sum);   // if key absent insert 1, else sum
        }
        System.out.println("Via merge():                    " + new TreeMap<>(freq2));
    }
}
