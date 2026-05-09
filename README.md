# Java — Complete Learning Guide

---

## Quick Reference

```
Step 0              How Java Executes — JVM, JDK, JRE, Compilation & Bytecode

PHASE 1 — Java Foundations (01_foundations/)
Step 1              01_foundations/01_variables.java         Variables & Primitive Data Types
Step 2              01_foundations/02_type_casting.java      Type Casting & Wrapper Classes
Step 3              01_foundations/03_operators.java         Operators
Step 4              01_foundations/04_strings.java           Strings & StringBuilder
Step 5              01_foundations/05_arrays.java            Arrays (1D, 2D, Multi-dimensional)

PHASE 2 — Control Flow (02_control_flow/)
Step 6              02_control_flow/01_if_else.java          if/else, switch, ternary, Truthy/Falsy
Step 7              02_control_flow/02_loops.java            for, while, do-while, enhanced for

PHASE 3 — Methods (03_methods/)
Step 8              03_methods/01_methods.java               Methods — Definition, Parameters, Return Types
Step 9              03_methods/02_overloading.java           Method Overloading & Varargs
Step 10             03_methods/03_recursion.java             Recursion

PHASE 4 — Object-Oriented Programming (04_oop/)
Step 11             04_oop/01_classes_objects.java           Classes & Objects
Step 12             04_oop/02_constructors.java              Constructors & this keyword
Step 13             04_oop/03_encapsulation.java             Encapsulation & Access Modifiers
Step 14             04_oop/04_inheritance.java               Inheritance & super keyword
Step 15             04_oop/05_polymorphism.java              Polymorphism & Method Overriding
Step 16             04_oop/06_abstraction.java               Abstraction — Abstract Classes
Step 17             04_oop/07_interfaces.java                Interfaces & default methods
Step 18             04_oop/08_static_final.java              static & final keywords
Step 19             04_oop/09_getters_setters.java           Getters, Setters & Records

PHASE 5 — Collections Framework (05_collections/)
Step 20             05_collections/01_list.java              ArrayList & LinkedList
Step 21             05_collections/02_map_set.java           HashMap, HashSet, LinkedHashMap, TreeMap
Step 22             05_collections/03_queue_stack.java       Stack, Queue, Deque, PriorityQueue
Step 23             05_collections/04_sorting.java           Comparable & Comparator

PHASE 6 — Exception Handling (06_exceptions/)
Step 24             06_exceptions/01_try_catch.java          try/catch/finally, throws, throw
Step 25             06_exceptions/02_custom_exceptions.java  Custom Exceptions

PHASE 7 — Generics (07_generics/)
Step 26             07_generics/01_generics.java             Generic Classes & Methods
Step 27             07_generics/02_wildcards.java            Bounded Types & Wildcards

PHASE 8 — Functional Programming (08_functional/)
Step 28             08_functional/01_lambda.java             Lambda Expressions & Functional Interfaces
Step 29             08_functional/02_streams.java            Stream API
Step 30             08_functional/03_optional.java           Optional
Step 31             08_functional/04_method_references.java  Method References

PHASE 9 — Modern Java (09_modern_java/)
Step 32             09_modern_java/01_records.java           Records
Step 33             09_modern_java/02_sealed_classes.java    Sealed Classes
Step 34             09_modern_java/03_pattern_matching.java  Pattern Matching & instanceof
Step 35             09_modern_java/04_var.java               var — Local Variable Type Inference
Step 36             09_modern_java/05_text_blocks.java       Text Blocks

PHASE 10 — Multithreading (10_threads/)
Step 37             10_threads/01_threads.java               Threads & Runnable
Step 38             10_threads/02_synchronization.java       synchronized, volatile & Atomic
Step 39             10_threads/03_executor.java              Executor Framework & CompletableFuture
```

---

## Step 0 — How Java Works

> *"Write once, run anywhere."* — Java's core promise

Before writing any Java code, understand what happens when you run it. Unlike JavaScript (interpreted in the browser) or C (compiled to machine code), Java sits in the middle — it compiles to **bytecode**, which is then interpreted/JIT-compiled by the JVM.

### Compilation & Execution Flow

```
YourCode.java  →  javac (compiler)  →  YourCode.class (bytecode)  →  JVM (interpreter)  →  Machine Code (0s and 1s)
(human-readable)   (byte code)          (byte code)
```

### Platform Independence

- Bytecode can run on **all operating systems** — that's why Java is platform-independent
- When compiling C/C++ code you get one platform-specific binary (platform-dependent)
- In Java you get bytecode; JVM converts this to machine code at runtime
- **Java is platform-independent, but JVM is platform-dependent** (each OS has its own JVM implementation)

### The Java Ecosystem: JDK vs JRE vs JVM vs JIT

```
┌─────────────────────────────────────────────┐
│  JDK  (Java Development Kit)                │
│  ┌───────────────────────────────────────┐  │
│  │  JRE  (Java Runtime Environment)      │  │
│  │  ┌─────────────────────────────────┐  │  │
│  │  │  JVM  (Java Virtual Machine)    │  │  │
│  │  │  [ JIT ]  (Just-In-Time)        │  │  │
│  │  └─────────────────────────────────┘  │  │
│  │  + Library Classes                    │  │
│  └───────────────────────────────────────┘  │
│  + Development Tools                        │
└─────────────────────────────────────────────┘
```

| Component | Full Name | Contains | Purpose |
|-----------|-----------|----------|---------|
| **JDK** | Java Development Kit | JRE + compiler (`javac`) + dev tools | Write, compile, and run Java programs |
| **JRE** | Java Runtime Environment | JVM + Library Classes | Run compiled Java programs |
| **JVM** | Java Virtual Machine | Interpreter + JIT compiler | Execute bytecode on any platform |
| **JIT** | Just-In-Time Compiler | Part of JVM | Converts hot bytecode to native machine code at runtime |

> **Rule of thumb:** To develop Java → install JDK. To just run Java programs → JRE is enough. JVM alone is never installed separately.

### Compile Time vs Runtime

```
Compile Time                    Runtime
────────────                    ───────
Java Source Code                Class File (Bytecode)
       ↓                               ↓
  Class Loader              JVM Class Loader
       ↓                               ↓
Byte Code Verifier          Loads class file & generates binary data
       ↓                     → An object of this class is created (new)
   Interpreter               → JVM verifies the class file
       ↓                     → Allocates memory for class variables; sets default values
    Running                  → Symbolic references resolved from the type pool
       ↓                     → Instance variables assigned to values defined in code/static block
    Hardware
```

### JVM Memory (Stack and Heap)

- **Heap** — where objects live (garbage-collected); stores object data
- **Stack** — per-thread; stores stack frames (local variables + method calls); each time a method is called, a new stack frame is created → popped when the method returns
- **Method Area** — stores class metadata, static variables, method bytecode
- **PC Register** — tracks which instruction each thread is executing
- **Garbage Collector** — automatically reclaims heap memory for objects no longer referenced

### The Entry Point

Every standalone Java program must have a `main` method — the JVM looks for this specific signature to start execution:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

| Keyword | Why it's there |
|---------|---------------|
| `public` | JVM can call it from outside the class |
| `static` | JVM calls it without creating an object |
| `void` | Main doesn't return a value to the JVM |
| `String[] args` | Command-line arguments passed at runtime |

---

**## Phase 1 — Java Foundations**

---

## Step 1 — Variables & Primitive Data Types

> [01_foundations/01_variables.java](01_foundations/01_variables.java)

