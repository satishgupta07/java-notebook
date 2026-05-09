package methods;

// ============================================================
// CONCEPT: Methods — Definition, Parameters, Return Types
// ============================================================
// A method is a named block of code that performs a task.
// Every method must declare what it returns (or void if nothing).
// In Java, ALL code lives inside a class — there are no
// standalone functions like in JavaScript.
//
//  access modifier  → who can call this method (public, private…)
//  return type      → the type of value returned (int, String, void…)
//  void             → method performs an action but returns nothing
//  parameters       → inputs declared with type and name
//  return           → exits the method and sends back a value
//  overloading      → same method name, different parameter lists
//  scope            → where a variable is accessible
// ============================================================

public class Methods {

    // ── Instance variable (field) — lives on the object ──────────────
    // Accessible by all methods in this class
    static int instanceCounter = 0;   // static so it works without creating an object

    // ── 1. Method with no parameters, no return value (void) ─────────
    static void greet() {
        System.out.println("Hello from greet()");
        // → no return statement needed for void methods
    }

    // ── 2. Method with parameters and a return value ──────────────────
    // Access modifier: static (callable without an instance for this demo)
    // Return type: int
    static int add(int a, int b) {
        return a + b;   // → return exits the method and sends back a + b
    }

    // ── 3. Primitives are passed by VALUE ─────────────────────────────
    // The method receives a COPY — changes inside don't affect the caller
    static void tryToDouble(int value) {
        value = value * 2;   // → modifies the local copy only
        System.out.println("Inside tryToDouble: " + value);
    }

    // ── 4. Objects are passed by REFERENCE (the reference is copied) ──
    // The method gets a copy of the reference — both point to the same object.
    // Mutating the object's contents IS visible to the caller.
    // Reassigning the reference is NOT visible to the caller.
    static void appendBang(StringBuilder sb) {
        sb.append("!");         // → mutates the object — caller sees this
        // sb = new StringBuilder("replaced");  // would NOT be seen by caller
    }

    // ── 5. Default parameter workaround — method overloading ─────────
    // Java has no default parameter values like Python or JS.
    // Solution: overload the method with fewer parameters.
    static void printMessage(String text, int repeat) {
        for (int i = 0; i < repeat; i++) {
            System.out.println(text);
        }
    }

    static void printMessage(String text) {
        printMessage(text, 1);  // → delegates to the full version with a default
    }

    // ── 6. Returning multiple values — array workaround ──────────────
    // Java methods can only return ONE value.
    // Workaround: return an array (or a dedicated class, or a record).
    static int[] minMax(int[] arr) {
        int min = arr[0];
        int max = arr[0];
        for (int val : arr) {
            if (val < min) min = val;
            if (val > max) max = val;
        }
        return new int[]{min, max};   // → pack two values into an array
    }

    // ── 7. Variable scope — local vs instance ─────────────────────────
    static void demonstrateScope() {
        int localVar = 42;              // local — only exists inside this method
        instanceCounter++;              // instance/class variable — shared state

        System.out.println("localVar: " + localVar);
        System.out.println("instanceCounter: " + instanceCounter);
    }   // → localVar is destroyed here; instanceCounter persists

    // ── Main ──────────────────────────────────────────────────────────
    public static void main(String[] args) {

        // 1. Calling void method
        greet();                        // → "Hello from greet()"

        // 2. Calling method with return value
        int sum = add(3, 7);
        System.out.println("3 + 7 = " + sum);   // → 10

        // 3. Pass by value — primitives
        int original = 5;
        tryToDouble(original);
        System.out.println("After tryToDouble, original: " + original);
        // → still 5 — the method only modified its own copy

        // 4. Pass by reference — objects
        StringBuilder message = new StringBuilder("Hello");
        appendBang(message);
        System.out.println("After appendBang: " + message);
        // → "Hello!" — the mutation is visible because both sides share the object

        // 5. Overloaded default-parameter workaround
        printMessage("Java!");          // → prints once (default)
        printMessage("Hello", 3);       // → prints three times

        // 6. Returning multiple values via array
        int[] data = {4, 9, 1, 7, 2};
        int[] result = minMax(data);
        System.out.println("Min: " + result[0] + ", Max: " + result[1]);
        // → Min: 1, Max: 9

        // 7. Variable scope
        demonstrateScope();             // instanceCounter → 1
        demonstrateScope();             // instanceCounter → 2
        // System.out.println(localVar); // ❌ compile error — localVar is out of scope

        // ── Call stack note ───────────────────────────────────────────
        // → each method call pushes a "frame" onto the call stack
        // → the frame holds local variables and the return address
        // → when the method returns, its frame is popped off
        // → deep recursion or large local arrays can cause StackOverflowError
    }
}
