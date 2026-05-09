package oop;

// ============================================================
// CONCEPT: Polymorphism
// ============================================================
// Polymorphism = "many forms". One interface, many behaviours.
//
// Two kinds in Java:
//   1. Compile-time polymorphism — method OVERLOADING
//      Same method name, different parameter lists.
//      Resolved at compile time by the compiler.
//
//   2. Runtime polymorphism — method OVERRIDING
//      Subclass redefines a parent method.
//      The JVM decides WHICH version to call at runtime based on
//      the actual object type, not the reference type.
//
// Other key ideas:
//   • Animal reference can hold a Dog object (upcasting — implicit)
//   • instanceof — checks actual runtime type before casting
//   • Casting — treating a parent reference as a child type (explicit)
// ============================================================

import java.util.ArrayList;
import java.util.List;

class Polymorphism {
    public static void main(String[] args) {

        // ----------------------------------------------------------
        // 1. Compile-time polymorphism — method overloading
        // ----------------------------------------------------------
        // The Printer class has three print() methods — same name, different params.
        // The compiler picks the right one based on argument types at compile time.
        Printer printer = new Printer();
        printer.print(42);           // → Printing int: 42
        printer.print("hello");      // → Printing String: hello
        printer.print(3.14);         // → Printing double: 3.14

        System.out.println();

        // ----------------------------------------------------------
        // 2. Runtime polymorphism — method overriding via a parent reference
        // ----------------------------------------------------------
        // The reference type is Animal, but the actual objects are Dog and Cat.
        // Java calls the OVERRIDDEN version in the actual object's class at runtime.
        Animal2 a1 = new Dog2("Rex");    // upcasting — Dog2 IS-A Animal2
        Animal2 a2 = new Cat2("Whiskers");
        Animal2 a3 = new Animal2("Unnamed");

        a1.makeSound(); // → Rex says: Woof!    ← Dog2's version
        a2.makeSound(); // → Whiskers says: Meow! ← Cat2's version
        a3.makeSound(); // → Unnamed makes a sound ← Animal2's own version

        System.out.println();

        // ----------------------------------------------------------
        // 3. Polymorphic list — treat mixed objects uniformly
        // ----------------------------------------------------------
        List<Animal2> animals = new ArrayList<>();
        animals.add(new Dog2("Buddy"));
        animals.add(new Cat2("Luna"));
        animals.add(new Dog2("Max"));
        animals.add(new Cat2("Mochi"));

        // We don't need to know the exact type — makeSound() does the right thing
        for (Animal2 animal : animals) {
            animal.makeSound();
        }

        System.out.println();

        // ----------------------------------------------------------
        // 4. instanceof + casting
        // ----------------------------------------------------------
        // When you have a parent reference and need to call a child-only method,
        // check with instanceof FIRST, then cast to the child type.
        for (Animal2 animal : animals) {
            if (animal instanceof Dog2) {
                Dog2 dog = (Dog2) animal;  // explicit downcast — safe after instanceof
                dog.fetch();               // Dog2-only method
            }
        }

        // Casting without instanceof check can crash:
        // Dog2 bad = (Dog2) a2; // ❌ ClassCastException — a2 is actually a Cat2

        // ----------------------------------------------------------
        // Java 16+ pattern matching instanceof — combines check + cast in one line
        // ----------------------------------------------------------
        System.out.println();
        for (Animal2 animal : animals) {
            if (animal instanceof Cat2 cat) {    // → declares `cat` automatically
                cat.purr();                      // Cat2-only method — no manual cast
            }
        }
    }
}

// ----------------------------------------------------------
// Printer — demonstrates compile-time polymorphism (overloading)
// ----------------------------------------------------------
class Printer {
    void print(int value)    { System.out.println("Printing int: "    + value); }
    void print(String value) { System.out.println("Printing String: " + value); }
    void print(double value) { System.out.println("Printing double: " + value); }
    // Same name — different parameter types; compiler resolves at compile time
}

// ----------------------------------------------------------
// Animal2 hierarchy — demonstrates runtime polymorphism (overriding)
// (Named Animal2 to avoid clash with Animal in 04_inheritance.java
//  when both files are compiled together)
// ----------------------------------------------------------
class Animal2 {
    String name;
    Animal2(String name) { this.name = name; }

    void makeSound() {
        System.out.println(name + " makes a sound");
    }
}

class Dog2 extends Animal2 {
    Dog2(String name) { super(name); }

    @Override
    void makeSound() {
        System.out.println(name + " says: Woof!");
    }

    void fetch() {
        System.out.println(name + " fetches the ball!");
    }
}

class Cat2 extends Animal2 {
    Cat2(String name) { super(name); }

    @Override
    void makeSound() {
        System.out.println(name + " says: Meow!");
    }

    void purr() {
        System.out.println(name + " is purring...");
    }
}
