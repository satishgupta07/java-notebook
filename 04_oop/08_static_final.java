package oop;

// ============================================================
// CONCEPT: static and final
// ============================================================
// `static` — belongs to the CLASS, not to any individual object.
//   • static field   : shared by ALL instances (one copy for the class)
//   • static method  : can be called without creating an object
//   • static block   : runs ONCE when the class is first loaded by the JVM
//
// `final` — means "this cannot be changed after assignment".
//   • final field    : value is set once (in constructor or at declaration)
//                      → use UPPER_SNAKE_CASE for constants
//   • final method   : cannot be overridden by a subclass
//   • final class    : cannot be extended at all (e.g. java.lang.String)
// ============================================================

class StaticFinal {
    public static void main(String[] args) {

        // ----------------------------------------------------------
        // Static field — shared counter across ALL instances
        // ----------------------------------------------------------
        System.out.println("Count before any objects: " + Counter.count); // → 0

        Counter c1 = new Counter("First");
        Counter c2 = new Counter("Second");
        Counter c3 = new Counter("Third");

        // All three objects share the same `count` field
        System.out.println("Count after 3 objects: " + Counter.count); // → 3

        // Calling static method — no instance needed
        Counter.showCount(); // → Total counters created: 3

        System.out.println();

        // ----------------------------------------------------------
        // Static constant (static + final)
        // ----------------------------------------------------------
        // Access via the class name — no object required
        System.out.println("Max value: " + AppConfig.MAX_VALUE);    // → 100
        System.out.println("App name:  " + AppConfig.APP_NAME);     // → MyApp

        // AppConfig.MAX_VALUE = 200; // ❌ compile error — final field cannot be reassigned

        System.out.println();

        // ----------------------------------------------------------
        // Static block output (already ran when class was first loaded)
        // ----------------------------------------------------------
        // The static block in Counter printed "Counter class loaded!" before
        // main() began, because the JVM loaded Counter to resolve Counter.count.

        // ----------------------------------------------------------
        // final method — cannot be overridden
        // ----------------------------------------------------------
        Vehicle car = new Vehicle("Tesla");
        car.describe();      // → Vehicle: Tesla

        // Car2 extends Vehicle but cannot override getType()
        // because getType() is declared final in Vehicle:
        // class Car2 extends Vehicle {
        //     @Override String getType() { return "car"; } // ❌ compile error
        // }

        System.out.println();

        // ----------------------------------------------------------
        // final local variable — set once, never reassigned
        // ----------------------------------------------------------
        final int maxRetries = 3;
        // maxRetries = 5; // ❌ compile error — final variable already assigned
        System.out.println("Max retries: " + maxRetries);

        // ----------------------------------------------------------
        // final class — String cannot be extended
        // ----------------------------------------------------------
        // class MyString extends String { } // ❌ compile error — String is final
        String s = "immutable"; // String is final; you get a new object, never mutated
        System.out.println(s.toUpperCase()); // → IMMUTABLE  (new String returned)
    }
}

// ----------------------------------------------------------
// Counter — demonstrates static field, static method, static block
// ----------------------------------------------------------
class Counter {

    // static field — ONE shared copy, lives on the class, not each object
    static int count = 0;

    String name; // instance field — each object has its own

    // static block — runs ONCE when the class is first loaded by the JVM
    static {
        System.out.println("Counter class loaded!");
        // Could initialise static resources here (DB connections, config, etc.)
    }

    Counter(String name) {
        this.name = name;
        count++;   // every new Counter increments the shared counter
        System.out.println("Created counter: " + name + " (total: " + count + ")");
    }

    // static method — no `this`, no access to instance fields
    static void showCount() {
        System.out.println("Total counters created: " + count);
        // System.out.println(name); // ❌ compile error — `name` is an instance field
    }
}

// ----------------------------------------------------------
// AppConfig — static + final constants (utility / config class)
// ----------------------------------------------------------
class AppConfig {
    // Convention: UPPER_SNAKE_CASE for constants
    static final int    MAX_VALUE = 100;
    static final String APP_NAME  = "MyApp";

    // Private constructor — no one should instantiate a constants class
    private AppConfig() { }
}

// ----------------------------------------------------------
// Vehicle — demonstrates final method
// ----------------------------------------------------------
class Vehicle {
    private String name;

    Vehicle(String name) { this.name = name; }

    void describe() {
        System.out.println("Vehicle: " + name + " | Type: " + getType());
    }

    // final method — subclasses cannot override this
    final String getType() {
        return "generic vehicle";
    }
}
