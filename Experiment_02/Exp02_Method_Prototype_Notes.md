# Experiment 02 — Method Prototyping | Notes

---

## Static vs. Instance Methods

Think of a class like a **blueprint for a house**:
- **Static methods** = utilities like a shared generator or water source on the street. You don't need to build or buy a house (create an instance) to use the street water source.
- **Instance methods** = appliances inside the house (like a microwave or TV). You must first build the house (instantiate the object) to use them.

---

## Anatomy of a Method Declaration

```text
public static int add(int a, int b)
  │      │     │   │      └─────── Parameter list (formal parameters)
  │      │     │   └────────────── Method Name
  │      │     └────────────────── Return Type (int, double, void, etc.)
  │      └──────────────────────── Modifier (static)
  └─────────────────────────────── Access Specifier (public, private, protected)
```

---

## Key Rules

- A method can return `void` if it does not return any value.
- When Java calls a method, it passes parameters **by value** (a copy of the variable is sent, not the actual variable pointer for primitives).
- Static methods can only reference static variables or call other static methods directly.

---

## Quick Reference Table

| Aspect | Static Method | Instance Method |
|--------|---------------|-----------------|
| **Keyword** | Must use `static` | No keyword needed |
| **Object Required?** | No | Yes (using `new` keyword) |
| **Memory Allocation** | Once when class is loaded | Each time an object is created |
| **Access context** | Can access only static members | Can access both static and instance members |
