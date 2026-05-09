package foundations;

// ============================================================
// CONCEPT: Operators
// ============================================================
// Operators act on operands to produce a value.
//
//  Arithmetic         → + - * / %
//  Increment/Decrement → ++ --  (prefix vs postfix matters!)
//  Compound assignment → += -= *= /= %=
//  Comparison         → == != > < >= <=  (always returns boolean)
//  Logical            → && || !  (short-circuit: stops early if result known)
//  Ternary            → condition ? valueIfTrue : valueIfFalse
//
//  Integer division   → 7 / 2 = 3  (not 3.5 — decimal is dropped)
//  Modulo             → 7 % 2 = 1  (remainder after division)
//  Prefix  ++i        → increment THEN return value
//  Postfix i++        → return value THEN increment
// ============================================================

public class _03_operators {
    public static void main(String[] args) {

        // ── Arithmetic operators ──────────────────────────────────────
        int a = 10;
        int b = 3;

        System.out.println("10 + 3 = " + (a + b));   // 13
        System.out.println("10 - 3 = " + (a - b));   // 7
        System.out.println("10 * 3 = " + (a * b));   // 30
        System.out.println("10 / 3 = " + (a / b));   // → 3  (integer division — truncates, not rounds)
        System.out.println("10 % 3 = " + (a % b));   // → 1  (remainder: 10 = 3*3 + 1)

        // Integer division gotcha — both operands must be ints for this to occur
        System.out.println("7 / 2   = " + (7 / 2));           // → 3  (not 3.5)
        System.out.println("7.0 / 2 = " + (7.0 / 2));        // → 3.5  (one double → result is double)
        System.out.println("(double)7 / 2 = " + ((double)7 / 2)); // → 3.5  (cast first)

        // Modulo is useful for: even/odd checks, circular wrapping, digit extraction
        System.out.println("10 % 2 = " + (10 % 2));  // → 0  (even)
        System.out.println("11 % 2 = " + (11 % 2));  // → 1  (odd)

        // ── Increment & Decrement ─────────────────────────────────────
        int x = 5;

        // Prefix: increment FIRST, then use the value
        int preResult = ++x;        // x becomes 6, then preResult = 6
        System.out.println("Prefix ++x:  x=" + x + ", result=" + preResult); // x=6, result=6

        x = 5;                      // reset
        // Postfix: use the value FIRST, then increment
        int postResult = x++;       // postResult = 5, then x becomes 6
        System.out.println("Postfix x++: x=" + x + ", result=" + postResult); // x=6, result=5

        // In a standalone statement they behave the same — difference only matters in expressions
        int counter = 0;
        counter++;                  // same as: counter = counter + 1
        System.out.println("After counter++: " + counter); // 1

        // ── Compound assignment ───────────────────────────────────────
        int n = 10;
        n += 5;     // n = n + 5  → 15
        n -= 3;     // n = n - 3  → 12
        n *= 2;     // n = n * 2  → 24
        n /= 4;     // n = n / 4  → 6
        n %= 4;     // n = n % 4  → 2
        System.out.println("After compound assignments: n = " + n); // 2

        // ── Comparison operators (result is always boolean) ───────────
        int p = 10, q = 20;
        System.out.println("10 == 20: " + (p == q));  // false
        System.out.println("10 != 20: " + (p != q));  // true
        System.out.println("10 >  20: " + (p > q));   // false
        System.out.println("10 <  20: " + (p < q));   // true
        System.out.println("10 >= 10: " + (p >= p));  // true
        System.out.println("10 <= 20: " + (p <= q));  // true

        // ── Logical operators ─────────────────────────────────────────
        boolean isAdult = true;
        boolean hasTicket = false;

        // && (AND) — both must be true; stops at first false (short-circuit)
        System.out.println("isAdult && hasTicket: " + (isAdult && hasTicket)); // false

        // || (OR) — at least one must be true; stops at first true (short-circuit)
        System.out.println("isAdult || hasTicket: " + (isAdult || hasTicket)); // true

        // ! (NOT) — inverts the boolean
        System.out.println("!isAdult: " + (!isAdult)); // false

        // Short-circuit evaluation: right side is NOT evaluated if result is already determined
        int[] arr = null;
        // arr.length would throw NullPointerException, but && short-circuits before reaching it
        boolean safeCheck = (arr != null && arr.length > 0); // → false  (safe)
        System.out.println("Safe null check: " + safeCheck);

        // ── Ternary operator ──────────────────────────────────────────
        // condition ? valueIfTrue : valueIfFalse
        // Compact alternative to a simple if/else that returns a value
        int score = 75;
        String result = score >= 60 ? "Pass" : "Fail";
        System.out.println("Score " + score + ": " + result); // Pass

        int larger = (p > q) ? p : q;
        System.out.println("Larger of " + p + " and " + q + ": " + larger); // 20

        // Ternary can be nested — but avoid deep nesting, it hurts readability
        int temp = 22;
        String weather = temp > 30 ? "Hot" : temp > 20 ? "Warm" : "Cool";
        System.out.println("Weather at " + temp + "°C: " + weather); // Warm

        // ── String concatenation with + ───────────────────────────────
        String name = "Alice";
        int age = 30;

        System.out.println("Name: " + name);                        // "Name: Alice"
        System.out.println("Age: " + age);                          // "Age: 30"
        System.out.println("Name: " + name + ", Age: " + age);      // "Name: Alice, Age: 30"

        // Watch the evaluation order — + is left-to-right
        System.out.println("Sum: " + 1 + 2);       // → "Sum: 12"  (string concat, not addition!)
        System.out.println("Sum: " + (1 + 2));     // → "Sum: 3"   (parentheses force addition first)
        System.out.println(1 + 2 + " is three");   // → "3 is three" (addition first, then concat)
    }
}
