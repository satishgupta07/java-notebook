package modernjava;

// ============================================================
// CONCEPT: Pattern Matching
// ============================================================
// Pattern matching reduces boilerplate when inspecting types.
//
// instanceof pattern matching (Java 16+):
//   if (obj instanceof String s) — binds s, no cast needed
//
// switch pattern matching (Java 21+):
//   switch with type patterns, guarded patterns, null handling
// ============================================================

public class PatternMatching {

    // ── Old-style instanceof (pre-Java-16) ───────────────────
    static String describeOld(Object obj) {
        if (obj instanceof String) {
            String s = (String) obj; // → explicit cast required
            return "String of length " + s.length();
        } else if (obj instanceof Integer) {
            Integer i = (Integer) obj;
            return "Integer: " + i;
        }
        return "Unknown: " + obj;
    }

    // ── New-style instanceof pattern matching (Java 16+) ─────
    // The variable `s` is declared AND bound in one step.
    // It is in scope inside the if-block (and for && chains).
    static String describeNew(Object obj) {
        if (obj instanceof String s) {          // s bound here, no cast
            return "String of length " + s.length();
        } else if (obj instanceof Integer i) {
            return "Integer: " + i;
        } else if (obj instanceof Double d && d > 0) { // guarded: && in pattern
            return "Positive double: " + d;
        }
        return "Unknown: " + obj;
    }

    // ── instanceof scope rules ────────────────────────────────
    static void scopeDemo(Object obj) {
        // Pattern variable available in the true branch and any && tail
        if (obj instanceof String s && s.length() > 3) {
            System.out.println("Long string: " + s.toUpperCase()); // s in scope
        }
        // s is NOT in scope here
        // System.out.println(s);  // ❌ compile error outside if-block
    }

    // ── Switch pattern matching (Java 21+) ───────────────────
    static String switchPattern(Object obj) {
        return switch (obj) {
            case Integer i  -> "int: " + i;
            case Double  d  -> "double: " + d;
            case String  s  -> "string: \"" + s + "\"";
            case int[]   a  -> "int array, length " + a.length;
            case null       -> "null value";      // explicit null case (Java 21+)
            default         -> "other: " + obj.getClass().getSimpleName();
        };
    }

    // ── Guarded patterns (when clause) ───────────────────────
    static String classify(Object obj) {
        return switch (obj) {
            case Integer i when i < 0    -> "negative int: " + i;
            case Integer i when i == 0   -> "zero";
            case Integer i               -> "positive int: " + i;  // catches rest of Integer
            case String  s when s.isEmpty() -> "empty string";
            case String  s when s.length() > 10 -> "long string: " + s;
            case String  s               -> "short string: " + s;
            case null                    -> "null";
            default                      -> "something else";
        };
    }

    // ── Sealed class + switch exhaustiveness ─────────────────
    sealed interface Vehicle permits Car, Truck, Motorcycle {}
    record Car(String model, int seats)    implements Vehicle {}
    record Truck(String model, double tons) implements Vehicle {}
    record Motorcycle(String model)         implements Vehicle {}

    static String describeVehicle(Vehicle v) {
        // No default needed — sealed hierarchy is exhaustive
        return switch (v) {
            case Car        c -> c.model() + " (car, " + c.seats() + " seats)";
            case Truck      t -> t.model() + " (truck, " + t.tons() + " tons)";
            case Motorcycle m -> m.model() + " (motorcycle)";
        };
    }

    // ── Deconstruction patterns (Java 21+) ───────────────────
    // Deconstruct records directly inside a case
    static String describePoint(Object obj) {
        return switch (obj) {
            case Point(double x, double y) when x == 0 && y == 0
                -> "origin";
            case Point(double x, double y) when x == 0
                -> "on y-axis at " + y;
            case Point(double x, double y) when y == 0
                -> "on x-axis at " + x;
            case Point(double x, double y)
                -> String.format("point (%.1f, %.1f)", x, y);
            default
                -> "not a point";
        };
    }

    record Point(double x, double y) {}

    public static void main(String[] args) {

        // ── instanceof old vs new ─────────────────────────────
        System.out.println("-- Old vs New instanceof --");
        System.out.println(describeOld("hello"));     // → String of length 5
        System.out.println(describeNew("hello"));     // → String of length 5
        System.out.println(describeNew(42));          // → Integer: 42
        System.out.println(describeNew(3.14));        // → Positive double: 3.14
        System.out.println(describeNew(-1.0));        // → Unknown: -1.0 (not positive)

        // ── scope rules ──────────────────────────────────────
        System.out.println("\n-- Scope rules --");
        scopeDemo("Hello World"); // → Long string: HELLO WORLD
        scopeDemo("Hi");          // → (nothing, length <= 3)

        // ── Switch patterns ───────────────────────────────────
        System.out.println("\n-- Switch patterns --");
        Object[] values = { 42, 3.14, "text", new int[]{1, 2}, null, true };
        for (Object v : values) {
            System.out.println(switchPattern(v));
        }

        // ── Guarded patterns ──────────────────────────────────
        System.out.println("\n-- Guarded patterns --");
        Object[] mixed = { -5, 0, 7, "", "hi", "a long string here", null, 3.14 };
        for (Object v : mixed) {
            System.out.println(classify(v));
        }

        // ── Sealed + switch ───────────────────────────────────
        System.out.println("\n-- Sealed vehicle switch --");
        Vehicle[] fleet = {
            new Car("Tesla Model 3", 5),
            new Truck("Ford F-150", 0.9),
            new Motorcycle("Honda CBR")
        };
        for (Vehicle v : fleet) {
            System.out.println(describeVehicle(v));
        }

        // ── Deconstruction patterns ───────────────────────────
        System.out.println("\n-- Deconstruction patterns --");
        Object[] points = {
            new Point(0, 0),
            new Point(0, 3),
            new Point(4, 0),
            new Point(3, 4),
            "not a point"
        };
        for (Object p : points) {
            System.out.println(describePoint(p));
        }
    }
}
