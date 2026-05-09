package controlflow;

// ============================================================
// CONCEPT: Loops — for / while / do-while / enhanced for
// ============================================================
// Loops repeat a block of code. Java has four kinds:
//   - classic for      → known number of iterations
//   - while            → repeat while condition is true
//   - do-while         → like while, but always runs at least once
//   - enhanced for     → iterate over arrays or collections cleanly
//
//  break              → exit the loop immediately
//  continue           → skip the rest of this iteration, go to next
//  label:             → name a loop so break/continue can target it
// ============================================================

import java.util.List;

public class Loops {
    public static void main(String[] args) {

        // ── 1. Classic for loop ───────────────────────────────────────
        // Structure: for (init; condition; update)
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");   // → 0 1 2 3 4
        }
        System.out.println();

        // Counting down
        for (int i = 5; i > 0; i--) {
            System.out.print(i + " ");   // → 5 4 3 2 1
        }
        System.out.println();

        // ── 2. while loop ─────────────────────────────────────────────
        // Condition is checked BEFORE each iteration
        int count = 0;
        while (count < 3) {
            System.out.println("while count: " + count);
            count++;
        }
        // → 0, 1, 2
        // → if count started at 10, the body would never run

        // ── 3. do-while loop ──────────────────────────────────────────
        // Condition is checked AFTER each iteration — body runs at least once
        int n = 10;
        do {
            System.out.println("do-while ran with n = " + n);
            n++;
        } while (n < 5);
        // → prints once even though 10 < 5 is already false
        // → useful for: prompting user input until valid (run once, then check)

        // ── 4. Enhanced for-each — arrays ─────────────────────────────
        int[] numbers = {10, 20, 30, 40, 50};

        for (int num : numbers) {
            System.out.print(num + " ");  // → 10 20 30 40 50
        }
        System.out.println();
        // → no index available; use classic for if you need i
        // → cannot modify the original array element via num (it's a copy)

        // ── 5. Enhanced for-each — collections ────────────────────────
        List<String> fruits = List.of("apple", "banana", "cherry");

        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }
        // → apple, banana, cherry

        // ── 6. break — exit the loop early ───────────────────────────
        for (int i = 0; i < 10; i++) {
            if (i == 4) {
                break;              // → stop looping entirely when i reaches 4
            }
            System.out.print(i + " ");
        }
        System.out.println();       // → 0 1 2 3

        // ── 7. continue — skip the rest of this iteration ────────────
        for (int i = 0; i < 6; i++) {
            if (i % 2 == 0) {
                continue;           // → skip even numbers, go to next i
            }
            System.out.print(i + " ");
        }
        System.out.println();       // → 1 3 5

        // ── 8. Nested loops — multiplication table ────────────────────
        System.out.println("3x3 multiplication table:");
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                System.out.printf("%4d", row * col);   // aligned columns
            }
            System.out.println();
        }
        // →    1   2   3
        // →    2   4   6
        // →    3   6   9

        // ── 9. Labeled break — exit outer loop from inner loop ────────
        // Without a label, break only exits the innermost loop.
        // A label lets you break out of a specific outer loop.

        outer:                              // → label must be directly before the loop
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (row == 2 && col == 1) {
                    System.out.println("Breaking outer at row=" + row + ", col=" + col);
                    break outer;            // → exits the 'outer' for loop entirely
                }
                System.out.print("[" + row + "," + col + "] ");
            }
        }
        System.out.println();
        // → prints grid entries until row=2,col=1, then stops both loops

        // Labeled continue works the same way — skips to the next iteration
        // of the labeled (outer) loop instead of the inner one.
        search:
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (j == 1) {
                    continue search;    // → skip to next i when j hits 1
                }
                System.out.print("[" + i + "," + j + "] ");
            }
        }
        System.out.println();
        // → [0,0] [1,0] [2,0]  — only j=0 is ever printed per row
    }
}
