package oop;

// ============================================================
// CONCEPT: Abstraction
// ============================================================
// Abstraction = exposing WHAT something does, hiding HOW it does it.
//
// In Java, abstraction is achieved with:
//   • abstract class — a class that cannot be instantiated directly.
//     It can have abstract methods (no body — subclasses MUST implement)
//     AND concrete methods (with a body — subclasses inherit for free).
//
//   • interface     — a pure contract (covered in 07_interfaces.java)
//
// When to use abstract class vs interface:
// ┌──────────────────────────┬──────────────────────────┐
// │      Abstract Class      │        Interface         │
// ├──────────────────────────┼──────────────────────────┤
// │ Has-a base implementation│ Defines a capability     │
// │ Shares state (fields)    │ No instance fields       │
// │ Single inheritance only  │ Multiple implementations │
// │ e.g. Shape, Vehicle      │ e.g. Flyable, Serializable│
// └──────────────────────────┴──────────────────────────┘
// ============================================================

class Abstraction {
    public static void main(String[] args) {

        // ----------------------------------------------------------
        // Cannot instantiate an abstract class
        // ----------------------------------------------------------
        // Shape s = new Shape("red"); // ❌ compile error — Shape is abstract

        // ----------------------------------------------------------
        // Instantiate concrete subclasses
        // ----------------------------------------------------------
        Shape circle    = new Circle("red", 5.0);
        Shape rectangle = new Rectangle("blue", 4.0, 6.0);
        Shape triangle  = new Triangle("green", 3.0, 4.0);

        // ----------------------------------------------------------
        // Polymorphic call — each shape computes area() its own way
        // ----------------------------------------------------------
        Shape[] shapes = { circle, rectangle, triangle };

        for (Shape shape : shapes) {
            // area() is abstract — behaviour differs per subclass
            System.out.printf("%-10s | color: %-6s | area: %.2f%n",
                shape.getClass().getSimpleName(),
                shape.color,
                shape.area());
        }

        System.out.println();

        // ----------------------------------------------------------
        // Concrete method in the abstract class — shared by all subclasses
        // ----------------------------------------------------------
        // describe() is defined once in Shape; every subclass gets it.
        for (Shape shape : shapes) {
            shape.describe(); // → I am a [type] and my area is [value]
        }

        System.out.println();

        // ----------------------------------------------------------
        // Abstract method enforces the contract
        // ----------------------------------------------------------
        // If you create a new subclass and forget area(), the compiler
        // immediately tells you:
        //   class BadShape extends Shape { }
        //   // ❌ BadShape must implement abstract method Shape.area()
    }
}

// ----------------------------------------------------------
// Shape — abstract base class
// Cannot be instantiated, but defines the common contract + state.
// ----------------------------------------------------------
abstract class Shape {

    String color; // shared field — all shapes have a color

    Shape(String color) {
        this.color = color;
    }

    // Abstract method — NO body here.
    // Every concrete subclass MUST provide its own implementation.
    abstract double area();

    // Concrete method — shared implementation all subclasses inherit.
    // Subclasses can override this too, but they don't have to.
    void describe() {
        System.out.printf("I am a %s and my area is %.2f%n",
            getClass().getSimpleName(), area());
    }
}

// ----------------------------------------------------------
// Circle — concrete subclass; must implement area()
// ----------------------------------------------------------
class Circle extends Shape {

    double radius;

    Circle(String color, double radius) {
        super(color);         // → call Shape(color) constructor
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius; // π r²
    }
}

// ----------------------------------------------------------
// Rectangle — concrete subclass
// ----------------------------------------------------------
class Rectangle extends Shape {

    double width;
    double height;

    Rectangle(String color, double width, double height) {
        super(color);
        this.width  = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}

// ----------------------------------------------------------
// Triangle — concrete subclass
// ----------------------------------------------------------
class Triangle extends Shape {

    double base;
    double height;

    Triangle(String color, double base, double height) {
        super(color);
        this.base   = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height; // ½ × base × height
    }
}
