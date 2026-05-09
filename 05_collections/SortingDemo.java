package collections;

// ============================================================
// CONCEPT: Comparable & Comparator
// ============================================================
// Comparable<T>  — the class defines its OWN natural ordering.
//                  Implement compareTo(T other) inside the class.
// Comparator<T>  — an EXTERNAL sorting strategy, passed in at sort time.
//                  Use lambdas or Comparator.comparing() for clean code.
//
// compareTo / compare return value convention:
//   negative → this < other  (this comes first)
//   zero     → this == other (equal)
//   positive → this > other  (this comes after)
// ============================================================

import java.util.*;

// ── Helper class: implements Comparable for natural ordering ─────────────────
// (package-private — no public keyword, one public class per file rule)
class Person implements Comparable<Person> {

    String name;
    int    age;

    Person(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    // Natural ordering = alphabetical by name
    @Override
    public int compareTo(Person other) {
        return this.name.compareTo(other.name);   // delegate to String.compareTo
    }

    @Override
    public String toString() {
        return name + "(" + age + ")";
    }
}

// ─────────────────────────────────────────────────────────────────────────────

public class SortingDemo {

    public static void main(String[] args) {

        // ── 1. NATURAL ORDERING via Comparable ───────────────────────────

        List<Person> people = new ArrayList<>(Arrays.asList(
            new Person("Zoe",   29),
            new Person("Alice", 34),
            new Person("Mike",  22),
            new Person("Alice", 28)   // same name, different age
        ));

        Collections.sort(people);    // uses Person.compareTo() — sorts A→Z by name
        System.out.println("Natural order (by name): " + people);
        // → [Alice(34), Alice(28), Mike(22), Zoe(29)]

        // ── 2. EXTERNAL COMPARATOR (anonymous / lambda) ──────────────────

        // Sort by age ascending — external, no change to Person class
        Comparator<Person> byAge = Comparator.comparingInt(p -> p.age);
        people.sort(byAge);
        System.out.println("By age asc:              " + people);
        // → [Mike(22), Alice(28), Zoe(29), Alice(34)]

        // Sort by age descending — just reverse it
        people.sort(Comparator.comparingInt((Person p) -> p.age).reversed());
        System.out.println("By age desc:             " + people);
        // → [Alice(34), Zoe(29), Alice(28), Mike(22)]

        // ── 3. COMPARATOR.COMPARING + METHOD REFERENCE ───────────────────

        Comparator<Person> byName = Comparator.comparing(p -> p.name);
        people.sort(byName);
        System.out.println("By name (comparing):     " + people);

        // ── 4. CHAINED COMPARATOR — thenComparing ────────────────────────

        // Sort by name A→Z, then by age ascending within same name
        Comparator<Person> byNameThenAge = Comparator
            .comparing((Person p) -> p.name)
            .thenComparingInt(p -> p.age);

        people.sort(byNameThenAge);
        System.out.println("Name then age:           " + people);
        // → [Alice(28), Alice(34), Mike(22), Zoe(29)]

        // Sort by name A→Z, then by age DESCENDING
        Comparator<Person> byNameThenAgeDesc = Comparator
            .comparing((Person p) -> p.name)
            .thenComparingInt((Person p) -> p.age).reversed();
        // Note: reversed() flips the WHOLE chain — see thenComparing note below

        // Clean way to reverse only the secondary key:
        Comparator<Person> clean = Comparator
            .comparing((Person p) -> p.name,    Comparator.naturalOrder())
            .thenComparingInt((Person p) -> p.age * -1);   // negate to reverse int
        people.sort(clean);
        System.out.println("Name asc, age desc:      " + people);
        // → [Alice(34), Alice(28), Mike(22), Zoe(29)]

        // ── 5. COLLECTIONS.SORT with inline Comparator ───────────────────

        List<String> words = new ArrayList<>(Arrays.asList("banana", "fig", "apple", "kiwi"));

        // Sort by string length, then alphabetically
        Collections.sort(words, Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println("\nWords by length then alpha: " + words);
        // → [fig, kiwi, apple, banana]

        // ── 6. LIST.SORT ─────────────────────────────────────────────────

        // list.sort() is equivalent to Collections.sort(list, comparator)
        words.sort(Comparator.reverseOrder());    // Z → A
        System.out.println("Words reverse alpha:        " + words);

        // ── 7. ARRAYS.SORT ───────────────────────────────────────────────

        int[] nums = {5, 2, 8, 1, 3};
        Arrays.sort(nums);                        // in-place, primitives (no Comparator needed)
        System.out.println("\nArrays.sort int[]:  " + Arrays.toString(nums));
        // → [1, 2, 3, 5, 8]

        String[] names = {"Zoe", "Alice", "Mike"};
        Arrays.sort(names);                       // natural (alphabetical)
        System.out.println("Arrays.sort String: " + Arrays.toString(names));
        // → [Alice, Mike, Zoe]

        Arrays.sort(names, Comparator.reverseOrder());
        System.out.println("Arrays.sort reverse:" + Arrays.toString(names));
        // → [Zoe, Mike, Alice]

        Integer[] boxed = {5, 2, 8, 1, 3};       // Integer[] (not int[]) supports Comparator
        Arrays.sort(boxed, Comparator.reverseOrder());
        System.out.println("Arrays.sort desc:   " + Arrays.toString(boxed));
        // → [8, 5, 3, 2, 1]

        // ── 8. INLINE LAMBDA COMPARATOR (ad-hoc, no variable needed) ─────

        List<Person> team = new ArrayList<>(Arrays.asList(
            new Person("Carlos", 40),
            new Person("Bianca", 25),
            new Person("Alan",   33)
        ));

        team.sort((a, b) -> a.name.compareTo(b.name));    // inline lambda
        System.out.println("\nInline lambda sort: " + team);
        // → [Alan(33), Bianca(25), Carlos(40)]
    }
}
