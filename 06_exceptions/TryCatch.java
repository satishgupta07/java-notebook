package exceptions;

// ============================================================
// CONCEPT: try / catch / finally / throws / throw
// ============================================================
// Exceptions are events that disrupt normal program flow.
//
// Checked exceptions   — must be declared (throws) or caught at compile time.
//                        e.g. IOException, SQLException
// Unchecked exceptions — subclass of RuntimeException, no forced handling.
//                        e.g. NullPointerException, ArrayIndexOutOfBoundsException
//
// throw   — manually raise an exception inside a method.
// throws  — declare that a method may propagate a checked exception.
// finally — block that ALWAYS runs, even if an exception is thrown or
//           a return statement is hit. Use for cleanup. // →
// ============================================================

import java.io.*;

public class TryCatch {

    public static void main(String[] args) {

        // ── 1. BASIC TRY-CATCH ────────────────────────────────────────────

        try {
            int result = 10 / 0;                  // ArithmeticException
            System.out.println(result);            // never reached
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());   // → / by zero
        }

        // ── 2. MULTIPLE CATCH BLOCKS ──────────────────────────────────────
        // More specific exceptions must come BEFORE more general ones // →

        String[] arr = {"42", null, "hello"};

        for (String s : arr) {
            try {
                int val = Integer.parseInt(s);     // NumberFormatException if invalid
                System.out.println("Parsed: " + val);
            } catch (NumberFormatException e) {
                System.out.println("Not a number: \"" + s + "\"");   // → "hello"
            } catch (NullPointerException e) {
                System.out.println("Null value encountered");         // → null entry
            } catch (Exception e) {
                // ❌ placing this BEFORE specific catches would swallow them
                System.out.println("Generic catch: " + e.getMessage());
            }
        }

        // ── 3. MULTI-CATCH (Java 7+) — one block for multiple types ──────

        Object obj = null;
        try {
            String text = (String) obj;            // would be fine (null cast is ok)
            text.length();                         // NullPointerException — obj is null
        } catch (NullPointerException | ClassCastException e) {
            System.out.println("Multi-catch: " + e.getClass().getSimpleName());
        }

        // ── 4. FINALLY — always executes ─────────────────────────────────

        System.out.println("\n-- finally demo --");
        try {
            System.out.println("try block");
            if (true) throw new RuntimeException("forced");
        } catch (RuntimeException e) {
            System.out.println("catch: " + e.getMessage());
        } finally {
            System.out.println("finally: always runs");   // runs even after return // →
        }

        // finally runs even when we return early
        System.out.println("returnDemo result: " + returnDemo());
        // finally runs BEFORE the return value is handed back   // →

        // ── 5. TRY-WITH-RESOURCES (Java 7+) ──────────────────────────────
        // AutoCloseable resources are closed automatically at end of try block.
        // No need for a finally block just to call .close(). // →

        System.out.println("\n-- try-with-resources --");
        // StringReader implements Closeable — a real, compiler-checked example
        try (StringReader reader = new StringReader("Hello, Java!")) {
            int ch;
            StringBuilder sb = new StringBuilder();
            while ((ch = reader.read()) != -1) {
                sb.append((char) ch);
            }
            System.out.println("Read: " + sb);
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }
        // reader.close() was called automatically — no finally needed // →

        // ── 6. THROW — explicitly raising an exception ────────────────────

        System.out.println("\n-- throw demo --");
        try {
            validateAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught thrown exception: " + e.getMessage());
        }

        // ── 7. THROWS — calling a method that declares checked exception ──

        System.out.println("\n-- throws (checked) demo --");
        try {
            String content = readFile("nonexistent.txt");   // may throw IOException
            System.out.println(content);
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        // ── 8. COMMON EXCEPTIONS QUICK DEMO ─────────────────────────────

        System.out.println("\n-- common exceptions --");

        // NullPointerException
        try {
            String s = null;
            s.length();                            // ❌ NPE
        } catch (NullPointerException e) {
            System.out.println("NPE caught");
        }

        // ArrayIndexOutOfBoundsException
        try {
            int[] a = {1, 2, 3};
            System.out.println(a[5]);              // ❌ index 5 doesn't exist
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array OOB: " + e.getMessage());
        }

        // NumberFormatException
        try {
            int n = Integer.parseInt("abc");       // ❌ not a valid integer
        } catch (NumberFormatException e) {
            System.out.println("NFE: " + e.getMessage());
        }

        // ClassCastException
        try {
            Object o = "I am a String";
            Integer i = (Integer) o;               // ❌ cannot cast String → Integer
        } catch (ClassCastException e) {
            System.out.println("ClassCast caught");
        }

        // StackOverflowError (Error, not Exception — don't normally catch)
        // infiniteRecursion(); // ❌ would throw StackOverflowError
    }

    // ── HELPER METHODS ────────────────────────────────────────────────────────

    // throw: validates input, raises unchecked exception if invalid
    static void validateAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative: " + age);
        }
        System.out.println("Valid age: " + age);
    }

    // throws: declares that this method may propagate a checked IOException
    static String readFile(String path) throws IOException {
        // In real code: new BufferedReader(new FileReader(path))
        throw new IOException("File not found: " + path);   // simulating the error
    }

    // Demonstrates that finally runs even before a return statement // →
    static String returnDemo() {
        try {
            return "from try";
        } finally {
            System.out.println("  finally in returnDemo ran!");
            // returning here would override "from try" — avoid that // →
        }
    }
}
