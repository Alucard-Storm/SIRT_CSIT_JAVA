# Experiment 01 — Input/Output & Basic Operators

**Subject:** Java Programming Lab  
**Location:** RGPV, Bhopal  

---

## 1. Aim
To write a program that accepts two numbers from the user and prints their sum.

## 2. Theory
Input and output in Java console programs are managed via the standard system streams:
- `System.out` is an instance of `PrintStream` used for displaying output.
- `System.in` is an standard input stream used to read raw bytes from the keyboard.

To facilitate formatted reading, Java provides the **`Scanner`** class inside the `java.util` package. The `Scanner` class parses primitive types and strings using regular expressions. 

Key methods of the `Scanner` class include:
- `nextInt()`: Scans the next token of the input as an `int`.
- `close()`: Closes the scanner to free resources.

```java
import java.util.Scanner;
Scanner sc = new Scanner(System.in);
int num = sc.nextInt();
```

---

## 3. Implementation Code

```java
// Write a program that accepts two numbers from the user and print their sum

import java.util.Scanner;

public class exp1 {
    public static void main(String[] args) {
        // Create a Scanner object to read input
        Scanner Sc = new Scanner(System.in);

        // take user input for two integers
        System.out.print("Enter the value of A: ");
        int num1 = Sc.nextInt();
        System.out.print("Enter the value of B: ");
        int num2 = Sc.nextInt();

        // print the sum of two integers
        System.out.println("A + B = " + (num1 + num2));
        
        // close the scanner
        Sc.close();
    }
}
```

---

## 4. Expected Output

```text
Enter the value of A: 15
Enter the value of B: 25
A + B = 40
```

---

## 5. Viva / Discussion Questions
1. **What is the purpose of the `Scanner` class?**  
   It is used to obtain user input of primitive types like integers, doubles, and strings from standard input (`System.in`).
2. **Why is it recommended to close the `Scanner` object?**  
   To prevent resource leaks by releasing the underlying system resources associated with the stream.
3. **What is the difference between `print()` and `println()` methods?**  
   `println()` appends a newline character to the end of the output, shifting the cursor to the next line, whereas `print()` leaves the cursor on the same line.
4. **What exception is thrown if the user inputs a non-integer when calling `nextInt()`?**  
   It throws `java.util.InputMismatchException`.
5. **How does standard input stream differ from standard output stream in Java?**  
   `System.in` is an `InputStream` (used for reading bytes), while `System.out` is a `PrintStream` (used for printing representations of data).

---

[Back to Main Index](../README.md)
