package oop;

// ============================================================
// CONCEPT: Encapsulation
// ============================================================
// Encapsulation = bundling data (fields) + behaviour (methods)
// inside a class, and HIDING the data from the outside world.
//
// Why it matters:
//   • Prevents invalid state (validation lives in one place)
//   • Internal representation can change without breaking callers
//   • Clear API surface — only getters/setters are exposed
//
// Access modifiers (narrowest → broadest):
// ┌───────────────┬────────┬─────────┬───────────┬─────────────┐
// │   Modifier    │  Same  │  Same   │ Subclass  │  Anywhere   │
// │               │ class  │ package │ (extends) │  (world)    │
// ├───────────────┼────────┼─────────┼───────────┼─────────────┤
// │ private       │   ✔    │   ✘     │    ✘      │     ✘       │
// │ (default)     │   ✔    │   ✔     │    ✘      │     ✘       │
// │ protected     │   ✔    │   ✔     │    ✔      │     ✘       │
// │ public        │   ✔    │   ✔     │    ✔      │     ✔       │
// └───────────────┴────────┴─────────┴───────────┴─────────────┘
// ============================================================

class Encapsulation {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Alice", 500.00);
        account.printStatement();          // → Alice | Balance: $500.00

        // ----------------------------------------------------------
        // Reading data through getters
        // ----------------------------------------------------------
        System.out.println(account.getOwner());   // → Alice
        System.out.println(account.getBalance()); // → 500.0

        // account.balance = 1_000_000; // ❌ compile error — field is private

        // ----------------------------------------------------------
        // Writing data through setters — validation happens inside
        // ----------------------------------------------------------
        account.deposit(200.00);
        account.printStatement();  // → Alice | Balance: $700.00

        account.deposit(-50.00);   // → Invalid deposit amount  (negative blocked)

        account.withdraw(100.00);
        account.printStatement();  // → Alice | Balance: $600.00

        account.withdraw(9999.00); // → Insufficient funds  (overdraft blocked)
        account.printStatement();  // → Alice | Balance: $600.00  (unchanged)

        // ----------------------------------------------------------
        // Owner name cannot be changed after construction (no setter)
        // ----------------------------------------------------------
        // account.setOwner("Eve"); // ❌ no such method — read-only field by design
    }
}

// ----------------------------------------------------------
// BankAccount — private fields, public getters/setters with validation
// ----------------------------------------------------------
class BankAccount {

    // private — only accessible inside this class
    private String owner;
    private double balance;

    // Constructor sets initial state
    BankAccount(String owner, double initialBalance) {
        this.owner   = owner;
        // Reuse validation: route through deposit() rather than set directly
        this.balance = 0;
        deposit(initialBalance);
    }

    // ----------------------------------------------------------
    // Getters — controlled READ access
    // ----------------------------------------------------------
    public String getOwner() {
        return owner; // read-only: no setOwner() is provided
    }

    public double getBalance() {
        return balance;
    }

    // ----------------------------------------------------------
    // Business methods — encapsulate rules alongside the data
    // ----------------------------------------------------------
    public void deposit(double amount) {
        if (amount <= 0) {                                  // validation
            System.out.println("Invalid deposit amount");
            return;
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
            return;
        }
        if (amount > balance) {                             // validation
            System.out.println("Insufficient funds");
            return;
        }
        balance -= amount;
    }

    public void printStatement() {
        System.out.printf("%s | Balance: $%.2f%n", owner, balance);
    }
}
