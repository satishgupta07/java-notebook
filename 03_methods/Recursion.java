package methods;

// ============================================================
// CONCEPT: Recursion
// ============================================================
// A method is recursive when it calls itself. Every recursive
// solution needs two things:
//   1. Base case  — the condition where the method STOPS
//   2. Recursive case — the method calls itself with a simpler input
//
// Each call pushes a new frame onto the call stack. When the
// base case is reached, the stack unwinds and results combine.
//
//  base case       → stops recursion (usually the smallest input)
//  recursive case  → breaks the problem down and calls itself
//  stack frame     → memory for each active call (local vars + return address)
//  StackOverflow   → too many frames — missing base case or input too large
//  tail recursion  → recursive call is the very last operation
// ============================================================

public class Recursion {

    // ── 1. Factorial ──────────────────────────────────────────────────
    // factorial(n) = n * (n-1) * (n-2) * ... * 1
    // factorial(0) = 1  ← base case
    //
    // Call trace for factorial(4):
    //   factorial(4) → 4 * factorial(3)
    //     factorial(3) → 3 * factorial(2)
    //       factorial(2) → 2 * factorial(1)
    //         factorial(1) → 1 * factorial(0)
    //           factorial(0) → 1              ← base case reached
    //         returns 1 * 1 = 1
    //       returns 2 * 1 = 2
    //     returns 3 * 2 = 6
    //   returns 4 * 6 = 24
    static long factorial(int n) {
        if (n == 0) {           // base case
            return 1;
        }
        return n * factorial(n - 1);   // recursive case
    }

    // ── 2. Fibonacci ──────────────────────────────────────────────────
    // fib(0) = 0, fib(1) = 1  ← base cases
    // fib(n) = fib(n-1) + fib(n-2)
    //
    // → this naive version is O(2^n) — it recomputes the same sub-problems
    // → for large n, use dynamic programming or an iterative approach instead
    static int fibonacci(int n) {
        if (n <= 0) return 0;   // base case
        if (n == 1) return 1;   // base case
        return fibonacci(n - 1) + fibonacci(n - 2);   // recursive case
    }

    // ── 3. Infinite recursion — no base case → StackOverflowError ─────
    // DO NOT call this method — it will crash the JVM thread
    static void noBaseCase(int n) {
        System.out.println(n);
        noBaseCase(n + 1);   // → never stops — StackOverflowError after ~10,000 calls
    }
    // → always make sure your base case is reachable for every valid input

    // ── 4. Sum of array — recursion vs iteration ──────────────────────
    // Recursive version: sum the first element + sum of the rest
    static int sumArray(int[] arr, int index) {
        if (index == arr.length) {   // base case: past the end
            return 0;
        }
        return arr[index] + sumArray(arr, index + 1);
    }

    // Iterative version — simpler and more efficient for flat data
    static int sumArrayIterative(int[] arr) {
        int total = 0;
        for (int val : arr) total += val;
        return total;
    }
    // → for linear data (arrays, lists), iteration is usually preferred
    // → recursion shines for hierarchical data (trees, graphs, file systems)
    //   where the "depth" maps naturally to the call stack

    // ── 5. Power function — divide and conquer ────────────────────────
    // Demonstrates recursion reducing work: O(log n) instead of O(n)
    static long power(long base, int exp) {
        if (exp == 0) return 1;             // base case: anything^0 = 1
        if (exp % 2 == 0) {
            long half = power(base, exp / 2);
            return half * half;             // → square the result, don't recompute
        }
        return base * power(base, exp - 1);
    }

    // ── Main ──────────────────────────────────────────────────────────
    public static void main(String[] args) {

        // 1. Factorial
        System.out.println("--- factorial ---");
        System.out.println("factorial(0) = " + factorial(0));   // → 1
        System.out.println("factorial(5) = " + factorial(5));   // → 120
        System.out.println("factorial(10) = " + factorial(10)); // → 3628800

        // 2. Fibonacci sequence
        System.out.println("--- fibonacci ---");
        System.out.print("fib(0..9): ");
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
        // → 0 1 1 2 3 5 8 13 21 34

        // → avoid fibonacci(40+) with this naive version — it gets very slow
        //   because it recalculates fib(2) millions of times

        // 3. Stack overflow demo — commented out to keep the program runnable
        // noBaseCase(0);   // ❌ StackOverflowError — do not uncomment

        // 4. Sum of array — recursive vs iterative
        System.out.println("--- sumArray ---");
        int[] nums = {1, 2, 3, 4, 5};
        System.out.println("recursive sum: " + sumArray(nums, 0));      // → 15
        System.out.println("iterative sum: " + sumArrayIterative(nums)); // → 15

        // 5. Power — divide and conquer
        System.out.println("--- power ---");
        System.out.println("2^10 = " + power(2, 10));   // → 1024
        System.out.println("3^5  = " + power(3, 5));    // → 243

        // ── Tail recursion note ───────────────────────────────────────
        // → tail recursion = the recursive call is the LAST thing the method does
        //   (no pending multiplication or addition after it returns)
        // → some languages (Scheme, Kotlin with tailrec) optimize tail calls
        //   into a loop, eliminating stack growth
        // → Java does NOT optimize tail recursion — each call still gets a frame
        // → for large inputs in Java, convert tail-recursive solutions to loops
        //   manually to avoid StackOverflowError

        // ── When to use recursion ─────────────────────────────────────
        // → good fit: trees (binary tree traversal, XML/JSON parsing),
        //             divide-and-conquer (merge sort, quick sort),
        //             backtracking (mazes, sudoku, permutations)
        // → poor fit: simple linear loops — iteration is faster and safer
        // → rule of thumb: if the problem is naturally self-similar, use recursion;
        //   otherwise, iterate
    }
}
