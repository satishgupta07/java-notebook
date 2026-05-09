package modernjava;

// ============================================================
// CONCEPT: Sealed Classes (Java 17+)
// ============================================================
// A sealed class restricts which other classes can extend it.
// The permits clause names every allowed subtype explicitly.
// Each permitted subtype must be: final, sealed, or non-sealed.
//
// Why sealed? Enables EXHAUSTIVE pattern matching — the compiler
// can verify that every subtype is handled in a switch expression,
// similar to an enum but with full class capabilities.
//
// NOTE: Requires Java 17 or later.
// ============================================================

// ── Sealed hierarchy for shapes ──────────────────────────────
sealed interface Shape permits Circle, Rectangle, Triangle {
    double area();
    String name();
}

// permitted subtypes must declare final / sealed / non-sealed

// final — cannot be extended further
final class Circle implements Shape {
    private final double radius;

    Circle(double radius) { this.radius = radius; }

    @Override public double area() { return Math.PI * radius * radius; }
    @Override public String name() { return "Circle"; }
    public double radius()         { return radius; }

    @Override public String toString() {
        return String.format("Circle(r=%.1f)", radius);
    }
}

// final — cannot be extended further
final class Rectangle implements Shape {
    private final double width;
    private final double height;

    Rectangle(double width, double height) {
        this.width  = width;
        this.height = height;
    }

    @Override public double area() { return width * height; }
    @Override public String name() { return "Rectangle"; }
    public double width()          { return width; }
    public double height()         { return height; }

    @Override public String toString() {
        return String.format("Rectangle(%.1f x %.1f)", width, height);
    }
}

// non-sealed — re-opens the hierarchy; anyone can extend Triangle
// Use when you want exhaustive matching on Shape but allow open extension of Triangle
non-sealed class Triangle implements Shape {
    private final double base;
    private final double height;

    Triangle(double base, double height) {
        this.base   = base;
        this.height = height;
    }

    @Override public double area() { return 0.5 * base * height; }
    @Override public String name() { return "Triangle"; }

    @Override public String toString() {
        return String.format("Triangle(b=%.1f, h=%.1f)", base, height);
    }
}

// non-sealed allows this extension — Triangle is open again
class EquilateralTriangle extends Triangle {
    private final double side;

    EquilateralTriangle(double side) {
        super(side, side * Math.sqrt(3) / 2);
        this.side = side;
    }

    @Override public String name() { return "EquilateralTriangle"; }
    @Override public String toString() {
        return String.format("EquilateralTriangle(side=%.1f)", side);
    }
}

// ── A sealed class that uses sealed subtypes itself ──────────
// (showing a deeper sealed hierarchy)
sealed interface Expr permits Num, Add, Mul {}
record Num(int value)       implements Expr {}
record Add(Expr l, Expr r)  implements Expr {}
record Mul(Expr l, Expr r)  implements Expr {}

public class SealedClasses {

    // ── Exhaustive switch over sealed type ────────────────────
    // No default needed — compiler knows all subtypes of Shape
    static String describe(Shape shape) {
        return switch (shape) {
            case Circle    c -> String.format("Circle with radius %.1f, area %.2f",
                                              c.radius(), c.area());
            case Rectangle r -> String.format("Rectangle %.1f x %.1f, area %.2f",
                                              r.width(), r.height(), r.area());
            case Triangle  t -> String.format("Triangle area %.2f", t.area());
            // If you remove any case, the compiler raises an error — exhaustiveness guaranteed!
        };
    }

    // Evaluates the sealed Expr hierarchy recursively
    static int eval(Expr expr) {
        return switch (expr) {
            case Num(int v)        -> v;
            case Add(Expr l, Expr r) -> eval(l) + eval(r);
            case Mul(Expr l, Expr r) -> eval(l) * eval(r);
        };
    }

    public static void main(String[] args) {

        // ── Instantiate shapes ────────────────────────────────
        Shape circle    = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        Shape triangle  = new Triangle(3.0, 8.0);
        Shape equil     = new EquilateralTriangle(6.0);

        Shape[] shapes = { circle, rectangle, triangle, equil };

        // ── Exhaustive describe ───────────────────────────────
        System.out.println("-- Shape descriptions --");
        for (Shape s : shapes) {
            System.out.println(s + " → " + s.area());
        }

        // ── Pattern-matching switch (exhaustive) ─────────────
        System.out.println("\n-- Detailed descriptions --");
        System.out.println(describe(circle));
        System.out.println(describe(rectangle));
        System.out.println(describe(triangle));
        // describe(equil) works because EquilateralTriangle IS-A Triangle

        // ── Sealed Expr evaluation ────────────────────────────
        // Represents: (2 + 3) * 4
        Expr expression = new Mul(new Add(new Num(2), new Num(3)), new Num(4));
        System.out.println("\n(2 + 3) * 4 = " + eval(expression)); // → 20

        // ── instanceof with sealed types ──────────────────────
        System.out.println("\n-- instanceof checks --");
        for (Shape s : shapes) {
            if (s instanceof Circle c) {
                System.out.println("Found a circle, radius=" + c.radius());
            } else if (s instanceof Rectangle r) {
                System.out.println("Found a rectangle, area=" + r.area());
            } else {
                System.out.println("Found a " + s.name());
            }
        }

        // ── Why sealed over abstract class + open hierarchy ───
        // Without sealed: switch must have a default (compiler can't verify exhaustion)
        // With sealed: no default needed, add a new permitted subtype = compile error
        //              everywhere it's not handled — impossible to forget!
        System.out.println("\nSealed classes ensure every subtype is handled.");
        System.out.println("Adding a new Shape subtype breaks all incomplete switches.");
    }
}
