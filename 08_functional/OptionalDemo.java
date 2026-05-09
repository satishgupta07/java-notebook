package functional;

// ============================================================
// CONCEPT: Optional<T>
// ============================================================
// Optional is a container that may or may not hold a non-null
// value. It forces callers to handle the "value absent" case
// explicitly, avoiding silent NullPointerExceptions.
// → Do NOT use Optional as fields or method parameters —
//   it is designed for return types only.
// ============================================================

import java.util.List;
import java.util.Optional;

// Simple data class for examples
class User {
    private final String name;
    private final String email; // might be null

    User(String name, String email) {
        this.name  = name;
        this.email = email;
    }

    public String getName()  { return name; }
    public String getEmail() { return email; }

    // Good use of Optional — return type signals "might be absent"
    public Optional<String> findEmail() {
        return Optional.ofNullable(email);
    }
}

public class OptionalDemo {

    // Simulates a database lookup that might find nothing
    static Optional<User> findUserById(int id) {
        if (id == 1) return Optional.of(new User("Alice", "alice@example.com"));
        if (id == 2) return Optional.of(new User("Bob", null)); // no email
        return Optional.empty();                // id not found
    }

    public static void main(String[] args) {

        // ── Creating Optionals ────────────────────────────────
        Optional<String> present = Optional.of("hello");
        // Optional.of(null);                   // ❌ throws NullPointerException immediately

        Optional<String> maybeNull = Optional.ofNullable(null);   // → empty
        Optional<String> alsoNull  = Optional.ofNullable("world");// → Optional[world]
        Optional<String> empty     = Optional.empty();

        System.out.println(present);    // → Optional[hello]
        System.out.println(maybeNull);  // → Optional.empty
        System.out.println(empty);      // → Optional.empty

        // ── Checking presence ─────────────────────────────────
        System.out.println(present.isPresent()); // → true
        System.out.println(empty.isPresent());   // → false
        System.out.println(empty.isEmpty());     // → true  (Java 11+)

        // ── get() — use only after isPresent() check ─────────
        if (present.isPresent()) {
            System.out.println(present.get()); // → hello
        }
        // empty.get();                         // ❌ NoSuchElementException — never call blindly

        // ── orElse / orElseGet / orElseThrow ─────────────────
        String val1 = empty.orElse("default");
        System.out.println(val1);              // → default

        // orElseGet — lazily computes fallback (preferred when fallback is expensive)
        String val2 = empty.orElseGet(() -> "computed default");
        System.out.println(val2);              // → computed default

        // orElse always evaluates the argument, even if Optional is present
        // orElseGet only calls the supplier when Optional is empty → prefer orElseGet

        try {
            empty.orElseThrow(() -> new IllegalStateException("Value required!"));
        } catch (IllegalStateException e) {
            System.out.println("Caught: " + e.getMessage()); // → Value required!
        }

        // ── ifPresent — execute action only if value exists ───
        present.ifPresent(v -> System.out.println("Value is: " + v)); // → Value is: hello
        empty.ifPresent(v -> System.out.println("This won't print")); // → (nothing)

        // ── map — transform the value inside Optional ─────────
        Optional<Integer> length = present.map(String::length);
        System.out.println(length);  // → Optional[5]

        Optional<Integer> emptyLen = empty.map(String::length);
        System.out.println(emptyLen); // → Optional.empty  (no NPE)

        // Chaining map operations
        Optional<String> upper = present
            .map(String::toUpperCase)
            .filter(s -> s.length() > 3);
        System.out.println(upper);   // → Optional[HELLO]

        // ── filter — keep value only if predicate passes ──────
        Optional<String> filtered = present.filter(s -> s.startsWith("h"));
        System.out.println(filtered); // → Optional[hello]

        Optional<String> rejected = present.filter(s -> s.startsWith("z"));
        System.out.println(rejected); // → Optional.empty

        // ── flatMap — when the mapper itself returns Optional ──
        // map would give Optional<Optional<String>> — flatMap flattens it
        Optional<User> userOpt = findUserById(2);
        Optional<String> email = userOpt.flatMap(User::findEmail);
        System.out.println("Bob's email: " + email.orElse("no email")); // → no email

        Optional<String> aliceEmail = findUserById(1).flatMap(User::findEmail);
        System.out.println("Alice's email: " + aliceEmail.orElse("no email")); // → alice@...

        // ── Realistic pipeline ────────────────────────────────
        System.out.println("\n-- User lookup demo --");
        for (int id : List.of(1, 2, 99)) {
            String result = findUserById(id)
                .flatMap(User::findEmail)
                .map(String::toUpperCase)
                .orElse("NO EMAIL FOUND");
            System.out.println("ID " + id + " → " + result);
        }
        // → ID 1  → ALICE@EXAMPLE.COM
        // → ID 2  → NO EMAIL FOUND
        // → ID 99 → NO EMAIL FOUND

        // ── When NOT to use Optional ──────────────────────────
        // → Do not use as a field:   private Optional<String> name;  // ❌ not serializable
        // → Do not use as a parameter: void greet(Optional<String> name) // ❌ callers can pass null anyway
        // → Do not use for primitive booleans/int (use OptionalInt, OptionalLong instead)
        // → Optional is for return types only — it communicates "this method might return nothing"
    }
}
