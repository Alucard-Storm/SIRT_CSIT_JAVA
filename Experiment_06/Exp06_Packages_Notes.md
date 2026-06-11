# Experiment 06 — Packages | Notes

---

## What is a Package?

Think of packages like a **library layout**:
- If all books in a library were dumped in a single pile, finding a specific book would be nearly impossible.
- A library organises books by **Genre** (Science, History, Fiction) and **Author**.
- In Java, classes are organized into packages (e.g., `java.util`, `java.io`, `pack`).
- A class in `pack` corresponds to a physical file located inside a folder named `pack/`.

---

## Compiling and Running Packages

Because package structure depends on matching folder directories, compile and execute files with the following commands:

### Compilation Command:
```bash
javac -d . exp6_1.java exp6_2.java
```
- The `-d` flag tells the compiler where to place the generated `.class` files.
- The `.` (dot) stands for the current working directory. The compiler will automatically create a folder named `pack` and place `exp6_1.class` and `exp6_2.class` inside it.

### Main File Compilation and Execution:
```bash
javac exp6.java
java exp6
```

---

## Built-in Packages in Java

Java provides rich pre-configured libraries grouped in packages:
- `java.lang`: Core language support (implicitly imported automatically, contains `String`, `Math`, `System`).
- `java.util`: Utility classes (collections, `Scanner`, `Date`).
- `java.io`: Input and output streams for file reading/writing.
- `java.net`: Networking utilities (sockets, URLs).
- `javax.swing`: Graphical User Interface (GUI) widgets.

---

## Access Control Matrix

| Access Modifier | Within Class | Within Package | Outside Package by Subclass Only | Outside Package |
|-----------------|--------------|----------------|----------------------------------|-----------------|
| `private` | Yes | No | No | No |
| **default** (none) | Yes | Yes | No | No |
| `protected` | Yes | Yes | Yes | No |
| `public` | Yes | Yes | Yes | Yes |
