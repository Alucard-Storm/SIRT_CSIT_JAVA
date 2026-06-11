# Experiment 07 — Exception Handling | Notes

---

## What is Exception Handling?

Think of exception handling like a **car insurance policy**:
- **Normal Flow** = driving down the road safely.
- **Exception** = hitting a pothole or getting into a minor collision (runtime error).
- **Try Block** = driving inside a construction zone where hazards are likely.
- **Catch Block** = the roadside assistance/mechanic that repairs the car (resolves the error) so you can continue driving, rather than leaving your car abandoned on the highway (program crashing).

---

## The Exception Hierarchy

All exception and error classes in Java inherit from the **`Throwable`** class:

```text
                  ┌──────────────┐
                  │  Throwable   │
                  └──────┬───────┘
            ┌────────────┴────────────┐
            ▼                         ▼
      ┌───────────┐             ┌───────────┐
      │   Error   │             │ Exception │
      └───────────┘             └─────┬─────┘
                                ┌─────┴─────────────┐
                                ▼                   ▼
                         (Checked Exc.)     ┌───────────────┐
                          e.g. IOException  │RuntimeExcept. │
                                            └───────┬───────┘
                                                    ▼
                                             (Unchecked Exc.)
                                             ArithmeticException
```

- **Checked Exceptions:** Code will not compile unless you either handle them (with try-catch) or declare them (with `throws`).
- **Unchecked Exceptions:** Inherit from `RuntimeException`. They are not checked by the compiler and usually represent programming bugs.

---

## Catching Multiple Exceptions

You can handle multiple different types of errors under one try block:

```java
try {
    int arr[] = new int[5];
    arr[10] = 50 / 0; // Throws ArithmeticException first
} catch (ArithmeticException e) {
    System.out.println("Arithmetic error occurred.");
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("Array index is invalid.");
} catch (Exception e) {
    System.out.println("Some general exception occurred.");
}
```

> [!CAUTION]
> Always list subclasses (specific exceptions) before the general `Exception` class. Listing `Exception` first will catch all errors, making subsequent catch blocks unreachable and causing a compilation error.