Java is a **statically typed** language — every variable must have a declared type, and that type cannot change. This is the opposite of JavaScript's dynamic typing. The compiler catches type errors before your code ever runs.

### Primitive Types

Java has exactly 8 primitive types. They are stored directly on the **Stack** (not the Heap) and are not objects.

| Type | Size | Range / Notes | Example |
|------|------|---------------|---------|
| `byte` | 8-bit | −128 to 127 | `byte b = 100;` |
| `short` | 16-bit | −32,768 to 32,767 | `short s = 5000;` |
| `int` | 32-bit | ~−2.1B to 2.1B (most common) | `int age = 25;` |
| `long` | 64-bit | Very large integers; suffix `L` | `long big = 10_000_000_000L;` |
| `float` | 32-bit | Decimal; suffix `f` | `float pi = 3.14f;` |
| `double` | 64-bit | Decimal; default for decimals | `double d = 3.14159;` |
| `char` | 16-bit | Single Unicode character in `' '` | `char c = 'A';` |
| `boolean` | 1-bit | `true` or `false` only | `boolean flag = true;` |

```java
int age = 25;
double salary = 75_000.50;   // _ for readability (Java 7+)
char grade = 'A';
boolean isActive = true;
long population = 8_000_000_000L;  // L suffix required for long literals
```

### Variable Declaration vs Initialization

```java
int x;         // declared — not yet initialized (cannot use until assigned)
int y = 10;    // declared and initialized
x = 5;         // now initialized — safe to use
```

> Java will not let you use an uninitialized local variable — the compiler rejects it. This catches an entire class of bugs at compile time that JavaScript would only catch at runtime (if at all).

### `final` variables (constants)

```java
final double PI = 3.14159;
// PI = 3.0;  // compile error — cannot reassign a final variable
```

Use `final` instead of `const` (Java has no `const` keyword for locals). By convention, constants are `UPPER_SNAKE_CASE`.

---

## Step 2 — Type Casting & Wrapper Classes

> [01_foundations/02_type_casting.java](01_foundations/02_type_casting.java)

**Type casting** converts a value from one type to another. Java distinguishes between safe conversions (widening) and potentially lossy ones (narrowing).

### Widening (Implicit) Casting — automatic, no data loss

Java promotes smaller types to larger ones automatically:

```
byte → short → int → long → float → double
```

```java
int i = 100;
long l = i;      // automatic — int fits inside long
double d = l;    // automatic — long fits inside double
```

### Narrowing (Explicit) Casting — manual, may lose data

Going from a larger type to a smaller one requires an explicit cast because data can be lost:

```java
double d = 9.99;
int i = (int) d;   // i = 9 — decimal portion is truncated (NOT rounded)

long big = 130L;
byte b = (byte) big;  // b = -126 — overflow wraps around (130 > 127)
```

> Always be intentional with narrowing casts. Truncation and overflow produce silent, incorrect results that are hard to debug.

### Wrapper Classes

Every primitive has a corresponding **Wrapper class** — an object version of the primitive. Required whenever Java needs an object (e.g. in Collections, Generics).

| Primitive | Wrapper |
|-----------|---------|
| `int` | `Integer` |
| `double` | `Double` |
| `boolean` | `Boolean` |
| `char` | `Character` |
| `long` | `Long` |
| `float` | `Float` |
| `byte` | `Byte` |
| `short` | `Short` |

**Autoboxing** — Java automatically converts primitive → wrapper when needed:

```java
int x = 42;
Integer obj = x;          // autoboxing — int → Integer (automatic)
int back = obj;           // unboxing — Integer → int (automatic)

// Useful wrapper methods
int parsed = Integer.parseInt("123");   // String → int
String s    = Integer.toString(42);     // int → String
int max     = Integer.MAX_VALUE;        // 2147483647
int min     = Integer.MIN_VALUE;        // -2147483648
```

---

## Step 3 — Operators

> [01_foundations/03_operators.java](01_foundations/03_operators.java)

### Arithmetic Operators

```java
int a = 10, b = 3;
a + b   // 13
a - b   // 7
a * b   // 30
a / b   // 3   — integer division, remainder discarded
a % b   // 1   — modulo (remainder)
```

> Integer division truncates: `10 / 3 = 3`, not `3.33`. To get decimal division, cast one operand: `(double) a / b = 3.33`.

### Comparison & Logical Operators

```java
// Comparison — always returns boolean
a == b    // equal (value comparison for primitives)
a != b    // not equal
a > b     // greater than
a >= b    // greater than or equal
a < b     // less than
a <= b    // less than or equal

// Logical
true && false   // false — AND (both must be true)
true || false   // true  — OR (at least one must be true)
!true           // false — NOT
```

> **`==` for objects compares references, not values.** Two `String` objects with the same content are NOT `==`. Use `.equals()` for object content comparison.

```java
String s1 = new String("hello");
String s2 = new String("hello");
s1 == s2        // false — different objects in memory
s1.equals(s2)   // true  — same content
```

### Short-Circuit Evaluation

```java
// && stops at first false — right side never evaluated if left is false
false && someExpensiveMethod()   // someExpensiveMethod() NOT called

// || stops at first true — right side never evaluated if left is true
true || someExpensiveMethod()    // someExpensiveMethod() NOT called
```

### Bitwise Operators

```java
5 & 3    //  1 — AND
5 | 3    //  7 — OR
5 ^ 3    //  6 — XOR
~5       // -6 — bitwise NOT
5 << 1   // 10 — left shift (×2)
5 >> 1   //  2 — right shift (÷2)
```

---

## Step 4 — Strings & StringBuilder

> [01_foundations/04_strings.java](01_foundations/04_strings.java)

In Java, `String` is a **class** (not a primitive), and String objects are **immutable** — once created, the content never changes. Every method that appears to modify a string actually returns a brand-new String object.

### String Pool

```java
String a = "hello";           // stored in String Pool (intern'd)
String b = "hello";           // reuses same object from Pool
String c = new String("hello"); // forces a new object on Heap (avoid this)

a == b        // true  — same Pool object
a == c        // false — c is a separate Heap object
a.equals(c)   // true  — same content
```

> Always use `.equals()` to compare String content. Never use `==` for Strings in practice.

### Common String Methods

```java
String s = "  Hello, World!  ";

s.length()              // 17
s.trim()                // "Hello, World!" — removes leading/trailing whitespace
s.strip()               // "Hello, World!" — Unicode-aware trim (Java 11+)
s.toUpperCase()         // "  HELLO, WORLD!  "
s.toLowerCase()         // "  hello, world!  "
s.charAt(2)             // 'H' (after trim... or 'H' at index 2 of original)
s.indexOf("World")      // 9
s.contains("Hello")     // true
s.startsWith("  He")    // true
s.endsWith("!  ")       // true
s.replace("World", "Java") // "  Hello, Java!  "
s.substring(7, 12)      // "Hello" — [startIndex, endIndex)
s.split(", ")           // ["  Hello", "World!  "]
s.isEmpty()             // false
s.isBlank()             // false (Java 11+)
String.valueOf(42)      // "42" — convert any type to String
```

### StringBuilder — Mutable Strings

Since `String` is immutable, concatenating in a loop creates many temporary objects. Use `StringBuilder` when building strings incrementally:

```java
// BAD — creates a new String object every iteration
String result = "";
for (int i = 0; i < 1000; i++) {
    result += i;   // 1000 string allocations!
}

// GOOD — StringBuilder mutates in place
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    sb.append(i);
}
String result = sb.toString();
```

