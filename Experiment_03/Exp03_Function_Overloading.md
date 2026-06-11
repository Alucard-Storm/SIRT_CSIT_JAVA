# Experiment 03 — Function Overloading

**Subject:** Java Programming Lab  
**Location:** RGPV, Bhopal  

---

## 1. Aim
To write a program to demonstrate function (method) overloading for calculating the average of numbers.

## 2. Theory
**Method Overloading** is a feature in Java that allows a class to have more than one method having the same name, if their parameter lists are different. It is an implementation of **Compile-time (Static) Polymorphism**.

Java overloading rules:
- Overloaded methods must differ in either:
  1. The number of parameters.
  2. The data types of parameters.
  3. The order of parameters.
- **Note:** Overloaded methods *cannot* be distinguished solely by their return types. If two methods have the same name and parameter list but different return types, it will result in a compilation error.

---

## 3. Implementation Code

```java
// Write a program to demonstrate function overloading for calculating of average

public class exp3 {
    // Function to calculate average of two integers
    static double average(int a, int b) {
        return (a + b) / 2.0;
    }

    // Function to calculate average of three integers
    static double average(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    public static void main(String[] args) {
        int num1 = 10, num2 = 20, num3 = 30;

        // Calculate and print average of two numbers
        double avgTwo = average(num1, num2);
        System.out.println("Average of " + num1 + " and " + num2 + " is: " + avgTwo);

        // Calculate and print average of three numbers
        double avgThree = average(num1, num2, num3);
        System.out.println("Average of " + num1 + ", " + num2 + " and " + num3 + " is: " + avgThree);
    }
}
```

---

## 4. Expected Output

```text
Average of 10 and 20 is: 15.0
Average of 10, 20 and 30 is: 20.0
```

---

## 5. Viva / Discussion Questions
1. **What is method overloading?**  
   It is a feature that allows a class to have multiple methods with the same name, provided they have different parameter structures.
2. **Why does changing return type alone not overload a method?**  
   The compiler cannot determine which method to call if the names and arguments are identical; the return value is only evaluated after execution starts.
3. **Is method overloading resolved at compile-time or run-time?**  
   It is resolved at compile-time (hence called static binding or early binding).
4. **Can we overload the `main` method in Java?**  
   Yes, we can write multiple `main` methods, but the JVM will only execute the standard signature `public static void main(String[] args)` by default.
5. **How does type promotion work in overloading?**  
   If no exact match is found, the compiler promotes the argument type to a wider compatible type (e.g., `int` promoted to `double`) and tries to locate a matching method.

---

[Back to Main Index](../README.md)
