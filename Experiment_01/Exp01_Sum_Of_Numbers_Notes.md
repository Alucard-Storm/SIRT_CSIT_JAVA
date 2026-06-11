# Experiment 01 — Input/Output & Basic Operators | Notes

---

## What is standard Input/Output in Java?

Think of a Java application as a **vending machine**:
- **Standard Input (`System.in`)** = the coin slot where you insert physical items (bytes).
- **Scanner** = the coin validator that converts raw physical coins (bytes) into valid dollar values (types like `int`, `double`, etc.).
- **Standard Output (`System.out`)** = the dispensing tray and screen showing messages/products.

---

## The Scanner Class

The `Scanner` class makes reading inputs from the user extremely simple. It scans the input streams and breaks them down using delimiters (like whitespace).

### Key Scanner Methods:
```java
Scanner sc = new Scanner(System.in);

int age = sc.nextInt();           // Reads integer values
double salary = sc.nextDouble();   // Reads decimal values
String word = sc.next();          // Reads the next single word
String line = sc.nextLine();      // Reads the entire line of text
```

> [!IMPORTANT]
> When calling `sc.nextInt()` followed by `sc.nextLine()`, the `nextInt()` method leaves a newline character `\n` in the input buffer. You should consume it by calling `sc.nextLine()` once before reading the actual string.

---

## Close Operation

Closing scanner objects is critical because they hold open system resources (file streams, socket handles, console handles):
```java
sc.close();
```

---

## Quick Reference Table

| Stream / Class | Type | Purpose |
|----------------|------|---------|
| `System.in` | `InputStream` | Reads bytes from keyboard |
| `System.out` | `PrintStream` | Prints character representations to screen |
| `System.err` | `PrintStream` | Used for printing error outputs |
| `Scanner` | `java.util.Scanner` | Parsers bytes into typed data values |
