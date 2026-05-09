package methods;

// ============================================================
// CONCEPT: Method Overloading & Varargs
// ============================================================
// Overloading lets you define multiple methods with the SAME
// name but DIFFERENT parameter lists. The compiler picks the
// best match at compile time based on the argument types and
// count — this is called static dispatch.
//
//  overloading      → same name, different signature
//  signature        → method name + parameter types (NOT return type)
//  varargs          → variable-length argument list: Type... name
//  widening         → Java auto-promotes smaller types (int → double)
//  most specific    → compiler prefers the closest type match
// ============================================================

public class Overloading {

    // ── 1. Basic overloading — different parameter count ─────────────
    static int add(int a, int b) {
        System.out.println("  add(int, int) called");
        return a + b;
    }

    static int add(int a, int b, int c) {
        System.out.println("  add(int, int, int) called");
        return a + b + c;
    }

    // ── 2. Overloading — different parameter types ────────────────────
    static void display(int value) {
        System.out.println("  display(int): " + value);
    }

    static void display(String value) {
        System.out.println("  display(String): " + value);
    }

    static void display(double value) {
        System.out.println("  display(double): " + value);
    }

    // ── 3. Overloading with widening — int vs double ──────────────────
    // If you pass an int and there's no int version, Java widens to double.
    static void wideningDemo(double value) {
        System.out.println("  wideningDemo(double): " + value);
    }
    // → calling wideningDemo(5) works — Java widens int 5 to double 5.0
    // → the compiler prefers an exact match; widening is the fallback

    // ── 4. Cannot overload by return type alone ───────────────────────
    // static int getValue()    { return 1; }   // ❌
    // static double getValue() { return 1.0; } // ❌ compile error — same signature
    // → the return type is NOT part of the method signature for overload resolution

    // ── 5. Varargs — variable-length argument list ────────────────────
    // Declared as Type... name — treated as an array inside the method
    // Varargs must be the LAST parameter in the list
    static void printAll(String label, String... items) {
        System.out.println("  " + label + ":");
        for (String item : items) {          // → items is a String[] inside here
            System.out.println("    - " + item);
        }
        System.out.println("  total: " + items.length);
    }

    // ── 6. Overloading + varargs — compiler picks the most specific ───
    // When an exact non-varargs match exists, it wins over the varargs version.
    static void log(String msg) {
        System.out.println("  log(String) — exact match: " + msg);
    }

    static void log(String... msgs) {
        System.out.print("  log(String...) — varargs: ");
        for (String m : msgs) System.out.print("[" + m + "] ");
        System.out.println();
    }

    // ── Main ──────────────────────────────────────────────────────────
    public static void main(String[] args) {

        // 1. Compiler resolves the right overload by argument count
        System.out.println("--- overload by count ---");
        System.out.println(add(2, 3));       // → add(int, int)      → 5
        System.out.println(add(1, 2, 3));    // → add(int, int, int) → 6

        // 2. Compiler resolves the right overload by argument type
        System.out.println("--- overload by type ---");
        display(42);          // → display(int)
        display("hello");     // → display(String)
        display(3.14);        // → display(double)

        // 3. Widening — no int version of wideningDemo, so int is promoted
        System.out.println("--- widening ---");
        wideningDemo(5);      // → int 5 is widened to double 5.0
        wideningDemo(5.5);    // → exact double match

        // 4. Varargs — called with 0, 1, or many arguments
        System.out.println("--- varargs ---");
        printAll("Colors", "red", "green", "blue");
        printAll("Single", "only one");
        printAll("Empty");      // → items.length == 0, loop body never runs

        // You can also pass an existing array to a varargs parameter
        String[] langs = {"Java", "Kotlin", "Scala"};
        printAll("JVM Languages", langs);   // → array passed directly

        // 5. Exact match beats varargs
        System.out.println("--- exact match beats varargs ---");
        log("hello");                        // → log(String) wins
        log("hello", "world");               // → log(String...) — no exact match

        // ── Key rules summary ─────────────────────────────────────────
        // → overload resolution order: exact match → widening → varargs
        // → two methods with the same name and same parameter types = compile error
        // → varargs creates ambiguity if overloaded carelessly — keep it simple
    }
}
