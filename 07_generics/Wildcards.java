package generics;

// ============================================================
// CONCEPT: Wildcards in Generics
// ============================================================
// Wildcards (?) represent an unknown type in generic code.
// They solve the problem that generic types are invariant:
// List<Dog> is NOT a List<Animal>, even if Dog extends Animal.
// Three flavours: unbounded, upper-bounded, lower-bounded.
// ============================================================

import java.util.ArrayList;
import java.util.List;

// Simple hierarchy for examples
class Animal {
    String name;
    Animal(String name) { this.name = name; }
    public String toString() { return "Animal(" + name + ")"; }
}

class Dog extends Animal {
    Dog(String name) { super(name); }
    public String toString() { return "Dog(" + name + ")"; }
}

class Cat extends Animal {
    Cat(String name) { super(name); }
    public String toString() { return "Cat(" + name + ")"; }
}

public class Wildcards {

    // ── Unbounded Wildcard: List<?> ──────────────────────────
    // Accepts a list of ANY type — useful for read-only iteration
    // You can only read as Object; you cannot add (except null)
    static void printAll(List<?> list) {
        for (Object item : list) {      // → reads as Object
            System.out.println("  " + item);
        }
    }

    // ── Upper-Bounded Wildcard: ? extends Number ────────────
    // PRODUCER: you can READ elements as Number (or subtype)
    // You CANNOT add to the list (compiler can't guarantee type safety)
    static double sumList(List<? extends Number> list) {
        double total = 0;
        for (Number n : list) {         // → safe to read as Number
            total += n.doubleValue();
        }
        // list.add(1);                 // ❌ cannot add — type unknown at compile time
        return total;
    }

    // ── Lower-Bounded Wildcard: ? super Integer ─────────────
    // CONSUMER: you can WRITE Integer (or subtypes) into the list
    // You can only read elements as Object
    static void addIntegers(List<? super Integer> list) {
        list.add(10);                   // → safe to add Integer
        list.add(20);
        list.add(30);
        // Integer x = list.get(0);    // ❌ can't read back as Integer — might be Number or Object
        Object x = list.get(0);        // → must read as Object
        System.out.println("  First element as Object: " + x);
    }

    public static void main(String[] args) {

        // ── Invariance: why List<Dog> is NOT a List<Animal> ──
        // If it were allowed:
        //   List<Dog> dogs = new ArrayList<>();
        //   List<Animal> animals = dogs;  // ❌ compile error — not allowed
        //   animals.add(new Cat("Tom"));  // would corrupt the dogs list!
        // Generics are INVARIANT to prevent heap pollution.
        // → Use wildcards when you need flexibility across subtypes.

        // ── Unbounded wildcard ───────────────────────────────
        List<String>  strings  = List.of("alpha", "beta", "gamma");
        List<Integer> integers = List.of(1, 2, 3);

        System.out.println("Strings:");
        printAll(strings);
        System.out.println("Integers:");
        printAll(integers);

        // ── Upper-bounded wildcard (extends) — read-only ─────
        List<Integer> ints    = List.of(1, 2, 3, 4, 5);
        List<Double>  doubles = List.of(1.1, 2.2, 3.3);

        System.out.println("Sum of ints:    " + sumList(ints));     // → 15.0
        System.out.println("Sum of doubles: " + sumList(doubles));  // → 6.6

        // ── Lower-bounded wildcard (super) — write-safe ──────
        List<Number> numbers = new ArrayList<>();
        addIntegers(numbers);           // List<Number> accepts Integer writes
        System.out.println("Numbers list: " + numbers);            // → [10, 20, 30]

        List<Object> objects = new ArrayList<>();
        addIntegers(objects);           // List<Object> also works — Integer is-a Object
        System.out.println("Objects list: " + objects);            // → [10, 20, 30]

        // List<Integer> only = new ArrayList<>();
        // addIntegers(only);           // ❌ List<Integer> does not satisfy ? super Integer
        //                              //    (well, Integer super Integer is valid, but
        //                              //    you generally pass supertypes for flexibility)

        // ── PECS Rule: Producer Extends, Consumer Super ──────
        // → Use <? extends T> when the list PRODUCES (you read from it)
        // → Use <? super T>   when the list CONSUMES (you write into it)
        // → Use <?>           when you neither read typed nor write
        //
        // Example: Collections.copy(dest, src)
        //   static <T> void copy(List<? super T> dest,   // consumer — writes T
        //                        List<? extends T> src)  // producer — reads T

        System.out.println("\nPECS summary:");
        System.out.println("  sumList uses <? extends Number> — it READS numbers (Producer Extends)");
        System.out.println("  addIntegers uses <? super Integer> — it WRITES integers (Consumer Super)");
    }
}
