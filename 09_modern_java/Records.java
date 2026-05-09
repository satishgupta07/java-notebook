package modernjava;

// ============================================================
// CONCEPT: Records (Java 16+)
// ============================================================
// A record is a special class for immutable data carriers.
// The compiler auto-generates: canonical constructor, getters
// (named after components), equals(), hashCode(), toString().
// Records are implicitly final — they cannot be extended.
// ============================================================

import java.util.Objects;

// ── Traditional class (verbose, boilerplate-heavy) ───────────
class PersonTraditional {
    private final String name;
    private final int    age;

    public PersonTraditional(String name, int age) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name required");
        if (age < 0 || age > 150)          throw new IllegalArgumentException("invalid age");
        this.name = name;
        this.age  = age;
    }

    // Getters must be written manually
    public String getName() { return name; }
    public int    getAge()  { return age; }

    // equals/hashCode must be written manually
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PersonTraditional)) return false;
        PersonTraditional p = (PersonTraditional) o;
        return age == p.age && Objects.equals(name, p.name);
    }
    @Override public int hashCode() { return Objects.hash(name, age); }

    // toString must be written manually
    @Override public String toString() {
        return "PersonTraditional[name=" + name + ", age=" + age + "]";
    }
}

// ── Record equivalent — all of the above in ONE line ─────────
record Person(String name, int age) {

    // Compact constructor — validates without re-assigning fields
    // (assignment happens automatically after the compact body)
    Person {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name required");
        if (age < 0 || age > 150)          throw new IllegalArgumentException("invalid age");
        name = name.trim(); // → you CAN normalize values in compact constructor
    }

    // Instance methods are allowed in records
    public String greeting() {
        return "Hi, I'm " + name + " and I'm " + age + " years old.";
    }

    // Static methods are allowed too
    public static Person unknown() {
        return new Person("Unknown", 0);
    }

    // You can override auto-generated methods if needed
    @Override public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

// ── Records can implement interfaces ─────────────────────────
interface Describable {
    String describe();
}

record Point(double x, double y) implements Describable {
    // Derived field (not a record component — no auto-getter)
    public double distance() {
        return Math.sqrt(x * x + y * y);
    }

    @Override
    public String describe() {
        return String.format("Point at (%.1f, %.1f), distance=%.2f", x, y, distance());
    }
}

// Records CANNOT extend another class (they implicitly extend java.lang.Record)
// record BadPoint(int x) extends Point { } // ❌ compile error

public class Records {
    public static void main(String[] args) {

        // ── Creating records ──────────────────────────────────
        Person alice = new Person("Alice", 30);
        Person bob   = new Person("Bob",   25);
        Person also  = new Person("Alice", 30);

        // ── Auto-generated getters use component name (no "get" prefix) ──
        System.out.println(alice.name());     // → Alice   (not getName())
        System.out.println(alice.age());      // → 30

        // ── Auto-generated toString ───────────────────────────
        System.out.println(alice);            // → Person{name='Alice', age=30}
        System.out.println(bob);              // → Person{name='Bob', age=25}

        // ── Auto-generated equals/hashCode ───────────────────
        System.out.println(alice.equals(also));   // → true  (same values)
        System.out.println(alice.equals(bob));    // → false
        System.out.println(alice.hashCode() == also.hashCode()); // → true

        // ── Immutability — records have no setters ────────────
        // alice.name = "Carol"; // ❌ field is final — can't reassign
        // To "update" a record, create a new one:
        Person older = new Person(alice.name(), alice.age() + 1);
        System.out.println(older);            // → Person{name='Alice', age=31}

        // ── Compact constructor validation ────────────────────
        try {
            Person bad = new Person("", 25);  // ❌ blank name — throws
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            Person bad = new Person("X", -5); // ❌ negative age — throws
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // ── Custom methods on records ─────────────────────────
        System.out.println(alice.greeting()); // → Hi, I'm Alice and I'm 30 years old.
        System.out.println(Person.unknown()); // → Person{name='Unknown', age=0}

        // ── Record implementing interface ─────────────────────
        Point p = new Point(3.0, 4.0);
        System.out.println(p.x());            // → 3.0  (auto-getter)
        System.out.println(p.distance());     // → 5.0
        System.out.println(p.describe());     // → Point at (3.0, 4.0), distance=5.00

        // ── Records vs Traditional class comparison ───────────
        System.out.println("\n-- Comparison --");
        System.out.println("Traditional: " + new PersonTraditional("Alice", 30));
        System.out.println("Record:      " + alice);
        System.out.println("Both provide the same API — record is far less code.");

        // ── Records are final — cannot be subclassed ──────────
        // class SpecialPerson extends Person { } // ❌ compile error: cannot extend record
    }
}