| | `String` | `StringBuilder` | `StringBuffer` |
|--|---------|-----------------|----------------|
| Mutable | No | Yes | Yes |
| Thread-safe | Yes (immutable) | No | Yes |
| Performance | Slow for concatenation | Fast | Slower than StringBuilder |

> Use `StringBuilder` in single-threaded code. `StringBuffer` adds synchronization overhead — only use it if multiple threads share the same buffer.

---

## Step 5 — Arrays

> [01_foundations/05_arrays.java](01_foundations/05_arrays.java)

An array is a fixed-size, ordered container of elements of the **same type**. Size is set at creation and cannot change — for resizable collections, use `ArrayList`.

### 1D Arrays

```java
// Declaration and initialization
int[] nums = new int[5];       // [0, 0, 0, 0, 0] — default value is 0
int[] nums = {1, 2, 3, 4, 5}; // array literal — preferred

// Access and modify
nums[0] = 10;          // set first element
System.out.println(nums[2]);   // get element at index 2
System.out.println(nums.length);  // 5 — not a method, it's a field

// Iterate
for (int i = 0; i < nums.length; i++) {
    System.out.println(nums[i]);
}

// Enhanced for (for-each)
for (int n : nums) {
    System.out.println(n);
}
```

### 2D Arrays

```java
int[][] matrix = new int[3][4];       // 3 rows, 4 columns
int[][] grid = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};
grid[1][2]   // 6 — row 1, column 2
```

### Arrays Utility Class

```java
import java.util.Arrays;

int[] arr = {5, 2, 8, 1, 9};
Arrays.sort(arr);                    // [1, 2, 5, 8, 9] — sorts in place
Arrays.toString(arr)                 // "[1, 2, 5, 8, 9]" — human-readable print
Arrays.fill(arr, 0)                  // [0, 0, 0, 0, 0] — fill all with value
int[] copy = Arrays.copyOf(arr, 3);  // [0, 0, 0] — copy first 3 elements
Arrays.binarySearch(arr, 5)          // index of 5 (array must be sorted first)
```

> Default values in Java arrays: `int/long/short/byte` → `0`, `double/float` → `0.0`, `boolean` → `false`, `char` → `'\u0000'`, `Object` → `null`.

---

**## Phase 2 — Control Flow**

---

## Step 6 — if/else, switch & Ternary

> [02_control_flow/01_if_else.java](02_control_flow/01_if_else.java)

### if / else if / else

```java
int score = 85;

if (score >= 90) {
    System.out.println("A");
} else if (score >= 80) {
    System.out.println("B");
} else if (score >= 70) {
    System.out.println("C");
} else {
    System.out.println("F");
}
```

### Truthy / Falsy — Java is Strict

Unlike JavaScript, Java has **no implicit type coercion** in conditions. The condition in `if` must be exactly a `boolean`. `if (1)`, `if ("hello")`, `if (object)` — all compile errors.

```java
// Only valid boolean expressions:
if (x > 0) { }
if (flag) { }        // flag must be boolean
if (obj != null) { }
```

### switch Statement

```java
String day = "MONDAY";

switch (day) {
    case "MONDAY":
    case "TUESDAY":
        System.out.println("Weekday"); break;
    case "SATURDAY":
    case "SUNDAY":
        System.out.println("Weekend"); break;
    default:
        System.out.println("Unknown");
}
```

### switch Expression (Java 14+)

```java
// Modern — no fall-through, returns a value
String result = switch (day) {
    case "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY" -> "Weekday";
    case "SATURDAY", "SUNDAY" -> "Weekend";
    default -> throw new IllegalArgumentException("Invalid day: " + day);
};
```

> Prefer switch expressions (Java 14+) over switch statements — they eliminate the `break` footgun, support multiple labels per case, and can return a value.

### Ternary Operator

```java
int age = 20;
String status = (age >= 18) ? "adult" : "minor";
```

---

## Step 7 — Loops

> [02_control_flow/02_loops.java](02_control_flow/02_loops.java)

### for Loop

```java
for (int i = 0; i < 5; i++) {
    System.out.println(i);   // 0 1 2 3 4
}

// Counting down
for (int i = 10; i >= 0; i--) {
    System.out.println(i);
}
```

### while Loop

```java
int i = 0;
while (i < 5) {
    System.out.println(i);
    i++;
}
```

### do-while Loop

Executes the body **at least once**, then checks the condition:

```java
int i = 10;
do {
    System.out.println(i);   // prints 10 — runs once even though 10 < 5 is false
    i++;
} while (i < 5);
```

### Enhanced for (for-each)

```java
int[] arr = {10, 20, 30};
for (int n : arr) {
    System.out.println(n);
}

// Works on any Iterable (List, Set, etc.)
List<String> names = List.of("Alice", "Bob", "Charlie");
for (String name : names) {
    System.out.println(name);
}
```

### break & continue

```java
for (int i = 0; i < 10; i++) {
    if (i == 5) break;      // exit loop entirely when i==5
    if (i % 2 == 0) continue; // skip even numbers, go to next iteration
    System.out.println(i);  // prints 1, 3
}
```

### Labeled break (for nested loops)

```java
outer:
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (i == 1 && j == 1) break outer;  // exits BOTH loops
        System.out.println(i + "," + j);
    }
}
```

---

**## Phase 3 — Methods**

---

## Step 8 — Methods

> [03_methods/01_methods.java](03_methods/01_methods.java)

A **method** is a named block of code that performs a specific task. Java methods are always defined inside a class. Methods promote reuse and separation of concerns.

```java
// Anatomy:  [modifier] returnType methodName(parameterList) { body }
public static int add(int a, int b) {
    return a + b;
}

// Calling:
int result = add(3, 4);   // result = 7
```

### Return Types

```java
public static String greet(String name) {
    return "Hello, " + name + "!";
}

public static void printLine(String msg) {  // void — returns nothing
    System.out.println(msg);
    // no return statement needed
}
```

### Pass by Value — Java ALWAYS passes by value

```java
public static void modify(int x) {
    x = 100;  // only modifies the local copy
}

int n = 5;
modify(n);
System.out.println(n);  // still 5 — primitives are copied

// For objects, the REFERENCE is copied — both variables point to same object
public static void modifyList(List<Integer> list) {
    list.add(99);   // modifies the actual object on the Heap
}
```

> Java is "pass by value of the reference" for objects. The reference copy still points to the same Heap object — mutations to the object's state are visible to the caller, but reassigning the parameter does not affect the caller's variable.

---

## Step 9 — Method Overloading & Varargs

> [03_methods/02_overloading.java](03_methods/02_overloading.java)

**Method Overloading** — multiple methods with the same name but different parameter lists (type, number, or order of parameters). Return type alone is NOT enough to distinguish overloads.

```java
public static int add(int a, int b) { return a + b; }
public static double add(double a, double b) { return a + b; }
public static int add(int a, int b, int c) { return a + b + c; }

// Java picks the right version at compile time based on argument types
add(1, 2)          // calls int version → 3
add(1.0, 2.0)      // calls double version → 3.0
add(1, 2, 3)       // calls 3-param version → 6
```

### Varargs (Variable Arguments)

Accept any number of arguments of the same type. Must be the last parameter.

```java
public static int sum(int... nums) {   // nums is an int[] inside the method
    int total = 0;
    for (int n : nums) total += n;
    return total;
}

sum(1, 2, 3)           // 6
sum(1, 2, 3, 4, 5)     // 15
sum()                  // 0 — zero args is valid
```

---

## Step 10 — Recursion

