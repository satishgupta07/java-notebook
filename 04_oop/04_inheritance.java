package oop;

// ============================================================
// CONCEPT: Inheritance
// ============================================================
// Inheritance lets one class (child/subclass) acquire the fields
// and methods of another class (parent/superclass) using `extends`.
//
// Key ideas:
//   • "is-a" relationship — a Dog IS-A Animal
//   • super() — calls the parent constructor (must be first line)
//   • @Override — overrides a parent method in the child
//   • super.method() — calls the parent version of an overridden method
//   • Every class implicitly extends Object (the root of all classes)
// ============================================================

class Inheritance {
    public static void main(String[] args) {

        // ----------------------------------------------------------
        // Instantiate the parent class directly
        // ----------------------------------------------------------
        Animal genericAnimal = new Animal("Generic Animal", 3);
        genericAnimal.eat();       // → Generic Animal is eating
        genericAnimal.sleep();     // → Generic Animal is sleeping  (inherited by all)
        genericAnimal.describe();  // → Animal: Generic Animal, Age: 3

        System.out.println();

        // ----------------------------------------------------------
        // Instantiate the subclass — inherits + adds behaviour
        // ----------------------------------------------------------
        Dog dog = new Dog("Rex", 5, "Labrador");
        dog.eat();         // → Rex is eating  (inherited from Animal)
        dog.sleep();       // → Rex is sleeping  (inherited from Animal)
        dog.describe();    // → Animal: Rex, Age: 5 | Breed: Labrador  (overridden)
        dog.fetch();       // → Rex is fetching the ball!  (Dog-only method)

        System.out.println();

        // ----------------------------------------------------------
        // Calling super.method() from inside the override
        // ----------------------------------------------------------
        // Dog.describe() calls super.describe() first, then adds its own output.
        // This reuses the parent logic rather than duplicating it.

        // ----------------------------------------------------------
        // Object as the root class
        // ----------------------------------------------------------
        // Every class inherits from Object automatically.
        // toString(), equals(), hashCode() all come from Object.
        System.out.println(dog.toString());        // → default Object toString
        System.out.println(dog instanceof Animal); // → true  (is-a check)
        System.out.println(dog instanceof Object); // → true  (everything is an Object)

        // ----------------------------------------------------------
        // Java does NOT support multiple inheritance with classes
        // ----------------------------------------------------------
        // class Mule extends Donkey, Horse { } // ❌ compile error
        // Use interfaces for multiple inheritance of behaviour (see 07_interfaces.java)
    }
}

// ----------------------------------------------------------
// Animal — parent / superclass
// ----------------------------------------------------------
class Animal {

    String name; // package-private so subclasses in this file can read them
    int    age;

    // Parent constructor
    Animal(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    void eat() {
        System.out.println(name + " is eating");
    }

    void sleep() {
        System.out.println(name + " is sleeping");
    }

    void describe() {
        System.out.println("Animal: " + name + ", Age: " + age);
    }
}

// ----------------------------------------------------------
// Dog — child / subclass, extends Animal
// ----------------------------------------------------------
class Dog extends Animal {

    String breed; // extra field specific to Dog

    // Child constructor must call super() as the FIRST statement
    Dog(String name, int age, String breed) {
        super(name, age);   // → calls Animal(name, age) constructor
        this.breed = breed;
    }

    // @Override tells the compiler "this intentionally replaces the parent method"
    // Compiler error if the parent has no such method — catches typos
    @Override
    void describe() {
        super.describe();   // → reuse Animal's output first
        System.out.println("  Breed: " + breed); // → then add Dog-specific info
    }

    // Method only available on Dog, not on Animal
    void fetch() {
        System.out.println(name + " is fetching the ball!");
    }
}
