# Experiment 04 — Constructor Overloading | Notes

---

## What is a Constructor?

Think of a class constructor like a **factory setup routine**:
- When you buy a **new car**, it is initialized on the assembly line.
- Some cars are initialized with a **standard package** (default color, engine size, etc.).
- Other cars are initialized with **custom parameters** (custom color, sunroof, leather seats).
- The constructor is the setup routine that sets these initial parameters at the moment the object is created.

---

## Constructor vs. Method

```text
Constructor:
exp4(double l, double w, double h) { ... }  // Same name as class, NO return type

Method:
double volume() { ... }                     // Has return type (double), arbitrary name
```

---

## Constructor Chaining with `this()`

We can invoke one constructor from another constructor in the same class using the `this()` keyword. This is known as **constructor chaining** and helps avoid code duplication.

```java
public class exp4 {
    double length, width, height;

    // 3-parameter constructor
    exp4(double l, double w, double h) {
        this.length = l;
        this.width = w;
        this.height = h;
    }

    // 2-parameter constructor chaining to 3-parameter constructor
    exp4(double l, double w) {
        this(l, w, 1.0);  // Calls the 3-parameter constructor
    }
}
```

> [!NOTE]
> The call to `this()` (or `super()`) must be the **very first statement** inside the constructor body.

---

## Quick Reference Table

| Aspect | Constructor | Method |
|--------|-------------|--------|
| **Name** | Must match Class Name | Any valid identifier |
| **Return Type** | None (not even `void`) | Must declare return type (or `void`) |
| **Invocation** | Called implicitly using `new` | Called explicitly on objects/classes |
| **Inherited?** | No | Yes |
| **Compiler behavior** | Compiler provides a default constructor if none is written | Compiler does not provide any default methods |