> [03_methods/03_recursion.java](03_methods/03_recursion.java)

**Recursion** is a method calling itself to solve a smaller version of the same problem. Every recursive solution needs:
1. **Base case** — the condition that stops the recursion
2. **Recursive case** — the method calling itself with a smaller/simpler input

```java
// Factorial: n! = n × (n-1)!
public static int factorial(int n) {
    if (n == 0) return 1;          // base case
    return n * factorial(n - 1);  // recursive case
}
factorial(5)  // 5 × 4 × 3 × 2 × 1 = 120

// Fibonacci: fib(n) = fib(n-1) + fib(n-2)
public static int fib(int n) {
    if (n <= 1) return n;
    return fib(n - 1) + fib(n - 2);
}
```

> Recursion uses the **call stack**. Each call adds a stack frame. Too deep a recursion → `StackOverflowError`. Naive recursive Fibonacci has O(2^n) time complexity — use memoization or iteration for large inputs.

---

**## Phase 4 — Object-Oriented Programming**

---

## Step 11 — Classes & Objects

> [04_oop/01_classes_objects.java](04_oop/01_classes_objects.java)

> *"Everything in Java is an object (almost)."*

A **class** is a blueprint. An **object** is an instance of that blueprint created in memory. Java is built around objects — real-world entities modelled as data (fields) + behavior (methods).

```java
// Blueprint
class Car {
    String brand;   // field (instance variable)
    int speed;

    void accelerate() {          // method (behavior)
        speed += 10;
        System.out.println(brand + " going " + speed + " km/h");
    }
}

// Creating objects (instances)
Car car1 = new Car();    // allocated on the Heap
car1.brand = "Toyota";
car1.speed = 60;
car1.accelerate();       // "Toyota going 70 km/h"

Car car2 = new Car();    // completely independent object
car2.brand = "Honda";
```

> `new` allocates memory on the Heap and returns a reference. `car1` is a reference (pointer) stored on the Stack, pointing to the Car object on the Heap.

---

## Step 12 — Constructors & `this` Keyword

> [04_oop/02_constructors.java](04_oop/02_constructors.java)

A **constructor** is a special method that runs when an object is created with `new`. It initializes the object's fields. It has the same name as the class and no return type.

```java
class Person {
    String name;
    int age;

    // No-arg constructor
    Person() {
        this.name = "Unknown";
        this.age = 0;
    }

    // Parameterized constructor
    Person(String name, int age) {
        this.name = name;   // 'this' refers to the current object instance
        this.age = age;
    }

    // Constructor chaining — one constructor calls another
    Person(String name) {
        this(name, 18);   // calls Person(String name, int age)
    }
}

Person p1 = new Person("Alice", 30);
Person p2 = new Person("Bob");        // age defaults to 18
Person p3 = new Person();             // name="Unknown", age=0
```

> If you define no constructor, Java provides a **default no-arg constructor** automatically. Once you define any constructor, the default is no longer provided — you must add the no-arg one explicitly if still needed.

### `this` Keyword

| Use of `this` | Purpose |
|--------------|---------|
| `this.field = value` | Disambiguate field from parameter with the same name |
| `this(args)` | Call another constructor in the same class (must be first statement) |
| `return this` | Method chaining — fluent builder pattern |

---

## Step 13 — Encapsulation & Access Modifiers

> [04_oop/03_encapsulation.java](04_oop/03_encapsulation.java)

**Encapsulation** — hiding internal state and providing controlled access through methods. The goal: protect data from invalid modifications and keep implementation details private.

### Access Modifiers

| Modifier | Same Class | Same Package | Subclass | Everywhere |
|----------|-----------|--------------|----------|------------|
| `private` | ✅ | ❌ | ❌ | ❌ |
| (default/package) | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

```java
class BankAccount {
    private double balance;   // hidden from outside

    public void deposit(double amount) {
        if (amount > 0) balance += amount;  // validation before modification
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public double getBalance() { return balance; }  // read-only access
}
```

> **Rule:** Make fields `private` by default. Expose only what's needed through `public` methods. This lets you change internal implementation without breaking external code.

---

## Step 14 — Inheritance & `super` Keyword

> [04_oop/04_inheritance.java](04_oop/04_inheritance.java)

**Inheritance** lets a class acquire fields and methods from another class using `extends`. The child (subclass) inherits everything non-private from the parent (superclass) and can add new behaviour or override existing behaviour.

```java
class Animal {
    String name;

    Animal(String name) { this.name = name; }

    void makeSound() {
        System.out.println(name + " makes a sound");
    }

    void sleep() { System.out.println(name + " is sleeping"); }
}

class Dog extends Animal {
    String breed;

    Dog(String name, String breed) {
        super(name);       // calls Animal constructor — must be first statement
        this.breed = breed;
    }

    @Override
    void makeSound() {         // overrides parent method
        System.out.println(name + " barks");
    }

    void fetch() { System.out.println(name + " fetches the ball"); }
}

Dog d = new Dog("Rex", "Labrador");
d.makeSound();   // "Rex barks" — overridden method
d.sleep();       // "Rex is sleeping" — inherited from Animal
d.fetch();       // "Rex fetches the ball" — Dog's own method
```

### `super` Keyword

| Use of `super` | Purpose |
|---------------|---------|
| `super(args)` | Call the parent class constructor (must be first line) |
| `super.method()` | Call the parent class's version of an overridden method |
| `super.field` | Access parent field (if not private) |

> Java supports **single inheritance** for classes (a class can extend only one class). Multiple inheritance is achieved through **interfaces**. All classes implicitly extend `Object` if they don't extend anything else.

---

## Step 15 — Polymorphism & Method Overriding

> [04_oop/05_polymorphism.java](04_oop/05_polymorphism.java)

**Polymorphism** — "many forms". The same method call behaves differently depending on the actual object type at runtime. This is Java's most powerful OOP feature.

```java
Animal a1 = new Dog("Rex", "Lab");
Animal a2 = new Cat("Whiskers");
Animal a3 = new Animal("Generic");

// Same method call — different behaviour (runtime polymorphism)
a1.makeSound();   // "Rex barks"
a2.makeSound();   // "Whiskers meows"
a3.makeSound();   // "Generic makes a sound"

// Polymorphic collection
List<Animal> animals = List.of(a1, a2, a3);
for (Animal a : animals) {
    a.makeSound();   // each calls its own overridden version
}
```

### Rules for Method Overriding

- Same method name, return type, and parameters as the parent
- Cannot reduce visibility (`public` cannot be overridden as `private`)
- `@Override` annotation is optional but strongly recommended — compiler catches typos
- `static` methods are NOT overridden — they are **hidden** (bound at compile time, not runtime)
- `final` methods cannot be overridden

### Compile-time vs Runtime Binding

```java
Animal a = new Dog("Rex", "Lab");
a.makeSound();   // RUNTIME binding — calls Dog's makeSound (polymorphism)
// a.fetch();    // compile ERROR — Animal reference doesn't know about fetch()

// Downcasting to access subclass-specific methods
Dog d = (Dog) a;
d.fetch();       // now works
```

---

## Step 16 — Abstraction — Abstract Classes

> [04_oop/06_abstraction.java](04_oop/06_abstraction.java)

**Abstraction** — hiding complex implementation details and exposing only what's necessary. In Java, achieved through **abstract classes** and **interfaces**.

An **abstract class** cannot be instantiated — it exists only to be extended. It can have both abstract methods (no body — subclasses must implement) and concrete methods (with body).

