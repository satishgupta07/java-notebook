package oop;

// ============================================================
// CONCEPT: Interfaces
// ============================================================
// An interface is a PURE CONTRACT — it says "any class that
// implements me must provide these methods."
//
// Key ideas:
//   • `interface` keyword to declare; `implements` to use
//   • A class can implement MULTIPLE interfaces (unlike extends)
//   • All interface methods are implicitly public abstract
//     (unless marked default or static — Java 8+)
//   • default method  — has a body; implementing class inherits it
//     or can override it
//   • static method   — called on the interface itself, not an instance
//   • @FunctionalInterface — an interface with exactly ONE abstract method;
//     can be used with lambda expressions (see 08_functional.java)
// ============================================================

class Interfaces {
    public static void main(String[] args) {

        // ----------------------------------------------------------
        // A class that implements two interfaces
        // ----------------------------------------------------------
        Duck duck = new Duck("Donald");

        // Duck satisfies the Flyable contract
        duck.fly();          // → Donald is flying!
        duck.land();         // → Donald has landed (default method from Flyable)

        // Duck also satisfies the Swimmable contract
        duck.swim();         // → Donald is swimming!
        duck.dive();         // → Donald dives 2 metres  (default method from Swimmable)

        // Duck's own method
        duck.quack();        // → Donald says: Quack!

        System.out.println();

        // ----------------------------------------------------------
        // Interface type as a reference — only the contract is visible
        // ----------------------------------------------------------
        Flyable flyer = new Duck("Daffy");
        flyer.fly();    // ✔ — fly() is part of Flyable
        // flyer.swim(); // ❌ compile error — Swimmable method not in Flyable reference

        System.out.println();

        // ----------------------------------------------------------
        // Static method on an interface — called on the interface itself
        // ----------------------------------------------------------
        System.out.println(Flyable.maxAltitude()); // → Max altitude: 3000 m

        System.out.println();

        // ----------------------------------------------------------
        // @FunctionalInterface — single abstract method; used with lambdas
        // ----------------------------------------------------------
        // Traditional: anonymous class
        Greetable formalGreeter = new Greetable() {
            @Override
            public String greet(String name) {
                return "Good day, " + name + ".";
            }
        };

        // Lambda (cleaner) — works because Greetable has exactly one abstract method
        Greetable casualGreeter = name -> "Hey, " + name + "!";

        System.out.println(formalGreeter.greet("Alice")); // → Good day, Alice.
        System.out.println(casualGreeter.greet("Bob"));   // → Hey, Bob!
    }
}

// ----------------------------------------------------------
// Flyable interface
// ----------------------------------------------------------
interface Flyable {

    // Abstract method — implementing class MUST provide this
    void fly();

    // default method — implementing class INHERITS this for free
    // Override it if you need different behaviour
    default void land() {
        System.out.println("has landed");
    }

    // static method — utility tied to the concept, not to any instance
    static String maxAltitude() {
        return "Max altitude: 3000 m";
    }
}

// ----------------------------------------------------------
// Swimmable interface
// ----------------------------------------------------------
interface Swimmable {

    void swim();

    default void dive() {
        System.out.println("dives 2 metres");
    }
}

// ----------------------------------------------------------
// Duck — implements BOTH interfaces (multiple interface implementation)
// ----------------------------------------------------------
class Duck implements Flyable, Swimmable {

    private String name;

    Duck(String name) {
        this.name = name;
    }

    // Must implement all abstract methods from both interfaces
    @Override
    public void fly() {
        System.out.println(name + " is flying!");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming!");
    }

    // Overriding a default method — optional, but shows how it works
    @Override
    public void land() {
        System.out.println(name + " has landed"); // → customised version
    }

    @Override
    public void dive() {
        System.out.println(name + " dives 2 metres");
    }

    void quack() {
        System.out.println(name + " says: Quack!");
    }
}

// ----------------------------------------------------------
// @FunctionalInterface — exactly ONE abstract method
// ----------------------------------------------------------
@FunctionalInterface
interface Greetable {
    String greet(String name); // the single abstract method

    // Adding a second abstract method here would break @FunctionalInterface:
    // void goodbye(); // ❌ compile error — not a functional interface anymore
}
