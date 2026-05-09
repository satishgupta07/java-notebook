package oop;

// ============================================================
// CONCEPT: Getters, Setters, and Records
// ============================================================
// Getters and setters are the traditional Java pattern for
// controlled access to private fields (the JavaBeans convention).
//
// Java 16 introduced RECORDS — a concise, immutable data carrier.
// The compiler auto-generates:
//   • A canonical constructor (all fields as parameters)
//   • Getter methods (named after the field, no "get" prefix)
//   • equals() — structural equality by field values
//   • hashCode() — consistent with equals()
//   • toString() — human-readable field dump
//
// When to use what:
// ┌──────────────────────┬──────────────────────────────────┐
// │  Traditional class   │           Record                 │
// ├──────────────────────┼──────────────────────────────────┤
// │ Mutable state needed │ Immutable data / value object    │
// │ Complex validation   │ Simple data carrier              │
// │ Inheritance required │ Data transfer object (DTO)       │
// │ Many behaviours      │ Config / coordinate / event      │
// └──────────────────────┴──────────────────────────────────┘
// ============================================================

class GettersSetters {
    public static void main(String[] args) {

        // ----------------------------------------------------------
        // Traditional class with getters and setters
        // ----------------------------------------------------------
        PersonBean alice = new PersonBean("Alice", 30);
        System.out.println(alice.getName());  // → Alice
        System.out.println(alice.getAge());   // → 30

        alice.setName("Alice Smith");
        alice.setAge(31);
        System.out.println(alice);            // → PersonBean{name='Alice Smith', age=31}

        // Setter validation in action
        alice.setAge(-5);                     // → Invalid age: -5
        System.out.println(alice.getAge());   // → 31  (unchanged)

        System.out.println();

        // ----------------------------------------------------------
        // Record — Java 16+
        // ----------------------------------------------------------
        // `record PersonRecord(String name, int age)` auto-generates:
        //   • constructor:  PersonRecord(String name, int age)
        //   • getters:      name()  and  age()  (note: no "get" prefix)
        //   • equals, hashCode, toString
        PersonRecord bob = new PersonRecord("Bob", 25);

        System.out.println(bob.name());       // → Bob   (getter auto-generated)
        System.out.println(bob.age());        // → 25
        System.out.println(bob);             // → PersonRecord[name=Bob, age=25]

        // Records are IMMUTABLE — no setters
        // bob.name = "Robert";  // ❌ compile error — fields are final in a record
        // bob.setName("Robert"); // ❌ no such method — records have no setters

        System.out.println();

        // ----------------------------------------------------------
        // equals() and hashCode() — auto-generated for records
        // ----------------------------------------------------------
        PersonRecord bob2 = new PersonRecord("Bob", 25);
        System.out.println(bob.equals(bob2)); // → true   (same field values)
        System.out.println(bob == bob2);      // → false  (different objects on Heap)

        // Traditional class: equals() NOT overridden, so == is used by default
        PersonBean alice2 = new PersonBean("Alice Smith", 31);
        System.out.println(alice.equals(alice2)); // → false (Object.equals uses ==)

        System.out.println();

        // ----------------------------------------------------------
        // Compact constructor in a record — add validation
        // ----------------------------------------------------------
        // PersonRecord validates nothing, so let's see a stricter record:
        try {
            ValidatedPoint p1 = new ValidatedPoint(3.0, 4.0);
            System.out.println(p1);           // → ValidatedPoint[x=3.0, y=4.0]

            ValidatedPoint p2 = new ValidatedPoint(-1.0, 4.0); // → throws
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage()); // → x must be >= 0
        }

        System.out.println();

        // ----------------------------------------------------------
        // Records can have instance methods too
        // ----------------------------------------------------------
        ValidatedPoint origin = new ValidatedPoint(0.0, 0.0);
        ValidatedPoint point  = new ValidatedPoint(3.0, 4.0);
        System.out.println("Distance: " + point.distanceTo(origin)); // → 5.0
    }
}

// ----------------------------------------------------------
// PersonBean — traditional mutable class with getters and setters
// ----------------------------------------------------------
class PersonBean {

    // Fields are private — access only through get/set methods
    private String name;
    private int    age;

    // Constructor
    PersonBean(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    // Getter — read access
    public String getName() { return name; }
    public int    getAge()  { return age;  }

    // Setter — write access with optional validation
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Name cannot be blank");
            return;
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 0 || age > 150) {
            System.out.println("Invalid age: " + age);
            return;
        }
        this.age = age;
    }

    @Override
    public String toString() {
        return "PersonBean{name='" + name + "', age=" + age + "}";
        // Note: must be written manually — unlike records which auto-generate this
    }
}

// ----------------------------------------------------------
// PersonRecord — Java 16+ record (immutable data carrier)
// Compiler generates constructor, getters, equals, hashCode, toString.
// ----------------------------------------------------------
record PersonRecord(String name, int age) {
    // Body is optional. Add instance methods here if needed.
}

// ----------------------------------------------------------
// ValidatedPoint — record with a compact constructor for validation
// ----------------------------------------------------------
record ValidatedPoint(double x, double y) {

    // Compact constructor — no parameter list; fields assigned automatically AFTER this block
    ValidatedPoint {
        if (x < 0) throw new IllegalArgumentException("x must be >= 0");
        if (y < 0) throw new IllegalArgumentException("y must be >= 0");
        // No need to write: this.x = x; — the compiler adds that for you
    }

    // Instance method inside a record — totally fine
    double distanceTo(ValidatedPoint other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
