package foundations;

// ============================================================
// CONCEPT: Type Casting & Wrapper Classes
// ============================================================
// Java is strongly typed — you cannot mix types without an
// explicit conversion. Two forms exist:
//
//  Widening (implicit) → smaller type fits safely into larger type
//                        Java does this automatically, no cast needed
//  Narrowing (explicit) → larger type into smaller, must cast manually
//                         may lose data — truncates, does NOT round
//
// Widening chain (safe, automatic):
//   byte → short → int → long → float → double
//
// Wrapper classes wrap primitives as objects (needed for
// collections, generics, and utility methods):
//
//  byte    → Byte
//  short   → Short
//  int     → Integer
//  long    → Long
//  float   → Float
//  double  → Double
//  char    → Character
//  boolean → Boolean
//
//  Autoboxing   → primitive automatically wrapped into object
//  Unboxing     → object automatically unwrapped to primitive
// ============================================================

public class _02_type_casting {
    public static void main(String[] args) {

        // ── Widening (implicit) ───────────────────────────────────────
        // Java promotes the smaller type automatically — no cast needed
        byte b = 42;
        short s = b;        // byte → short  (automatic)
        int i = s;          // short → int   (automatic)
        long l = i;         // int → long    (automatic)
        float f = l;        // long → float  (automatic)
        double d = f;       // float → double (automatic)

        System.out.println("Widening chain: " + b + " → " + s + " → " + i
                + " → " + l + " → " + f + " → " + d);

        // ── Narrowing (explicit) ──────────────────────────────────────
        // Must use a cast — you are telling the compiler "I know what I'm doing"
        double price = 9.99;
        int truncated = (int) price;    // → 9  (decimal portion is dropped, NOT rounded)
        System.out.println("(int) 9.99 = " + truncated);    // → 9

        double rounded = Math.round(price);
        System.out.println("Math.round(9.99) = " + rounded); // → 10.0  (use Math.round to round)

        long bigNumber = 1_000_000_000_000L;
        int overflow = (int) bigNumber; // → data loss: value wraps around
        System.out.println("(int) 1_000_000_000_000L = " + overflow); // → unpredictable value

        // Casting between numeric types
        int dollars = 7;
        int cents = 2;
        double wrong = dollars / cents;         // → 3.0  integer division first, then widened
        double correct = (double) dollars / cents; // → 3.5  cast before dividing
        System.out.println("7/2 without cast: " + wrong);   // → 3.0
        System.out.println("7/2 with cast:    " + correct); // → 3.5

        // ── Autoboxing ────────────────────────────────────────────────
        // Primitive → Wrapper Object (Java does this automatically since Java 5)
        int primitiveInt = 100;
        Integer boxedInt = primitiveInt;        // autoboxing: int → Integer
        System.out.println("Boxed Integer: " + boxedInt);

        // ── Unboxing ──────────────────────────────────────────────────
        // Wrapper Object → Primitive (also automatic)
        Integer wrappedValue = 200;
        int unboxedValue = wrappedValue;        // unboxing: Integer → int
        System.out.println("Unboxed int: " + unboxedValue);

        // ── Wrapper utility methods ───────────────────────────────────

        // Parsing strings to numbers — extremely common in real code
        String numberStr = "42";
        int parsed = Integer.parseInt(numberStr);       // String → int
        double parsedDouble = Double.parseDouble("3.14"); // String → double
        System.out.println("Parsed int:    " + parsed);
        System.out.println("Parsed double: " + parsedDouble);

        // Converting numbers to strings
        String intAsString = Integer.toString(99);      // int → String
        String alsoWorks = String.valueOf(99);           // works for any primitive
        System.out.println("int to String: " + intAsString);

        // Integer.parseInt("abc");                     // ❌ runtime: NumberFormatException — not a valid number

        // Min/Max boundaries for int
        System.out.println("Integer.MAX_VALUE: " + Integer.MAX_VALUE);  // 2,147,483,647
        System.out.println("Integer.MIN_VALUE: " + Integer.MIN_VALUE);  // -2,147,483,648

        // Same constants exist for all numeric wrappers
        System.out.println("Long.MAX_VALUE:    " + Long.MAX_VALUE);
        System.out.println("Double.MAX_VALUE:  " + Double.MAX_VALUE);

        // Checking if a string is numeric before parsing
        String maybeNumber = "123";
        try {
            int safe = Integer.parseInt(maybeNumber);
            System.out.println("Valid number: " + safe);
        } catch (NumberFormatException e) {
            System.out.println("Not a valid integer");
        }
    }
}
