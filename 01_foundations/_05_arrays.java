package foundations;

// ============================================================
// CONCEPT: Arrays
// ============================================================
// An array is a fixed-size, ordered container of elements of
// the SAME type. Size is set at creation and cannot change.
//
//  Declaration    → int[] arr;         (no memory allocated yet)
//  Creation       → arr = new int[5];  (allocates 5 int slots, all = 0)
//  Shorthand      → int[] arr = {1, 2, 3};  (declare + create + fill)
//
//  Default values (filled automatically on creation):
//  int / long / short / byte  → 0
//  float / double             → 0.0
//  boolean                    → false
//  char                       → '\u0000'
//  Object / String            → null
//
//  .length   → number of elements (property, NOT a method — no parentheses)
//  index     → 0-based. First element is [0], last is [length - 1]
//
//  ArrayIndexOutOfBoundsException → accessing index < 0 or >= length
//
//  Arrays utility class (java.util.Arrays) — import required:
//  Arrays.sort(arr)           → sorts in ascending order (in-place)
//  Arrays.fill(arr, val)      → fills entire array with val
//  Arrays.toString(arr)       → "[1, 2, 3]" — useful for printing
//  Arrays.copyOf(arr, newLen) → copy with new length (truncate or pad)
// ============================================================

import java.util.Arrays;

public class _05_arrays {
    public static void main(String[] args) {

        // ── Declaration and creation ──────────────────────────────────
        int[] scores = new int[5];          // creates array of 5 ints, all default to 0
        System.out.println("Default values: " + Arrays.toString(scores)); // [0, 0, 0, 0, 0]

        boolean[] flags = new boolean[3];   // all default to false
        System.out.println("Boolean defaults: " + Arrays.toString(flags)); // [false, false, false]

        String[] words = new String[3];     // all default to null
        System.out.println("String defaults: " + Arrays.toString(words));  // [null, null, null]

        // ── Array literal (declare + init in one line) ────────────────
        int[] primes = {2, 3, 5, 7, 11};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri"};
        System.out.println("Primes: " + Arrays.toString(primes));
        System.out.println("Days:   " + Arrays.toString(days));

        // ── Accessing and modifying elements ──────────────────────────
        scores[0] = 88;
        scores[1] = 92;
        scores[2] = 76;
        scores[3] = 95;
        scores[4] = 83;

        System.out.println("First element:  scores[0] = " + scores[0]); // 88
        System.out.println("Last element:   scores[4] = " + scores[4]); // 83

        // .length is a PROPERTY (no parentheses) — unlike String's .length()
        System.out.println("Array length: " + scores.length);  // 5

        // ── ArrayIndexOutOfBoundsException ────────────────────────────
        // scores[5] = 100;     // ❌ runtime error: index 5 is out of bounds for length 5
        // scores[-1] = 100;    // ❌ runtime error: negative index not allowed
        // Valid indices are always 0 to (length - 1)

        // ── Iterating with a classic for loop ─────────────────────────
        System.out.print("All scores: ");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i] + " ");
        }
        System.out.println();

        // Use the classic for loop when you need the index (e.g., to modify elements)
        for (int i = 0; i < scores.length; i++) {
            scores[i] += 2;         // add 2 bonus points to each score
        }
        System.out.println("After +2 bonus: " + Arrays.toString(scores));

        // ── Enhanced for-each loop ────────────────────────────────────
        // Cleaner syntax when you only need to read each element (no index needed)
        int total = 0;
        for (int score : scores) {
            total += score;
        }
        double average = (double) total / scores.length;
        System.out.printf("Average score: %.1f%n", average);

        // ── Arrays utility class ──────────────────────────────────────

        int[] numbers = {5, 2, 8, 1, 9, 3};
        System.out.println("Before sort: " + Arrays.toString(numbers));

        Arrays.sort(numbers);       // sorts in place — modifies the original array
        System.out.println("After sort:  " + Arrays.toString(numbers)); // [1, 2, 3, 5, 8, 9]

        // Arrays.fill — set every element to the same value
        int[] zeros = new int[5];
        Arrays.fill(zeros, 7);
        System.out.println("After fill:  " + Arrays.toString(zeros));  // [7, 7, 7, 7, 7]

        // Arrays.copyOf — create a copy (does NOT modify original)
        int[] original = {10, 20, 30, 40, 50};
        int[] shorter = Arrays.copyOf(original, 3);    // copy first 3 elements
        int[] longer  = Arrays.copyOf(original, 7);    // copy all 5, pad remaining 2 with 0
        System.out.println("Original: " + Arrays.toString(original)); // unchanged
        System.out.println("Shorter:  " + Arrays.toString(shorter));  // [10, 20, 30]
        System.out.println("Longer:   " + Arrays.toString(longer));   // [10, 20, 30, 40, 50, 0, 0]

        // ── 2D arrays ─────────────────────────────────────────────────
        // Think of it as rows and columns: matrix[row][col]
        int[][] matrix = new int[3][4];     // 3 rows, 4 columns, all 0

        // Assign values using [row][col]
        matrix[0][0] = 1;
        matrix[1][2] = 9;
        matrix[2][3] = 7;

        // 2D array literal
        int[][] grid = {
            {1, 2, 3},      // row 0
            {4, 5, 6},      // row 1
            {7, 8, 9}       // row 2
        };

        System.out.println("grid[0][0] = " + grid[0][0]);  // 1  (top-left)
        System.out.println("grid[1][1] = " + grid[1][1]);  // 5  (center)
        System.out.println("grid[2][2] = " + grid[2][2]);  // 9  (bottom-right)

        // rows:    grid.length        → 3
        // columns: grid[0].length     → 3  (length of the first row)
        System.out.println("Rows: " + grid.length + ", Cols: " + grid[0].length);

        // Iterating a 2D array with nested loops
        System.out.println("Full grid:");
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                System.out.printf("%3d", grid[row][col]);   // right-align in 3 chars
            }
            System.out.println();                           // new line after each row
        }

        // Or with enhanced for-each on 2D arrays
        System.out.println("Grid with for-each:");
        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
    }
}
