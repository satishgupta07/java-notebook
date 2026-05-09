package foundations;

// ============================================================
// CONCEPT: Variables & Primitive Data Types
// ============================================================
// Java has 8 built-in primitive types that store raw values
// directly in memory (not as objects).
//
// All variables must be declared with a type before use.
// Local variables MUST be initialized before reading.
// Instance variables get default values automatically.
//
//  byte      → 8-bit  integer  | -128 to 127
//  short     → 16-bit integer  | -32,768 to 32,767
//  int       → 32-bit integer  | ~-2.1 billion to 2.1 billion  (most common)
//  long      → 64-bit integer  | very large numbers, add L suffix
//  float     → 32-bit decimal  | ~6-7 decimal digits, add f suffix
//  double    → 64-bit decimal  | ~15-16 decimal digits (most common)
//  char      → 16-bit Unicode  | single character in single quotes 'A'
//  boolean   → true / false    | no numeric equivalent (unlike C)
//
//  final     → value cannot be reassigned (constant)
//  UPPER_SNAKE_CASE → naming convention for constants
// ============================================================

public class _01_variables {
    public static void main(String[] args) {

        // ── Integer types ─────────────────────────────────────────────
        byte smallNumber = 100;                 // fits in -128..127
        short mediumNumber = 30_000;            // underscores allowed for readability
        int age = 25;                           // most common integer type
        long population = 8_000_000_000L;       // needs L suffix — too big for int

        System.out.println("byte:  " + smallNumber);
        System.out.println("short: " + mediumNumber);
        System.out.println("int:   " + age);
        System.out.println("long:  " + population);

        // ── Floating-point types ──────────────────────────────────────
        float temperature = 98.6f;              // needs f suffix, less precise
        double salary = 75_000.50;              // default for decimals, no suffix needed

        System.out.println("float:  " + temperature);
        System.out.println("double: " + salary);

        // ── char and boolean ──────────────────────────────────────────
        char grade = 'A';                       // SINGLE quotes only — "A" would be a String
        boolean isActive = true;                // only true or false, never 0/1

        System.out.println("char:    " + grade);
        System.out.println("boolean: " + isActive);

        // ── Declaration vs Initialization ─────────────────────────────
        int score;                              // declared but NOT initialized
        score = 95;                             // initialized later — this is fine
        System.out.println("score: " + score);

        // int unset;
        // System.out.println(unset);           // ❌ compile error: variable might not have been initialized

        // ── Default values (instance/class-level fields only) ─────────
        // Local variables have NO default — you must assign before use.
        // But instance fields get these defaults automatically:
        //   int / long / short / byte  → 0
        //   float / double             → 0.0
        //   char                       → '\u0000' (null char)
        //   boolean                    → false
        //   Object / String / array    → null

        // ── final (constants) ─────────────────────────────────────────
        final int MAX_RETRIES = 3;              // UPPER_SNAKE_CASE is the convention
        final double PI = 3.14159;
        final String APP_NAME = "MyApp";        // String can also be final

        System.out.println("MAX_RETRIES: " + MAX_RETRIES);
        System.out.println("PI:          " + PI);
        System.out.println("APP_NAME:    " + APP_NAME);

        // MAX_RETRIES = 5;                     // ❌ compile error: cannot assign a value to final variable

        // ── Naming conventions recap ──────────────────────────────────
        // camelCase   → variables and methods  (myVariable, getUserName)
        // PascalCase  → class names            (MyClass, ArrayList)
        // UPPER_SNAKE → constants              (MAX_SIZE, DEFAULT_TIMEOUT)
    }
}
