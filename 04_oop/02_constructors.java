package oop;

// ============================================================
// CONCEPT: Constructors
// ============================================================
// A constructor is a special method called automatically when an
// object is created with `new`. It has the same name as the class
// and no return type.
//
// Key topics:
//   • Default constructor (no-arg)
//   • Parameterized constructor
//   • `this` keyword — refers to the current object
//   • Constructor chaining with this() — one constructor calling another
// ============================================================

class Constructors {
    public static void main(String[] args) {

        // ----------------------------------------------------------
        // Default (no-arg) constructor
        // ----------------------------------------------------------
        Person p1 = new Person();              // uses no-arg constructor
        p1.introduce();                        // → Hi, I'm Unknown, age 0

        // ----------------------------------------------------------
        // Parameterized constructor — provide all values upfront
        // ----------------------------------------------------------
        Person p2 = new Person("Alice", 30);
        p2.introduce();                        // → Hi, I'm Alice, age 30

        // ----------------------------------------------------------
        // Constructor chaining with this()
        // ----------------------------------------------------------
        // The single-parameter constructor calls the two-parameter
        // one via this(name, 0) — avoids duplicating initialisation logic.
        Person p3 = new Person("Bob");
        p3.introduce();                        // → Hi, I'm Bob, age 0

        // ----------------------------------------------------------
        // `this` disambiguates field vs parameter
        // ----------------------------------------------------------
        // Inside a constructor or method, if a parameter has the same
        // name as a field, `this.field` refers to the field.
        //
        //   void setName(String name) {
        //       name = name;        // ❌ assigns parameter to itself — field unchanged
        //       this.name = name;   // ✔  assigns parameter to the field
        //   }

        // ----------------------------------------------------------
        // `this` used as a reference to the current object
        // ----------------------------------------------------------
        Person p4 = new Person("Clara", 25);
        System.out.println(p4.isSamePerson(p4)); // → true  (same reference)
        System.out.println(p4.isSamePerson(p2)); // → false (different object)
    }
}

// ----------------------------------------------------------
// Person — demonstrates all constructor patterns
// ----------------------------------------------------------
class Person {

    String name;
    int    age;

    // 1. Default (no-arg) constructor
    //    Java auto-generates this ONLY when no constructor is written.
    //    Once you write ANY constructor, you must write this explicitly
    //    if you still want a no-arg version.
    Person() {
        this("Unknown", 0); // → delegates to the two-param constructor
    }

    // 2. Single-param constructor — chains to the two-param constructor
    Person(String name) {
        this(name, 0);       // constructor chaining: this() must be first line
    }

    // 3. Fully parameterised constructor — the "real" initialisation
    Person(String name, int age) {
        // `this.name` = the field; `name` = the parameter
        this.name = name;
        this.age  = age;
    }

    // Instance method — uses `this` implicitly to access fields
    void introduce() {
        System.out.println("Hi, I'm " + name + ", age " + age);
    }

    // `this` passed as an explicit reference — compares object identity
    boolean isSamePerson(Person other) {
        return this == other; // → true only if both references point to the same object
    }
}
