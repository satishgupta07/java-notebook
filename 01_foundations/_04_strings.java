package foundations;

// ============================================================
// CONCEPT: Strings & StringBuilder
// ============================================================
// String is a class in Java (not a primitive), but it gets
// special treatment — string literals use double quotes "".
//
// Key property: Strings are IMMUTABLE.
// Every method that "modifies" a string actually returns a new
// String object. The original is never changed.
//
//  String pool    → JVM caches string literals; "hello" == "hello" may be true
//                   but new String("hello") always creates a new heap object
//  equals()       → compares content  ✓ use this
//  ==             → compares reference (memory address) ✗ avoid for strings
//
//  StringBuilder  → mutable string buffer, efficient for repeated concatenation
//                   (using + in a loop creates many throwaway String objects)
//
//  Common String methods:
//  length()             → number of characters
//  charAt(i)            → character at index i
//  substring(i, j)      → characters from index i up to (not including) j
//  indexOf(str)         → first position of str, or -1 if not found
//  toUpperCase()        → new uppercase String
//  toLowerCase()        → new lowercase String
//  trim()               → removes leading and trailing whitespace
//  replace(old, new)    → replaces all occurrences
//  contains(str)        → true if str exists anywhere in the string
//  startsWith(str)      → true if string begins with str
//  endsWith(str)        → true if string ends with str
//  split(regex)         → returns String[] split by delimiter
// ============================================================

import java.util.Arrays;

public class _04_strings {
    public static void main(String[] args) {

        // ── String creation ───────────────────────────────────────────
        String literal = "Hello, World!";         // goes into the string pool
        String alsoLiteral = "Hello, World!";     // reuses same pool object
        String newString = new String("Hello, World!"); // always a new heap object

        // ── == vs equals() ────────────────────────────────────────────
        System.out.println(literal == alsoLiteral);          // true  (same pool object)
        System.out.println(literal == newString);            // false (different heap object)
        System.out.println(literal.equals(newString));       // true  (same content)

        // This is the most common String mistake in Java:
        String input = new String("yes");
        if (input == "yes") {                               // ❌ compares references, not content
            System.out.println("This may never print!");
        }
        if (input.equals("yes")) {                          // ✓ always compare content with equals()
            System.out.println("Correct comparison with equals()");
        }

        // When comparing to a known literal, put the literal first to avoid NullPointerException
        // "yes".equals(input) is safer than input.equals("yes") if input could be null

        // ── Immutability ──────────────────────────────────────────────
        String original = "hello";
        String upper = original.toUpperCase(); // returns a NEW string, original unchanged
        System.out.println("original: " + original); // still "hello"
        System.out.println("upper:    " + upper);    // "HELLO"

        // ── Common String methods ─────────────────────────────────────
        String s = "  Java Programming  ";

        System.out.println("length():           " + s.length());          // 20 (includes spaces)
        System.out.println("trim():             '" + s.trim() + "'");     // removes leading/trailing spaces
        System.out.println("toUpperCase():      " + s.trim().toUpperCase());
        System.out.println("toLowerCase():      " + s.trim().toLowerCase());

        String word = "Hello, Java!";
        System.out.println("charAt(7):          " + word.charAt(7));      // 'J'
        System.out.println("indexOf('Java'):    " + word.indexOf("Java")); // 7
        System.out.println("indexOf('Python'):  " + word.indexOf("Python")); // -1 (not found)
        System.out.println("contains('Java'):   " + word.contains("Java")); // true
        System.out.println("startsWith('Hello'):" + word.startsWith("Hello")); // true
        System.out.println("endsWith('Java!'):  " + word.endsWith("Java!")); // true

        // substring(startIndex, endIndex) — endIndex is EXCLUSIVE
        System.out.println("substring(7, 11):   " + word.substring(7, 11)); // "Java"
        System.out.println("substring(7):       " + word.substring(7));     // "Java!" (to end)

        // replace — replaces ALL occurrences
        String sentence = "the cat sat on the mat";
        System.out.println("replace:            " + sentence.replace("at", "ot")); // "the cot sot on the mot"

        // split — splits by delimiter, returns String array
        String csv = "Alice,Bob,Charlie,Diana";
        String[] names = csv.split(",");
        System.out.println("split result:       " + Arrays.toString(names)); // [Alice, Bob, Charlie, Diana]
        System.out.println("names[0]:           " + names[0]);               // Alice

        // Case-insensitive comparison
        System.out.println("equalsIgnoreCase:   " + "Java".equalsIgnoreCase("java")); // true

        // isEmpty vs isBlank (isBlank checks whitespace-only too — Java 11+)
        System.out.println("''.isEmpty():       " + "".isEmpty());           // true
        System.out.println("'  '.isEmpty():     " + "  ".isEmpty());         // false
        System.out.println("'  '.isBlank():     " + "  ".isBlank());         // true (Java 11+)

        // ── String.format() ───────────────────────────────────────────
        // Similar to printf-style formatting — does NOT print, returns a String
        String name = "Alice";
        int age = 30;
        double gpa = 3.875;

        String formatted = String.format("Name: %-10s | Age: %3d | GPA: %.2f", name, age, gpa);
        System.out.println(formatted);
        // → "Name: Alice      | Age:  30 | GPA: 3.88"

        // Format specifiers:
        // %s  → String       %d → integer      %f → floating-point
        // %n  → newline      %.2f → 2 decimal places
        // %-10s → left-align in field of 10    %05d → zero-pad to 5 digits

        // .formatted() is an instance method alternative (Java 15+)
        String msg = "Hello, %s! You are %d years old.".formatted(name, age);
        System.out.println(msg);

        // ── StringBuilder — mutable string building ───────────────────
        // String concatenation in a loop is inefficient — each + creates a new object.
        // Use StringBuilder when building strings dynamically.

        // Bad practice (avoid in loops):
        // String result = "";
        // for (int i = 0; i < 1000; i++) result += i;  // creates 1000 throwaway Strings

        // Good practice:
        StringBuilder sb = new StringBuilder();

        sb.append("Hello");            // adds to the end
        sb.append(", ");
        sb.append("World");
        sb.append("!");
        System.out.println("append:   " + sb.toString());  // "Hello, World!"

        sb.insert(5, " Beautiful");    // insert at index 5
        System.out.println("insert:   " + sb.toString());  // "Hello Beautiful, World!"

        sb.delete(5, 15);              // delete from index 5 up to (not including) 15
        System.out.println("delete:   " + sb.toString());  // "Hello, World!"

        sb.reverse();                  // reverses the entire contents
        System.out.println("reverse:  " + sb.toString());  // "!dlroW ,olleH"

        sb.reverse();                  // reverse back
        System.out.println("length(): " + sb.length());    // character count

        // StringBuilder in a loop — efficient pattern
        StringBuilder csv2 = new StringBuilder();
        String[] fruits = {"apple", "banana", "cherry"};
        for (int i = 0; i < fruits.length; i++) {
            csv2.append(fruits[i]);
            if (i < fruits.length - 1) csv2.append(", ");
        }
        System.out.println("Built CSV: " + csv2.toString()); // "apple, banana, cherry"
    }
}
