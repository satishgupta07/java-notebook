package oop;

// ============================================================
// CONCEPT: Classes and Objects
// ============================================================
// A class is a blueprint for creating objects.
// An object is an instance of a class, created with the `new`
// keyword. Objects live on the Heap; references live on the Stack.
// ============================================================

class ClassesObjects {
    public static void main(String[] args) {

        // ----------------------------------------------------------
        // Creating objects with `new`
        // ----------------------------------------------------------
        // `new Car(...)` allocates memory on the Heap and returns
        // a reference. That reference is stored on the Stack.
        Car car1 = new Car("Toyota", "Camry", 2022);
        Car car2 = new Car("Honda",  "Civic", 2020);

        // Calling instance methods via the reference
        car1.describe(); // → Toyota Camry (2022)
        car2.describe(); // → Honda Civic (2020)

        // Accessing fields directly (they are public here for demo)
        System.out.println("Car1 make: " + car1.make);   // → Toyota
        System.out.println("Car2 year: " + car2.year);   // → 2020

        // ----------------------------------------------------------
        // Multiple objects from one class
        // ----------------------------------------------------------
        // Each object has its OWN copy of instance fields.
        car1.year = 2023;                        // only car1 changes
        System.out.println(car1.year);           // → 2023
        System.out.println(car2.year);           // → 2020  (unchanged)

        // ----------------------------------------------------------
        // Null reference
        // ----------------------------------------------------------
        Car emptyCar = null;   // reference exists on Stack, points nowhere

        // emptyCar.describe();  // ❌ NullPointerException — no object exists

        // Always guard against null before using a reference
        if (emptyCar != null) {
            emptyCar.describe();
        } else {
            System.out.println("emptyCar is null — no object to call");
        }

        // ----------------------------------------------------------
        // Memory picture
        // ----------------------------------------------------------
        // Stack                  Heap
        // ─────────────────      ──────────────────────────────
        // car1  ──────────────►  Car { make="Toyota", model="Camry", year=2023 }
        // car2  ──────────────►  Car { make="Honda",  model="Civic", year=2020 }
        // emptyCar = null        (nothing)

        // Assigning one reference to another does NOT copy the object
        Car car3 = car1;  // car3 points to the SAME object as car1
        car3.year = 2024;
        System.out.println(car1.year); // → 2024  (same object was mutated)
    }
}

// ----------------------------------------------------------
// Helper class — package-private (no `public` keyword)
// Multiple classes in one file are fine as long as only ONE is public.
// ----------------------------------------------------------
class Car {
    // Instance fields — each object gets its own copy
    String make;   // brand name, e.g. "Toyota"
    String model;  // model name, e.g. "Camry"
    int    year;   // model year, e.g. 2022

    // Constructor — initialises the object when `new Car(...)` is called
    Car(String make, String model, int year) {
        this.make  = make;   // `this.make`  = field; `make`  = parameter
        this.model = model;
        this.year  = year;
    }

    // Instance method — operates on the fields of this specific object
    void describe() {
        System.out.println(make + " " + model + " (" + year + ")");
    }
}
