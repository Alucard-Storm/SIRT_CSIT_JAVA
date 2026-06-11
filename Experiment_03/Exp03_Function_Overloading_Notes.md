# Experiment 03 — Function Overloading | Notes

---

## What is Function Overloading?

Think of a **smart washing machine**:
- It has one button named `start()`.
- If you load it with **delicate clothes** (`start(Delicates)`), it runs a gentle cycle.
- If you load it with **heavy blankets** (`start(Blankets, HighSpin)`), it runs a heavy-duty cycle with a high spin rate.
- The name of the action is the same (`start`), but what happens depends entirely on what you load into the machine (parameters).

---

## Overload Resolution (Early Binding)

The compiler looks at the method call:
```java
average(10, 20);      // Two integer arguments
```
It looks at the definitions:
1. `average(int a, int b)`
2. `average(int a, int b, int c)`

It matches the first one because it has exactly two parameters. This binding happens during compilation, making the process highly efficient.

---

## Parameter Difference Rules

To overload successfully, the parameters MUST differ in one of the following ways:

```java
void display(int a) {}
void display(String b) {}         // Different Data Type
void display(int a, String b) {}  // Different Number of Parameters
void display(String b, int a) {}  // Different Order of Parameters
```

---

## Automatic Type Promotion

If the compiler does not find an exact match for parameters, it performs automatic type promotion:
```text
byte ──> short ──┐
                 ├──> int ──> long ──> float ──> double
         char  ──┘
```

For instance, calling `average(10, 20)` could match `average(double a, double b)` if no integer-based signature exists.
