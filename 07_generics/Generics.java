package generics;

// ============================================================
// CONCEPT: Generics
// ============================================================
// Generics allow classes, interfaces, and methods to operate
// on types specified as parameters. They provide compile-time
// type safety and eliminate the need for casting.
// ============================================================

// Generic class — T is a type parameter (placeholder)
class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Box[" + value + "]";
    }
}

// Generic class with two type parameters
class Pair<K, V> {
    private final K key;
    private final V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey()   { return key; }
    public V getValue() { return value; }

    @Override
    public String toString() {
        return "Pair(" + key + ", " + value + ")";
    }
}

// Bounded type parameter — T must be a Number or subclass
class NumberBox<T extends Number> {
    private T value;

    public NumberBox(T value) {
        this.value = value;
    }

    // We can call Number methods on T because T extends Number
    public double doubleValue() {
        return value.doubleValue();
    }
}

public class Generics {
    // Generic method — type parameter declared before return type
    public static <T> T identity(T val) {
        return val; // returns the same value, type preserved
    }

    // Bounded generic method — only accepts Comparable types
    public static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    public static void main(String[] args) {

        // ── Generic Class ────────────────────────────────────
        Box<String> stringBox = new Box<>("Hello");
        Box<Integer> intBox   = new Box<>(42);

        System.out.println(stringBox);              // → Box[Hello]
        System.out.println(intBox);                 // → Box[42]

        String s = stringBox.getValue();            // no cast needed
        int    n = intBox.getValue();               // auto-unboxed

        // ── Raw Types (pre-generics style — avoid) ───────────
        Box rawBox = new Box("raw");                // → compiler warning: raw type
        Object raw = rawBox.getValue();             // returns Object — no type info
        // String bad = (String) rawBox.getValue(); // ← works but defeats the purpose
        // If rawBox held an Integer, the cast above would throw ClassCastException at runtime
        System.out.println("Raw value: " + raw);

        // ── Generic Method ───────────────────────────────────
        String  result1 = identity("Generic");      // → "Generic"
        Integer result2 = identity(99);             // → 99
        System.out.println(result1 + " " + result2);

        // ── Bounded Type Parameters ──────────────────────────
        NumberBox<Integer> ni = new NumberBox<>(7);
        NumberBox<Double>  nd = new NumberBox<>(3.14);
        // NumberBox<String> ns = new NumberBox<>("hi"); // ❌ String does not extend Number

        System.out.println("Int as double: " + ni.doubleValue());   // → 7.0
        System.out.println("Double value:  " + nd.doubleValue());   // → 3.14

        // ── Bounded Generic Method ───────────────────────────
        System.out.println(max(10, 20));            // → 20
        System.out.println(max("apple", "mango")); // → mango

        // ── Multiple Type Parameters ─────────────────────────
        Pair<String, Integer> person = new Pair<>("Alice", 30);
        Pair<String, String>  coord  = new Pair<>("lat", "51.5N");

        System.out.println(person);                 // → Pair(Alice, 30)
        System.out.println(coord);                  // → Pair(lat, 51.5N)

        String key   = person.getKey();             // type-safe — no cast
        int    age   = person.getValue();
        System.out.println(key + " is " + age);
    }
}
