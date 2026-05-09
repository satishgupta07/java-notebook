package functional;

// ============================================================
// CONCEPT: Method References
// ============================================================
// Method references are a shorthand notation for lambdas that
// simply call an existing method. They improve readability when
// the lambda body is a single method call with no extra logic.
//
// Four types:
//  1. Static method          Class::staticMethod
//  2. Bound instance method  instance::method
//  3. Unbound instance method Class::instanceMethod
//  4. Constructor reference  Class::new
// ============================================================

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

// Helper classes used for constructor reference examples
class Point {
    double x, y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Instance method — will be used as unbound reference
    double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }

    @Override
    public String toString() {
        return String.format("Point(%.1f, %.1f)", x, y);
    }
}

class Printer {
    private final String prefix;

    Printer(String prefix) { this.prefix = prefix; }

    // Instance method on a specific object — bound reference
    void print(String message) {
        System.out.println(prefix + message);
    }
}

public class MethodReferences {
    // Static method — used in static reference examples
    static boolean isEven(int n) { return n % 2 == 0; }

    static String formatName(String name) {
        return "[" + name.trim().toUpperCase() + "]";
    }

    public static void main(String[] args) {

        // ══ TYPE 1: Static Method Reference ══════════════════
        // Lambda:   n -> MethodReferences.isEven(n)
        // Ref:      MethodReferences::isEven
        IntPredicate evenLambda = n -> isEven(n);
        IntPredicate evenRef    = MethodReferences::isEven;  // same thing, cleaner

        System.out.println("Lambda  — isEven(4): " + evenLambda.test(4)); // → true
        System.out.println("Ref     — isEven(7): " + evenRef.test(7));    // → false

        // Another static example: Integer::parseInt
        Function<String, Integer> parseLambda = s -> Integer.parseInt(s);
        Function<String, Integer> parseRef    = Integer::parseInt;        // cleaner

        System.out.println(parseLambda.apply("123")); // → 123
        System.out.println(parseRef.apply("456"));    // → 456

        // Static ref in stream pipeline
        List<String> numberStrings = List.of("10", "20", "30", "40");
        List<Integer> numbers = numberStrings.stream()
            .map(Integer::parseInt)                   // static method ref
            .collect(Collectors.toList());
        System.out.println("Parsed: " + numbers);    // → [10, 20, 30, 40]


        // ══ TYPE 2: Bound Instance Method Reference ══════════
        // An instance is captured — the reference always calls
        // the method on THAT specific object.
        // Lambda:  s -> printer.print(s)
        // Ref:     printer::print
        Printer consolePrinter = new Printer(">> ");
        Consumer<String> printLambda = s -> consolePrinter.print(s);
        Consumer<String> printRef    = consolePrinter::print;       // same

        printLambda.accept("via lambda");               // → >> via lambda
        printRef.accept("via method ref");              // → >> via method ref

        // Another bound example: a specific string's method
        String prefix = "Hello, ";
        Function<String, String> greetLambda = name -> prefix.concat(name);
        Function<String, String> greetRef    = prefix::concat;

        System.out.println(greetLambda.apply("World"));  // → Hello, World
        System.out.println(greetRef.apply("Java"));      // → Hello, Java

        // Bound ref in pipeline
        List<String> words = List.of("alpha", "beta", "gamma");
        words.stream()
             .forEach(consolePrinter::print);           // bound: always uses consolePrinter


        // ══ TYPE 3: Unbound Instance Method Reference ════════
        // No captured instance — the first argument becomes the receiver.
        // Lambda:  s -> s.toUpperCase()
        // Ref:     String::toUpperCase
        Function<String, String> upperLambda = s -> s.toUpperCase();
        Function<String, String> upperRef    = String::toUpperCase;  // cleaner

        System.out.println(upperLambda.apply("hello")); // → HELLO
        System.out.println(upperRef.apply("world"));    // → WORLD

        // Unbound with two params: (instance, arg) -> instance.method(arg)
        BiFunction<String, String, Boolean> startsLambda = (s, p) -> s.startsWith(p);
        BiFunction<String, String, Boolean> startsRef    = String::startsWith;

        System.out.println(startsLambda.apply("lambda", "la"));  // → true
        System.out.println(startsRef.apply("reference", "ref")); // → true

        // Unbound with custom class
        List<Point> points = List.of(
            new Point(3, 4), new Point(1, 1), new Point(0, 5)
        );

        // Lambda:  p -> p.distanceFromOrigin()
        // Ref:     Point::distanceFromOrigin
        points.stream()
              .map(Point::distanceFromOrigin)           // unbound instance ref
              .map(d -> String.format("%.2f", d))
              .forEach(System.out::println);            // → 5.00, 1.41, 5.00


        // ══ TYPE 4: Constructor Reference ════════════════════
        // Lambda:  (x, y) -> new Point(x, y)
        // Ref:     Point::new
        BiFunction<Double, Double, Point> pointLambda = (x, y) -> new Point(x, y);
        BiFunction<Double, Double, Point> pointRef    = Point::new;  // cleaner

        Point p1 = pointLambda.apply(1.0, 2.0);
        Point p2 = pointRef.apply(3.0, 4.0);
        System.out.println(p1);   // → Point(1.0, 2.0)
        System.out.println(p2);   // → Point(3.0, 4.0)

        // Constructor ref for lists/arrays
        Supplier<ArrayList<String>> listFactory = ArrayList::new;
        ArrayList<String> newList = listFactory.get();
        newList.add("constructed via ref");
        System.out.println(newList);

        // ── Summary table ─────────────────────────────────────
        System.out.println("\n-- Method Reference Summary --");
        System.out.println("Static:      Integer::parseInt         ←  (s) -> Integer.parseInt(s)");
        System.out.println("Bound:       consolePrinter::print     ←  (s) -> consolePrinter.print(s)");
        System.out.println("Unbound:     String::toUpperCase       ←  (s) -> s.toUpperCase()");
        System.out.println("Constructor: Point::new                ←  (x,y) -> new Point(x,y)");
    }
}
