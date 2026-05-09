package controlflow;

// ============================================================
// CONCEPT: Conditionals — if / else / switch / ternary
// ============================================================
// Java conditionals control which block of code runs based
// on a boolean expression. Unlike JavaScript, Java has NO
// truthy/falsy values — the condition MUST evaluate to a
// boolean (true or false). Integers, strings, and objects
// cannot be used directly as conditions.
//
//  if           → run block when condition is true
//  else if      → additional condition checked in order
//  else         → fallback when all conditions are false
//  switch       → multi-branch on a single value
//  ? :          → ternary — compact inline if/else
//  break        → exit a switch case (prevents fall-through)
// ============================================================

public class IfElse {
    public static void main(String[] args) {

        // ── 1. Basic if / else if / else ─────────────────────────────
        int score = 74;

        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }
        // → prints "Grade: C"

        // ── 2. No truthy/falsy — condition must be boolean ────────────
        int x = 5;
        // if (x) { }          // ❌ compile error — x is an int, not boolean
        // if (x = 0) { }      // ❌ assignment, not comparison; also not boolean
        if (x != 0) {          // ✅ explicit comparison produces a boolean
            System.out.println("x is non-zero");
        }

        // ── 3. Null check pattern ─────────────────────────────────────
        String name = null;

        if (name != null) {
            System.out.println("Hello, " + name);
        } else {
            System.out.println("Name is null — skipping greeting");
        }
        // → always check for null before calling methods on an object
        //   to avoid NullPointerException

        // ── 4. Ternary operator: condition ? valueIfTrue : valueIfFalse
        int age = 20;
        String status = (age >= 18) ? "adult" : "minor";
        System.out.println("Status: " + status);   // → "adult"

        // Ternary works inline — useful for short assignments
        int a = 10, b = 3;
        int max = (a > b) ? a : b;
        System.out.println("Max: " + max);         // → 10

        // ── 5. Traditional switch with break ──────────────────────────
        // switch works on: int, char, String (Java 7+), and enums
        String day = "TUESDAY";

        switch (day) {
            case "MONDAY":
                System.out.println("Start of the work week");
                break;                  // → break prevents fall-through to next case
            case "TUESDAY":
            case "WEDNESDAY":
            case "THURSDAY":
                System.out.println("Midweek day");
                break;
            case "FRIDAY":
                System.out.println("End of the work week");
                break;
            default:
                System.out.println("Weekend");
                break;
        }
        // → "Midweek day"

        // ── 6. Fall-through behavior (missing break) ──────────────────
        int level = 1;

        switch (level) {
            case 1:
                System.out.println("Level 1 code runs");
                // → no break here — execution continues into case 2
            case 2:
                System.out.println("Level 2 code ALSO runs (fall-through)");
                break;
            case 3:
                System.out.println("Level 3 code runs");
                break;
        }
        // → both "Level 1 code runs" and "Level 2 code ALSO runs" print
        // → fall-through is occasionally intentional but often a bug — use carefully

        // ── 7. Switch expression (Java 14+) — arrow syntax ────────────
        // Arrow cases do NOT fall through. No break needed.
        String dayType = switch (day) {
            case "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY" -> "Weekday";
            case "SATURDAY", "SUNDAY" -> "Weekend";
            default -> "Unknown";
        };
        System.out.println(day + " is a: " + dayType);  // → "Weekday"

        // Switch expression can also yield a value across multiple lines
        int month = 4;
        int daysInMonth = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11            -> 30;
            case 2                      -> 28;   // simplified — ignoring leap year
            default -> throw new IllegalArgumentException("Invalid month: " + month);
        };
        System.out.println("Days in month " + month + ": " + daysInMonth);  // → 30

        // ── 8. Switch with String (Java 7+) ───────────────────────────
        String color = "green";

        switch (color) {
            case "red":
                System.out.println("Stop");
                break;
            case "yellow":
                System.out.println("Caution");
                break;
            case "green":
                System.out.println("Go");
                break;
            default:
                System.out.println("Unknown signal");
        }
        // → "Go"
        // → switch on String uses .equals() internally — case-sensitive
    }
}
