package exceptions;

// ============================================================
// CONCEPT: Custom Exceptions
// ============================================================
// Creating your own exception types makes error handling expressive:
//   - Callers can catch your specific exception, not just Exception.
//   - You can attach domain data (errorCode, balance, etc.).
//
// Extend Exception         → checked  (caller MUST handle or re-throw)
// Extend RuntimeException  → unchecked (caller MAY handle, no forced catch)
//
// When to use which:
//   Checked   → recoverable conditions the caller should be aware of
//               (e.g. InsufficientFundsException — the UI can show a message)
//   Unchecked → programming errors, invalid state that shouldn't be caught
//               (e.g. InvalidAccountStateException — a bug in the code) // →
// ============================================================

// ── Checked custom exception ─────────────────────────────────────────────────
// (package-private — no public; only one public class allowed per file)
class InsufficientFundsException extends Exception {

    private final double amount;      // custom field: how much was missing

    // Basic constructor — message only
    InsufficientFundsException(String message) {
        super(message);               // pass to Exception(String message)
        this.amount = 0;
    }

    // Rich constructor — message + shortfall amount
    InsufficientFundsException(String message, double amount) {
        super(message);
        this.amount = amount;
    }

    // Custom getter — callers can read domain-specific data
    double getShortfall() {
        return amount;
    }
}

// ── Unchecked custom exception ────────────────────────────────────────────────
class InvalidAccountException extends RuntimeException {

    private final String accountId;

    InvalidAccountException(String message, String accountId) {
        super(message);
        this.accountId = accountId;
    }

    // Constructor chaining — wraps a lower-level cause
    InvalidAccountException(String message, String accountId, Throwable cause) {
        super(message, cause);        // preserves original stack trace
        this.accountId = accountId;
    }

    String getAccountId() {
        return accountId;
    }
}

// ── BankAccount domain class ──────────────────────────────────────────────────
class BankAccount {

    private final String id;
    private double balance;

    BankAccount(String id, double initialBalance) {
        if (initialBalance < 0) {
            // unchecked — caller passed bad data, this is a programming error
            throw new InvalidAccountException(
                "Initial balance cannot be negative", id
            );
        }
        this.id      = id;
        this.balance = initialBalance;
    }

    // throws declares the checked exception — callers must handle it
    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");  // unchecked
        }
        balance += amount;
        System.out.println("  Deposited $" + amount + " → balance: $" + balance);
    }

    void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive");
        }
        if (amount > balance) {
            double shortfall = amount - balance;
            throw new InsufficientFundsException(
                "Cannot withdraw $" + amount + " — insufficient funds",
                shortfall
            );
        }
        balance -= amount;
        System.out.println("  Withdrew $" + amount + " → balance: $" + balance);
    }

    void transfer(BankAccount target, double amount) throws InsufficientFundsException {
        System.out.println("  Transferring $" + amount
            + " from " + this.id + " to " + target.id);
        this.withdraw(amount);    // may throw InsufficientFundsException — propagate it // →
        target.deposit(amount);
    }

    double getBalance() { return balance; }
    String getId()      { return id; }
}

// ── Entry point ───────────────────────────────────────────────────────────────

public class CustomExceptions {

    public static void main(String[] args) {

        // ── 1. HAPPY PATH ────────────────────────────────────────────────

        System.out.println("=== Happy path ===");
        BankAccount alice = new BankAccount("ACC-001", 500.0);
        BankAccount bob   = new BankAccount("ACC-002", 100.0);

        try {
            alice.deposit(200.0);
            alice.withdraw(150.0);
            alice.transfer(bob, 100.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Transfer failed: " + e.getMessage());
        }
        System.out.println("  Alice: $" + alice.getBalance());
        System.out.println("  Bob:   $" + bob.getBalance());

        // ── 2. CATCHING THE CHECKED EXCEPTION ────────────────────────────

        System.out.println("\n=== Insufficient funds ===");
        try {
            alice.withdraw(10_000.0);   // way more than balance
        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("Shortfall: $" + e.getShortfall());  // domain data // →
        }

        // ── 3. CHECKED EXCEPTION PROPAGATED THROUGH TRANSFER ─────────────

        System.out.println("\n=== Transfer fails due to insufficient funds ===");
        try {
            bob.transfer(alice, 5_000.0);   // Bob can't afford this
        } catch (InsufficientFundsException e) {
            System.out.println("Transfer blocked: " + e.getMessage());
            System.out.println("Bob still has: $" + bob.getBalance());  // unchanged
        }

        // ── 4. UNCHECKED EXCEPTION — no forced catch ──────────────────────

        System.out.println("\n=== Invalid account (unchecked) ===");
        try {
            BankAccount bad = new BankAccount("ACC-999", -50.0);   // ❌ negative balance
        } catch (InvalidAccountException e) {
            // We CAN catch it, but we're not forced to by the compiler
            System.out.println("Caught unchecked: " + e.getMessage());
            System.out.println("BankAccount ID: " + e.getAccountId());
        }

        // ── 5. EXCEPTION WITH CAUSE (wrapping) ────────────────────────────

        System.out.println("\n=== Exception chaining ===");
        try {
            simulateDatabaseLoad("ACC-XYZ");
        } catch (InvalidAccountException e) {
            System.out.println("High-level: " + e.getMessage());
            System.out.println("Root cause: " + e.getCause().getMessage()); // original cause // →
        }

        // ── 6. CHECKED vs UNCHECKED SUMMARY ──────────────────────────────

        //  Scenario                              Use
        //  ─────────────────────────────────     ─────────────────────────────
        //  Caller can reasonably recover     →  Checked (extend Exception)   // →
        //  Programmer / logic error          →  Unchecked (extend RuntimeException) // →
        //  Wrapping third-party exceptions   →  Either, preserve cause with super(msg, cause)
        //  Spring / framework code           →  Unchecked (framework convention)
    }

    // Simulates loading an account from a DB, wrapping a low-level failure
    static void simulateDatabaseLoad(String id) {
        try {
            // pretend a low-level error occurred
            throw new RuntimeException("Connection timeout after 30s");
        } catch (RuntimeException cause) {
            // wrap it in our domain exception, preserving the root cause
            throw new InvalidAccountException(
                "Could not load account: " + id, id, cause
            );
        }
    }
}
