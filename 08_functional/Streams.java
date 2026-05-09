package functional;

// ============================================================
// CONCEPT: Streams
// ============================================================
// A Stream is a sequence of elements supporting a pipeline of
// operations. Streams do NOT store data — they process it.
// Pipeline: SOURCE → INTERMEDIATE OPS (lazy) → TERMINAL OP
// Intermediate ops return a Stream; terminal ops produce a result.
// A stream can only be consumed ONCE.
// ============================================================

import java.util.*;
import java.util.stream.*;

public class Streams {
    public static void main(String[] args) {

        // ── Creating Streams ──────────────────────────────────
        Stream<String> fromList    = List.of("a", "b", "c").stream();
        Stream<Integer> fromArray  = Arrays.stream(new Integer[]{1, 2, 3});
        Stream<String> ofElements  = Stream.of("x", "y", "z");
        IntStream range            = IntStream.range(1, 6);       // 1,2,3,4,5
        IntStream rangeClosed      = IntStream.rangeClosed(1, 5); // 1,2,3,4,5
        Stream<String> empty       = Stream.empty();

        // ── Intermediate Operations (lazy — not executed until terminal) ──

        List<String> names = Arrays.asList(
            "Alice", "Bob", "Charlie", "Alice", "Dave", "Eve", "Bob"
        );

        // filter() — keeps elements matching the predicate
        long countLong = names.stream()
            .filter(n -> n.length() > 3)
            .count();                           // terminal
        System.out.println("Names longer than 3: " + countLong); // → 3

        // map() — transforms each element
        List<Integer> lengths = names.stream()
            .map(String::length)
            .collect(Collectors.toList());
        System.out.println("Lengths: " + lengths);

        // distinct() — removes duplicates (uses equals/hashCode)
        List<String> unique = names.stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Distinct: " + unique);

        // sorted() — natural order; sorted(comparator) for custom
        List<String> sorted = names.stream()
            .distinct()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Sorted:   " + sorted);

        // limit() and skip()
        List<Integer> limited = IntStream.rangeClosed(1, 10)
            .boxed()
            .skip(2)    // skip first 2:  3,4,5,6,7,8,9,10
            .limit(4)   // take next 4:   3,4,5,6
            .collect(Collectors.toList());
        System.out.println("Skip 2, limit 4: " + limited);       // → [3, 4, 5, 6]

        // peek() — observe elements without consuming; used for debugging
        List<String> peeked = names.stream()
            .peek(n -> System.out.print("  peek: " + n + " "))
            .filter(n -> n.startsWith("A"))
            .collect(Collectors.toList());
        System.out.println("\nAfter peek+filter: " + peeked);

        // ── Terminal Operations ───────────────────────────────

        // forEach() — consumes each element (no return value)
        System.out.print("forEach: ");
        Stream.of("one", "two", "three").forEach(s -> System.out.print(s + " "));
        System.out.println();

        // count() — number of elements
        long cnt = Stream.of(1, 2, 3, 4, 5).count();
        System.out.println("Count: " + cnt);                      // → 5

        // findFirst() — Optional of first element
        Optional<String> first = names.stream()
            .filter(n -> n.length() > 4)
            .findFirst();
        System.out.println("First name > 4 chars: " + first.orElse("none")); // → Alice

        // anyMatch / allMatch / noneMatch
        boolean anyShort = names.stream().anyMatch(n -> n.length() <= 3);
        boolean allShort = names.stream().allMatch(n -> n.length() <= 3);
        System.out.println("Any short (<=3): " + anyShort); // → true (Bob, Eve)
        System.out.println("All short (<=3): " + allShort); // → false

        // reduce() — collapses stream to single value
        int sum = IntStream.rangeClosed(1, 5)
            .reduce(0, Integer::sum);          // identity=0, accumulator
        System.out.println("Sum 1-5: " + sum);                    // → 15

        Optional<String> longest = names.stream()
            .reduce((a, b) -> a.length() >= b.length() ? a : b);
        System.out.println("Longest name: " + longest.orElse(""));// → Charlie

        // ── Collectors ───────────────────────────────────────

        // toList() / toSet()
        List<String> nameList = names.stream()
            .distinct()
            .collect(Collectors.toList());

        Set<Integer> lengthSet = names.stream()
            .map(String::length)
            .collect(Collectors.toSet());
        System.out.println("Length set: " + lengthSet);

        // joining() — concatenate strings
        String joined = names.stream()
            .distinct()
            .sorted()
            .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Joined: " + joined);                  // → [Alice, Bob, Charlie, Dave, Eve]

        // groupingBy() — Map<key, List<value>>
        Map<Integer, List<String>> byLength = names.stream()
            .distinct()
            .collect(Collectors.groupingBy(String::length));
        System.out.println("Grouped by length: " + byLength);

        // ── Complete Pipeline Demo ────────────────────────────
        // Names: filter length > 3, map to uppercase, sort, collect
        System.out.println("\n-- Complete pipeline --");
        List<String> people = Arrays.asList(
            "alice", "bob", "charlie", "dan", "eve", "frank", "grace"
        );

        List<String> result = people.stream()           // source
            .filter(n -> n.length() > 3)                // intermediate: keep long names
            .map(n -> n.substring(0, 1).toUpperCase()
                     + n.substring(1))                  // intermediate: capitalize
            .sorted()                                   // intermediate: alphabetical
            .collect(Collectors.toList());              // terminal: gather into list

        System.out.println("Pipeline result: " + result);
        // → [Alice, Charlie, Frank, Grace]
    }
}
