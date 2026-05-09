package functional;

// ============================================================
// CONCEPT: Lambda Expressions & Functional Interfaces
// ============================================================
// A lambda is an anonymous function: (params) -> body.
// It can only be used where a functional interface is expected.
// A functional interface has exactly ONE abstract method
// (but may have default/static methods).
// ============================================================

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.function.*;

// Custom functional interface — must have exactly one abstract method
@FunctionalInterface
interface Transformer<T> {
    T transform(T input);
    // void anotherMethod(); // ❌ would break @FunctionalInterface — two abstract methods
}

// Another custom functional interface
@FunctionalInterface
interface StringCombiner {
    String combine(String a, String b);
}

public class Lambda {
    public static void main(String[] args) throws Exception {

        // ── Runnable — no args, no return ────────────────────
        Runnable greet = () -> System.out.println("Hello from Runnable!");
        greet.run();

        // ── Callable<T> — no args, returns T, throws Exception
        Callable<String> task = () -> "Result from Callable";
        System.out.println(task.call());

        // ── Predicate<T> — T -> boolean ──────────────────────
        Predicate<String> isLong      = s -> s.length() > 5;
        Predicate<String> startsWithA = s -> s.startsWith("A");

        System.out.println(isLong.test("Hi"));         // → false
        System.out.println(isLong.test("Hello World")); // → true

        // Predicates can be composed
        Predicate<String> longAndStartsA = isLong.and(startsWithA);
        System.out.println(longAndStartsA.test("Alexander")); // → true
        System.out.println(longAndStartsA.test("Bob"));       // → false

        // ── Function<T,R> — T -> R ───────────────────────────
        Function<String, Integer> strLen   = s -> s.length();
        Function<Integer, String> intToStr = n -> "Number: " + n;

        System.out.println(strLen.apply("lambda"));         // → 6

        // andThen chains two functions: f.andThen(g) = g(f(x))
        Function<String, String> pipeline = strLen.andThen(intToStr);
        System.out.println(pipeline.apply("hello"));        // → Number: 5

        // ── Consumer<T> — T -> void (side effect only) ───────
        Consumer<String> printer  = s -> System.out.println("  >> " + s);
        Consumer<String> upper    = s -> System.out.println("  >> " + s.toUpperCase());

        printer.accept("consumer demo");
        // Chain consumers with andThen
        Consumer<String> both = printer.andThen(upper);
        both.accept("chained");

        // ── Supplier<T> — () -> T ────────────────────────────
        Supplier<Double> randomNum = () -> Math.random();
        Supplier<String> greeting  = () -> "Good morning!";

        System.out.println(greeting.get());               // → Good morning!
        System.out.println(randomNum.get());              // → some random double

        // ── BiFunction<T,U,R> — (T,U) -> R ──────────────────
        BiFunction<String, Integer, String> repeat =
            (s, n) -> s.repeat(n);

        System.out.println(repeat.apply("ab", 3));        // → ababab

        // ── Custom functional interface ───────────────────────
        Transformer<String> shout = s -> s.toUpperCase() + "!";
        System.out.println(shout.transform("hello"));     // → HELLO!

        StringCombiner joiner = (a, b) -> a + " + " + b;
        System.out.println(joiner.combine("Java", "Lambdas")); // → Java + Lambdas

        // ── Method References (shorthand for simple lambdas) ──
        // Class::staticMethod  →  replaces (x) -> Class.staticMethod(x)
        Function<String, Integer> parse = Integer::parseInt;
        System.out.println(parse.apply("42"));            // → 42

        // Class::instanceMethod on type
        // replaces (s) -> s.toUpperCase()
        Function<String, String> toUpper = String::toUpperCase;
        System.out.println(toUpper.apply("method ref"));  // → METHOD REF

        // ── Filtering a List with Predicate ──────────────────
        List<String> names = Arrays.asList(
            "Alice", "Bob", "Charlie", "Dan", "Eve", "Frank"
        );

        Predicate<String> longName = name -> name.length() > 3;

        System.out.println("\nNames longer than 3 chars:");
        names.stream()
             .filter(longName)
             .forEach(printer);           // → Alice, Charlie, Frank
    }
}