```java
abstract class Shape {
    String color;

    Shape(String color) { this.color = color; }

    abstract double area();           // no body — subclass MUST implement
    abstract double perimeter();      // no body — subclass MUST implement

    void displayColor() {             // concrete — subclass inherits as-is
        System.out.println("Color: " + color);
    }
}

class Circle extends Shape {
    double radius;

    Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    double area() { return Math.PI * radius * radius; }

    @Override
    double perimeter() { return 2 * Math.PI * radius; }
}
```

> Use an abstract class when subclasses share common state (fields) or partial implementation. Use an interface when you only want to define a contract with no shared state.

---

## Step 17 — Interfaces

> [04_oop/07_interfaces.java](04_oop/07_interfaces.java)

An **interface** is a pure contract — it defines what a class must do, without saying how. A class can implement **multiple interfaces** (solving Java's single-inheritance limitation).

```java
interface Flyable {
    void fly();    // implicitly public and abstract

    default void land() {               // default method (Java 8+) — has a body
        System.out.println("Landing...");
    }

    static void checkWindSpeed() {      // static method in interface (Java 8+)
        System.out.println("Checking wind...");
    }
}

interface Swimmable {
    void swim();
}

class Duck implements Flyable, Swimmable {  // implements multiple interfaces
    @Override
    public void fly() { System.out.println("Duck flying"); }

    @Override
    public void swim() { System.out.println("Duck swimming"); }
}
```

### Abstract Class vs Interface

| Feature | Abstract Class | Interface |
|---------|---------------|-----------|
| Instantiation | No | No |
| Multiple inheritance | No (extend one) | Yes (implement many) |
| Fields | Can have instance fields | Only `public static final` constants |
| Constructor | Yes | No |
| Method bodies | Yes (concrete + abstract) | Only `default`/`static` methods |
| Use when | Shared state + partial impl | Pure contract / multiple types |

---

## Step 18 — `static` & `final` Keywords

> [04_oop/08_static_final.java](04_oop/08_static_final.java)

### `static` — belongs to the class, not any object

```java
class MathUtils {
    static final double PI = 3.14159;   // shared constant
    static int instanceCount = 0;       // shared counter across all objects

    static double square(double n) {    // utility method — no object needed
        return n * n;
    }
}

// No object needed — called on the class directly
double area = MathUtils.PI * MathUtils.square(5);
```

> `static` methods cannot use `this` and cannot access instance fields/methods — they have no object context.

### `final` — prevents change

| Applied to | Effect |
|------------|--------|
| `final` variable | Cannot be reassigned after initialization |
| `final` method | Cannot be overridden in a subclass |
| `final` class | Cannot be subclassed (e.g. `String`, `Integer` are final) |

```java
final class ImmutablePoint {          // no subclassing allowed
    final int x;                      // cannot be reassigned
    final int y;

    ImmutablePoint(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
```

---

## Step 19 — Getters, Setters & Records

> [04_oop/09_getters_setters.java](04_oop/09_getters_setters.java)

**Getters and Setters** are the conventional way to provide controlled access to `private` fields. They are verbose but give you a place to add validation logic.

```java
class Employee {
    private String name;
    private double salary;

    public String getName() { return name; }
    public void setName(String name) {
        if (name != null && !name.isBlank()) this.name = name;
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        if (salary >= 0) this.salary = salary;
    }
}
```

### Records (Java 16+) — Immutable Data Classes

For simple data carriers, `record` auto-generates constructor, getters, `equals()`, `hashCode()`, and `toString()`:

```java
record Point(int x, int y) { }  // that's it!

// Equivalent to a class with:
// - private final int x, y
// - canonical constructor Point(int x, int y)
// - public int x(), public int y()  — note: accessors, not getX()
// - equals(), hashCode(), toString()

Point p = new Point(3, 4);
p.x()          // 3
p.y()          // 4
p.toString()   // "Point[x=3, y=4]"
```

---

**## Phase 5 — Collections Framework**

---

## Step 20 — ArrayList & LinkedList

> [05_collections/01_list.java](05_collections/01_list.java)

The Java Collections Framework provides ready-made data structures. `List` is the most common — an ordered, index-accessible sequence that allows duplicates.

```java
import java.util.ArrayList;
import java.util.List;

// Always program to the interface (List), not the implementation (ArrayList)
List<String> names = new ArrayList<>();

names.add("Alice");
names.add("Bob");
names.add("Charlie");
names.add(1, "Dave");        // insert at index 1

names.get(0)                 // "Alice"
names.size()                 // 4
names.contains("Bob")        // true
names.indexOf("Charlie")     // 2
names.remove("Bob")          // removes by value
names.remove(0)              // removes by index
names.set(0, "Zara")         // replace element at index

List<String> sub = names.subList(0, 2);  // view, not a copy

// Iterate
for (String name : names) { System.out.println(name); }
names.forEach(System.out::println);   // method reference (Java 8+)
```

### ArrayList vs LinkedList

| | `ArrayList` | `LinkedList` |
|--|-------------|--------------|
| Backed by | Dynamic array | Doubly-linked list |
| `get(i)` | O(1) — direct index | O(n) — traversal |
| `add`/`remove` at end | O(1) amortized | O(1) |
| `add`/`remove` at middle | O(n) — shift elements | O(1) (once at node) |
| Memory | Less (no node overhead) | More (each node = value + 2 pointers) |
| Use when | Frequent random access | Frequent insert/delete at head/tail |

> Default to `ArrayList`. Switch to `LinkedList` only if profiling shows it helps.

---

## Step 21 — HashMap, HashSet & Friends

> [05_collections/02_map_set.java](05_collections/02_map_set.java)

### HashMap — key-value pairs, O(1) average lookup

```java
import java.util.HashMap;
import java.util.Map;

Map<String, Integer> scores = new HashMap<>();
scores.put("Alice", 95);
scores.put("Bob", 80);
scores.put("Alice", 100);   // overwrites — keys are unique

scores.get("Alice")               // 100
scores.getOrDefault("Dave", 0)    // 0 — safe get with fallback
scores.containsKey("Bob")         // true
scores.remove("Bob")
scores.size()                     // 1

// Iterate entries
for (Map.Entry<String, Integer> entry : scores.entrySet()) {
    System.out.println(entry.getKey() + ": " + entry.getValue());
}

scores.putIfAbsent("Carol", 75);  // only puts if key not present
scores.merge("Alice", 5, Integer::sum);  // Alice: 100+5=105
```

### HashSet — unique elements, O(1) average lookup

```java
import java.util.HashSet;
import java.util.Set;

Set<String> fruits = new HashSet<>();
fruits.add("apple");
fruits.add("banana");
fruits.add("apple");   // duplicate ignored silently

fruits.contains("apple")  // true
fruits.size()             // 2 — only unique elements
```

### Collection Comparison

| Collection | Ordered? | Sorted? | Duplicates? | Key-Value? | Null? |
|------------|---------|---------|-------------|-----------|-------|
| `ArrayList` | Yes (insertion) | No | Yes | No | Yes |
| `LinkedList` | Yes (insertion) | No | Yes | No | Yes |
| `HashSet` | No | No | No | No | One null |
| `LinkedHashSet` | Yes (insertion) | No | No | No | One null |
| `TreeSet` | No | Yes (natural) | No | No | No |
| `HashMap` | No | No | Keys: No | Yes | One null key |
| `LinkedHashMap` | Yes (insertion) | No | Keys: No | Yes | One null key |
| `TreeMap` | No | Yes (key order) | Keys: No | Yes | No |

---

## Step 22 — Stack, Queue, Deque & PriorityQueue

> [05_collections/03_queue_stack.java](05_collections/03_queue_stack.java)

```java
// Stack (LIFO) — use Deque as Stack (legacy Stack class is obsolete)
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1); stack.push(2); stack.push(3);
stack.pop()    // 3 — removes top
stack.peek()   // 2 — view top without removing

// Queue (FIFO)
Queue<String> queue = new LinkedList<>();
queue.offer("first"); queue.offer("second"); queue.offer("third");
queue.poll()   // "first" — removes head
queue.peek()   // "second" — view head

// PriorityQueue — always removes the smallest element first
PriorityQueue<Integer> pq = new PriorityQueue<>();
pq.offer(5); pq.offer(1); pq.offer(3);
pq.poll()   // 1 — smallest first (min-heap by default)

// Max-heap
PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Comparator.reverseOrder());
```

---

## Step 23 — Comparable & Comparator

> [05_collections/04_sorting.java](05_collections/04_sorting.java)

### `Comparable` — natural ordering (intrinsic to the class)

```java
class Student implements Comparable<Student> {
    String name;
    int grade;

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.grade, other.grade);  // ascending by grade
    }
}

List<Student> students = new ArrayList<>();
Collections.sort(students);   // uses compareTo
```

### `Comparator` — external, flexible ordering

```java
List<String> names = Arrays.asList("Charlie", "Alice", "Bob");

// Sort by length, then alphabetically
names.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));

// Lambda comparator
names.sort((a, b) -> a.length() - b.length());

// Reverse
names.sort(Comparator.reverseOrder());
```

---

**## Phase 6 — Exception Handling**

---

## Step 24 — try/catch/finally, throws & throw

> [06_exceptions/01_try_catch.java](06_exceptions/01_try_catch.java)

An **exception** is an event that disrupts normal program flow. Java's exception handling separates error-handling code from business logic.

### Exception Hierarchy

```
Throwable
├── Error (JVM-level, don't catch: OutOfMemoryError, StackOverflowError)
└── Exception
    ├── RuntimeException (unchecked — compiler doesn't force handling)
    │   ├── NullPointerException
    │   ├── ArrayIndexOutOfBoundsException
    │   ├── ClassCastException
    │   └── IllegalArgumentException
    └── IOException (checked — compiler forces try/catch or throws)
        └── FileNotFoundException
```

### try / catch / finally

```java
try {
    int result = 10 / 0;         // throws ArithmeticException
    String s = null;
    s.length();                  // would throw NullPointerException
} catch (ArithmeticException e) {
    System.out.println("Math error: " + e.getMessage());
} catch (NullPointerException e) {
    System.out.println("Null reference: " + e.getMessage());
} catch (Exception e) {          // catch-all (broad catch — use sparingly)
    System.out.println("Unexpected: " + e);
} finally {
    System.out.println("Always runs — cleanup here");  // even if exception thrown
}

// Multi-catch (Java 7+)
catch (IOException | SQLException e) { ... }
```

### try-with-resources (Java 7+)

Automatically closes resources that implement `AutoCloseable`:

```java
try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
    String line = reader.readLine();
}  // reader.close() called automatically — even if exception thrown
```

### `throws` and `throw`

```java
// throws — declares that a method might throw a checked exception (caller must handle)
public static int readFile(String path) throws IOException {
    // ...
}

// throw — manually throw an exception
public static void setAge(int age) {
    if (age < 0) throw new IllegalArgumentException("Age cannot be negative: " + age);
    this.age = age;
}
```

---

## Step 25 — Custom Exceptions

> [06_exceptions/02_custom_exceptions.java](06_exceptions/02_custom_exceptions.java)

Custom exceptions make your code more meaningful — domain-specific exceptions are easier to understand and handle than generic ones.

```java
// Checked custom exception — extend Exception
class InsufficientFundsException extends Exception {
    private double amount;

    InsufficientFundsException(double amount) {
        super("Insufficient funds. Needed: " + amount);
        this.amount = amount;
    }

    double getAmount() { return amount; }
}

// Unchecked custom exception — extend RuntimeException
class InvalidAgeException extends RuntimeException {
    InvalidAgeException(int age) {
        super("Invalid age: " + age + ". Must be between 0 and 150.");
    }
}

// Using them
class BankAccount {
    private double balance;

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) throw new InsufficientFundsException(amount - balance);
        balance -= amount;
    }
}
```

> Extend `RuntimeException` for programming errors (invalid input, illegal state). Extend `Exception` for recoverable conditions (file not found, network timeout) where callers should explicitly decide how to handle the failure.

---

**## Phase 7 — Generics**

---

## Step 26 — Generic Classes & Methods

> [07_generics/01_generics.java](07_generics/01_generics.java)

**Generics** allow classes and methods to work with any type while maintaining compile-time type safety. They eliminate casts and prevent `ClassCastException` at runtime.

```java
// Without generics — requires casting, error-prone
List list = new ArrayList();
list.add("hello");
String s = (String) list.get(0);   // manual cast — what if someone added an Integer?

// With generics — type-safe, no casts
List<String> list = new ArrayList<>();
list.add("hello");
String s = list.get(0);   // no cast needed — compiler guarantees it's a String
```

### Generic Class

```java
class Box<T> {       // T is the type parameter (convention: T, E, K, V, N)
    private T value;

    Box(T value) { this.value = value; }

    T get() { return value; }
    void set(T value) { this.value = value; }
}

Box<Integer> intBox = new Box<>(42);
Box<String> strBox  = new Box<>("hello");

intBox.get()   // 42 — type is Integer, no cast
strBox.get()   // "hello"
```

### Generic Method

```java
public static <T> T findFirst(List<T> list) {
    if (list.isEmpty()) return null;
    return list.get(0);
}

String first  = findFirst(List.of("a", "b"));   // T inferred as String
Integer num   = findFirst(List.of(1, 2, 3));    // T inferred as Integer
```

---

## Step 27 — Bounded Types & Wildcards

> [07_generics/02_wildcards.java](07_generics/02_wildcards.java)

### Bounded Type Parameters

Restrict which types can be used as the type parameter:

```java
// Upper bound — T must be Number or a subclass (Integer, Double, etc.)
public static <T extends Number> double sum(List<T> list) {
    double total = 0;
    for (T n : list) total += n.doubleValue();
    return total;
}

sum(List.of(1, 2, 3))        // works — Integer extends Number
sum(List.of(1.5, 2.5))       // works — Double extends Number
// sum(List.of("a", "b"))    // compile error — String doesn't extend Number
```

### Wildcards

```java
// ? extends T — read-only (upper-bounded wildcard — producer)
public static double sumList(List<? extends Number> list) {
    double total = 0;
    for (Number n : list) total += n.doubleValue();
    return total;
    // list.add(1.0);  // compile error — can't add to an extends wildcard
}

// ? super T — write-friendly (lower-bounded wildcard — consumer)
public static void addNumbers(List<? super Integer> list) {
    list.add(1); list.add(2);   // safe — list accepts Integer or wider
}
```

> **PECS rule: Producer Extends, Consumer Super.** If a collection produces (you read from it) → `? extends`. If it consumes (you write to it) → `? super`.

---

**## Phase 8 — Functional Programming**

---

## Step 28 — Lambda Expressions & Functional Interfaces

> [08_functional/01_lambda.java](08_functional/01_lambda.java)

> *"Functions as first-class citizens — Java 8's biggest shift."*

**Functional Interface** — an interface with exactly one abstract method (SAM — Single Abstract Method). Annotated with `@FunctionalInterface`.

**Lambda** — an anonymous function that implements a functional interface. Compact syntax, no boilerplate.

```java
// Before Java 8 — anonymous inner class
Runnable r = new Runnable() {
    @Override
    public void run() { System.out.println("Running"); }
};

// Java 8+ — lambda
Runnable r = () -> System.out.println("Running");
```

### Built-in Functional Interfaces

| Interface | Method | Takes | Returns | Use |
|-----------|--------|-------|---------|-----|
| `Runnable` | `run()` | nothing | void | Side effects |
| `Supplier<T>` | `get()` | nothing | T | Factory/lazy |
| `Consumer<T>` | `accept(T)` | T | void | Side effects on T |
| `Function<T,R>` | `apply(T)` | T | R | Transform |
| `Predicate<T>` | `test(T)` | T | boolean | Filter |
| `BiFunction<T,U,R>` | `apply(T,U)` | T, U | R | Two-arg transform |

```java
Predicate<Integer> isEven = n -> n % 2 == 0;
isEven.test(4)   // true
isEven.test(7)   // false

Function<String, Integer> strLen = s -> s.length();
strLen.apply("hello")  // 5

Consumer<String> print = s -> System.out.println(s);
Supplier<String> greet = () -> "Hello!";
```

---

## Step 29 — Stream API

> [08_functional/02_streams.java](08_functional/02_streams.java)

**Streams** process sequences of elements with a pipeline of operations. They are lazy — intermediate operations don't execute until a terminal operation triggers them.

```
Source → [intermediate operations...] → terminal operation
```

```java
import java.util.stream.*;

List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

// Pipeline: filter → map → collect
List<Integer> result = nums.stream()
    .filter(n -> n % 2 == 0)       // keep evens: [2,4,6,8,10]
    .map(n -> n * n)                // square each: [4,16,36,64,100]
    .collect(Collectors.toList()); // terminal: collect to List

// Other common operations
int sum = nums.stream().reduce(0, Integer::sum);              // 55
long count = nums.stream().filter(n -> n > 5).count();        // 5
Optional<Integer> max = nums.stream().max(Integer::compareTo); // 10
boolean allEven = nums.stream().allMatch(n -> n % 2 == 0);    // false
boolean anyEven = nums.stream().anyMatch(n -> n % 2 == 0);    // true
List<Integer> sorted = nums.stream().sorted().collect(toList());

// Collecting to different structures
Map<Boolean, List<Integer>> partitioned = nums.stream()
    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
// {true=[2,4,6,8,10], false=[1,3,5,7,9]}

Map<Integer, List<String>> grouped = words.stream()
    .collect(Collectors.groupingBy(String::length));
```

### Intermediate vs Terminal Operations

| Type | Examples | Notes |
|------|---------|-------|
| Intermediate (lazy) | `filter`, `map`, `sorted`, `distinct`, `limit`, `skip`, `flatMap` | Returns new Stream |
| Terminal (triggers execution) | `collect`, `count`, `sum`, `reduce`, `forEach`, `findFirst`, `anyMatch` | Produces result or side effect |

> Streams are **not reusable** — once a terminal operation is called, the stream is consumed. Create a new stream for each pipeline.

---

## Step 30 — Optional

> [08_functional/03_optional.java](08_functional/03_optional.java)

`Optional<T>` is a container that may or may not hold a value. It forces callers to handle the "absent" case explicitly, eliminating `NullPointerException` surprises.

```java
Optional<String> present = Optional.of("hello");
Optional<String> empty   = Optional.empty();
Optional<String> maybe   = Optional.ofNullable(null);   // empty if null

present.isPresent()              // true
empty.isPresent()                // false
present.get()                    // "hello" (throws if empty — use with isPresent check)
present.orElse("default")        // "hello"
empty.orElse("default")          // "default"
empty.orElseGet(() -> compute())  // lazy — only calls if empty
empty.orElseThrow(() -> new RuntimeException("Missing!"))

// Chaining (like map/filter for Optional)
Optional<Integer> length = present.map(String::length);   // Optional[5]
Optional<String>  upper  = present.filter(s -> s.length() > 3).map(String::toUpperCase);
```

> Use `Optional` as a return type for methods that may not produce a result. Do NOT use `Optional` as a field type or method parameter — only as a return type.

---

## Step 31 — Method References

> [08_functional/04_method_references.java](08_functional/04_method_references.java)

Method references are compact alternatives to lambdas that simply call an existing method.

```java
// Equivalent pairs:
list.forEach(s -> System.out.println(s));
list.forEach(System.out::println);         // instance method of an object

list.stream().map(s -> s.toUpperCase());
list.stream().map(String::toUpperCase);    // instance method of the type

list.stream().filter(s -> s.isEmpty());
list.stream().filter(String::isEmpty);     // instance method of the type

// Static method reference
list.stream().map(s -> Integer.parseInt(s));
list.stream().map(Integer::parseInt);

// Constructor reference
list.stream().map(s -> new StringBuilder(s));
list.stream().map(StringBuilder::new);
```

---

**## Phase 9 — Modern Java**

---

## Step 32 — Records (Java 16+)

> [09_modern_java/01_records.java](09_modern_java/01_records.java)

Records are immutable data classes with all boilerplate auto-generated by the compiler. Perfect for DTOs (Data Transfer Objects), value types, and any class that's "just data".

```java
// Generates: final fields, canonical constructor, accessors (x(), y()),
//            equals(), hashCode(), toString()
record Point(int x, int y) { }

record Person(String name, int age) {
    // Compact canonical constructor — add validation
    Person {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative");
        name = name.trim();   // normalize
    }

    // Custom method
    String greeting() { return "Hi, I'm " + name; }
}

Point p = new Point(3, 4);
p.x()           // 3  — accessor (not getX)
p.toString()    // "Point[x=3, y=4]"
p.equals(new Point(3, 4))  // true — structural equality
```

---

## Step 33 — Sealed Classes (Java 17+)

> [09_modern_java/02_sealed_classes.java](09_modern_java/02_sealed_classes.java)

Sealed classes restrict which classes can extend or implement them. Combined with pattern matching, they make exhaustive type hierarchies explicit and safe.

```java
sealed interface Shape permits Circle, Rectangle, Triangle { }

record Circle(double radius) implements Shape { }
record Rectangle(double width, double height) implements Shape { }
record Triangle(double base, double height) implements Shape { }

// Compiler knows these are ALL possible shapes
double area = switch (shape) {
    case Circle c    -> Math.PI * c.radius() * c.radius();
    case Rectangle r -> r.width() * r.height();
    case Triangle t  -> 0.5 * t.base() * t.height();
    // No default needed — compiler verifies exhaustiveness
};
```

---

## Step 34 — Pattern Matching & `instanceof` (Java 16+)

> [09_modern_java/03_pattern_matching.java](09_modern_java/03_pattern_matching.java)

Pattern matching simplifies the check-and-cast idiom — no more redundant explicit casts.

```java
// Old way — check then cast
if (obj instanceof String) {
    String s = (String) obj;   // redundant cast
    System.out.println(s.length());
}

// New way — pattern matching instanceof (Java 16+)
if (obj instanceof String s) {   // bind directly
    System.out.println(s.length());   // s is already typed as String
}

// With guards (Java 21+)
if (obj instanceof String s && s.length() > 5) {
    System.out.println("Long string: " + s);
}

// switch pattern matching (Java 21+)
String description = switch (obj) {
    case Integer i  -> "int: " + i;
    case String s   -> "string: " + s;
    case null       -> "null";
    default         -> "other: " + obj;
};
```

---

## Step 35 — `var` — Local Variable Type Inference (Java 10+)

> [09_modern_java/04_var.java](09_modern_java/04_var.java)

`var` lets the compiler infer the type of a local variable from its initializer. It's still statically typed — the type is fixed at compile time, just not written explicitly.

```java
var name = "Alice";                    // inferred: String
var numbers = new ArrayList<Integer>(); // inferred: ArrayList<Integer>
var map = new HashMap<String, List<Integer>>();  // saves typing

// Works in for loops
for (var entry : map.entrySet()) {    // entry: Map.Entry<String, List<Integer>>
    System.out.println(entry.getKey());
}

// var is NOT valid here:
// var x;              // no initializer — can't infer
// var x = null;       // null has no type
// class field: var x; // only local variables
```

> Use `var` when the type is obvious from the right-hand side. Avoid when it reduces clarity — `var result = process()` is less readable than `UserReport result = process()`.

---

## Step 36 — Text Blocks (Java 15+)

> [09_modern_java/05_text_blocks.java](09_modern_java/05_text_blocks.java)

Text blocks are multi-line string literals that preserve formatting without escape characters.

```java
// Old way
String json = "{\n" +
    "  \"name\": \"Alice\",\n" +
    "  \"age\": 30\n" +
    "}";

// Text block
String json = """
        {
          "name": "Alice",
          "age": 30
        }
        """;

// Common incidental whitespace (the leading spaces) is stripped automatically
// The closing """ determines the baseline indentation

String html = """
        <html>
            <body>
                <p>Hello</p>
            </body>
        </html>
        """;
```

---

**## Phase 10 — Multithreading & Concurrency**

---

## Step 37 — Threads & Runnable

> [10_threads/01_threads.java](10_threads/01_threads.java)

> *"Concurrency is about dealing with lots of things at once."*

Java supports multithreading natively — multiple threads can run concurrently within a single JVM process, each with its own Stack but sharing the Heap.

### Creating Threads

```java
// Option 1: extend Thread
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Running in: " + Thread.currentThread().getName());
    }
}
new MyThread().start();   // start() creates OS thread; run() on its own would NOT

// Option 2: implement Runnable (preferred — doesn't consume the one extends slot)
Runnable task = () -> System.out.println("Task in: " + Thread.currentThread().getName());
Thread t = new Thread(task);
t.start();

// Option 3: virtual threads (Java 21+ — lightweight, not OS threads)
Thread.ofVirtual().start(() -> System.out.println("Virtual thread"));
```

### Thread Lifecycle

```
NEW → RUNNABLE → RUNNING → (BLOCKED/WAITING/TIMED_WAITING) → TERMINATED
```

```java
Thread t = new Thread(() -> {
    try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
});
t.start();
t.join();   // waits for t to finish before continuing
```

---

## Step 38 — `synchronized`, `volatile` & Atomic

> [10_threads/02_synchronization.java](10_threads/02_synchronization.java)

**Race condition** — two threads read/modify shared data simultaneously → unpredictable results. Java provides mechanisms to protect shared state.

### `synchronized`

```java
class Counter {
    private int count = 0;

    // synchronized method — only one thread can call this at a time
    public synchronized void increment() { count++; }
    public synchronized int getCount() { return count; }
}

// synchronized block — finer-grained lock
public void increment() {
    synchronized (this) {
        count++;
    }
}
```

### `volatile`

Guarantees visibility — a write to a `volatile` variable is immediately visible to all threads. Does NOT guarantee atomicity for compound operations (`count++` is still a race condition even with `volatile`).

```java
volatile boolean running = true;   // changes visible across threads immediately

// Thread 1:
running = false;   // visible to Thread 2 immediately

// Thread 2:
while (running) { doWork(); }  // sees the updated value without stale cache
```

### Atomic Classes

`java.util.concurrent.atomic` provides lock-free thread-safe operations:

```java
import java.util.concurrent.atomic.AtomicInteger;

AtomicInteger counter = new AtomicInteger(0);
counter.incrementAndGet()    // thread-safe increment — no synchronized needed
counter.getAndAdd(5)
counter.compareAndSet(5, 10) // atomically set to 10 if current value is 5
```

---

## Step 39 — Executor Framework & CompletableFuture

> [10_threads/03_executor.java](10_threads/03_executor.java)

Creating threads manually is expensive and hard to manage. The **Executor Framework** manages thread lifecycle, pooling, and task scheduling.

### ExecutorService & Thread Pools

```java
import java.util.concurrent.*;

// Fixed pool — always keeps N threads ready
ExecutorService pool = Executors.newFixedThreadPool(4);

// Submit a Runnable (fire and forget)
pool.execute(() -> System.out.println("Task 1"));

// Submit a Callable (returns a result)
Future<Integer> future = pool.submit(() -> {
    Thread.sleep(1000);
    return 42;
});

int result = future.get();   // blocks until task completes — returns 42
pool.shutdown();             // gracefully stop accepting new tasks
pool.awaitTermination(10, TimeUnit.SECONDS);
```

### CompletableFuture (Java 8+) — Async Pipelines

```java
CompletableFuture<String> cf = CompletableFuture
    .supplyAsync(() -> fetchUser(id))           // runs on ForkJoinPool
    .thenApply(user -> user.getName())          // transform result
    .thenApply(String::toUpperCase)             // chain transforms
    .exceptionally(ex -> "UNKNOWN");            // handle errors

String name = cf.get();   // block for result (or use thenAccept for non-blocking)

// Combine two futures
CompletableFuture<String> combined = CompletableFuture
    .allOf(future1, future2)
    .thenApply(v -> future1.join() + future2.join());
```

> Use `CompletableFuture` for I/O-bound work where you need to compose multiple async steps. For CPU-bound parallel work, use `ForkJoinPool` or parallel streams (`list.parallelStream()`).

---

## Deep Dive — Java Internals

### Memory Model: Stack vs Heap in Java

| | Stack | Heap |
|--|-------|------|
| Stores | Local variables, method calls, primitives | All objects (`new`) |
| Lifetime | Frame lives for the duration of the method call | GC-managed |
| Thread | Each thread has its own Stack | Shared across all threads |
| Size | Small, fixed | Large, dynamic |
| Speed | Faster (LIFO access) | Slower (GC overhead) |

### Garbage Collection (brief)

Java manages memory automatically — you allocate with `new`, the GC reclaims when no references remain.

- **Young Generation** — short-lived objects; collected frequently (Minor GC)
- **Old Generation** — long-lived objects; collected less often (Major/Full GC)
- **G1 GC** — default since Java 9; balances throughput vs pause time
- **ZGC / Shenandoah** — low-latency GCs; pause times < 1ms (Java 11+/15+)

> You don't need to call `System.gc()` — the JVM knows better. Avoid creating unnecessary objects in hot paths. Use object pools for expensive resources (DB connections, threads).

### String Interning & String Pool

The String Pool (part of the Heap since Java 7) is a cache of string literals. When you write `"hello"`, the JVM checks if this string is already in the pool. If yes, it reuses the same object.

```java
String a = "hello";       // goes to pool
String b = "hello";       // reuses pool object — a == b is true
String c = new String("hello");  // forces new Heap object — a == c is false
String d = c.intern();    // puts c into pool (or returns existing) — a == d is true
```

---

*Happy coding — build something real at every phase.*
