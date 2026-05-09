package modernjava;

// ============================================================
// CONCEPT: var — Local Variable Type Inference (Java 10+)
// ============================================================
// var tells the compiler to infer the variable's type from its
// initializer. The type is still static — it is fixed at compile
// time, not dynamic. var is just syntactic sugar.
// → var is NOT the same as JavaScript's var. It is NOT dynamic.
// ============================================================

import java.util.*;
import java.util.stream.Collectors;
import java.io.*;

public class VarKeyword {

    // var CANNOT be used here:
    // private var field = "hello";              // ❌ not allowed for fields
    // public var getField() { return "hi"; }    // ❌ not allowed for return types

    // ── Method receiving var CANNOT work either ───────────────
    // public void method(var param) { }         // ❌ not allowed for parameters

    public static void main(String[] args) {

        // ── Basic local variable inference ───────────────────
        var message = "Hello, var!";              // inferred as String
        var count   = 42;                         // inferred as int
        var pi      = 3.14159;                    // inferred as double
        var flag    = true;                       // inferred as boolean

        System.out.println(message);  // → Hello, var!
        System.out.println(count);    // → 42
        System.out.println(pi);       // → 3.14159

        // → The type is FIXED — you cannot assign a different type later
        // message = 100;             // ❌ compile error: int cannot be assigned to String

        // ── Collections ──────────────────────────────────────
        var names = new ArrayList<String>();      // inferred as ArrayList<String>
        names.add("Alice");
        names.add("Bob");
        System.out.println(names);    // → [Alice, Bob]

        var map = new HashMap<String, Integer>(); // inferred as HashMap<String, Integer>
        map.put("one", 1);
        map.put("two", 2);
        System.out.println(map);

        // ── For-each loop ─────────────────────────────────────
        var items = List.of("alpha", "beta", "gamma");
        for (var item : items) {      // item inferred as String
            System.out.println("  " + item.toUpperCase()); // String methods available
        }

        // ── Traditional for loop ──────────────────────────────
        for (var i = 0; i < 3; i++) { // i inferred as int
            System.out.print(i + " ");
        }
        System.out.println();

        // ── With streams (var for complex generic types) ──────
        // Without var: Map<String, List<String>> grouped = ...
        var grouped = items.stream()
            .collect(Collectors.groupingBy(s -> String.valueOf(s.charAt(0))));
        System.out.println("Grouped: " + grouped);

        // ── Try-with-resources ────────────────────────────────
        // var works inside try-with-resources
        try (var reader = new StringReader("test content")) {
            var buffer = new char[64];
            int read = reader.read(buffer);
            System.out.println("Read: " + new String(buffer, 0, read));
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }

        // ── Capturing anonymous type (unique to var) ──────────
        // With a named type you can't capture an anonymous class's extra method.
        // var lets you access it without creating a named interface.
        var anon = new Object() {
            String greet(String name) { return "Hello, " + name + "!"; }
        };
        System.out.println(anon.greet("World")); // → Hello, World!
        // Object anon2 = new Object() { ... };
        // anon2.greet("x");                    // ❌ Object doesn't have greet()

        // ── Where var CANNOT be used ──────────────────────────
        // var x;                               // ❌ no initializer — type unknown
        // var y = null;                        // ❌ null has no type
        // var a = 1, b = 2;                    // ❌ compound declaration not allowed
        // var[] arr = new String[3];           // ❌ var cannot be an array component type

        // ── Readability considerations ────────────────────────
        // GOOD: type is obvious from the right-hand side
        var sb    = new StringBuilder();          // → clearly a StringBuilder
        var today = java.time.LocalDate.now();    // → clearly a LocalDate

        // QUESTIONABLE: type is not obvious without reading the method
        var result = computeSomething();          // → what type does this return?
        System.out.println("Result type: " + result.getClass().getSimpleName());

        // RULE OF THUMB:
        // → Use var when the type is obvious from the initializer (new, literal, cast)
        // → Avoid var when it obscures what a method returns
        // → Always use var in for-each loops — it reduces noise
        // → Never use var just to avoid typing a long generic signature if it hurts clarity
    }

    static String computeSomething() {
        return "a string result"; // caller using var might not know it's String
    }
}
