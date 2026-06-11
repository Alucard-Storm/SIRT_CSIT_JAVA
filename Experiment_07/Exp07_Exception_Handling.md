# Experiment 07 — Exception Handling

**Subject:** Java Programming Lab  
**Location:** RGPV, Bhopal  

---

## 1. Aim
To write a program to demonstrate exception handling in case of a division by zero error.

## 2. Theory
An **Exception** is an unwanted or unexpected event that occurs during the execution of a program (at runtime) and disrupts the normal flow of instructions.

Java provides a structured architecture to handle exceptions:
- **`try` block:** Encloses the code that might generate/throw an exception.
- **`catch` block:** Contains the handler code to execute if an exception of a matching type is thrown within the try block.
- **`ArithmeticException`:** A subclass of `RuntimeException` thrown when an exceptional arithmetic condition has occurred (e.g., division by zero).

By catching exceptions, a program can print a meaningful error message and continue running instead of crashing abruptly.

---

## 3. Implementation Code

```java
// Write a program to demonstrate exception handling in case of division by zero

public class exp7 {
    public static void main(String[] args) {

        // Division by zero example
        int a = 10;
        int b = 0;

        // Exception handling
        try {
            int result = a / b; // This will throw ArithmeticException
            System.out.println("Result: " + result); // This line will not be executed
        } catch (ArithmeticException e) { // Catching the exception
            System.out.println("Error: Division by zero is not allowed."); // Handling the exception
        }
    }
}
```

---

## 4. Expected Output

```text
Error: Division by zero is not allowed.
```

---

## 5. Viva / Discussion Questions
1. **What is an exception in Java?**  
   It is an event that occurs during program execution and disrupts the normal flow of instructions.
2. **What is the difference between `Error` and `Exception` in Java?**  
   An `Error` indicates serious problems that a reasonable application should not try to catch (e.g., `OutOfMemoryError`), while an `Exception` represents conditions that a program should try to catch and handle.
3. **What is the difference between Checked and Unchecked exceptions?**  
   Checked exceptions are verified at compile-time (e.g., `IOException`), whereas unchecked exceptions occur at runtime (e.g., `NullPointerException`, `ArithmeticException`).
4. **Can we have multiple `catch` blocks for a single `try` block?**  
   Yes, a single `try` block can be followed by multiple `catch` blocks to handle different types of exceptions, ordered from subclass to superclass.
5. **What is the purpose of the `finally` block?**  
   The `finally` block always executes whether an exception is handled or not, making it ideal for clean-up operations like closing streams or database connections.

---

[Back to Main Index](../README.md)
