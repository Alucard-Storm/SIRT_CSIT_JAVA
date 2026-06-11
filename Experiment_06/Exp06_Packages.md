# Experiment 06 — Packages

**Subject:** Java Programming Lab  
**Location:** RGPV, Bhopal  

---

## 1. Aim
To write a program to demonstrate the concept of user-defined packages in Java.

## 2. Theory
A **Package** in Java is a mechanism used to group related classes, interfaces, and sub-packages together. It is equivalent to folders or directories on a computer.

Benefits of using Packages:
- **Naming Conflicts:** Prevents name clashes (e.g., two classes can have the name `Employee` if they belong to different packages).
- **Access Protection:** Controls access permissions for classes and members using package-level access specifiers.
- **Modularity:** Makes software components easier to locate and reuse.

To create a package, use the `package` keyword at the very beginning of the source file. To use a class from a package, use the `import` keyword.

```java
// Defining a package
package pack;

// Importing a package
import pack.*;
```

---

## 3. Implementation Code

This experiment contains three source files: two files inside the package directory `pack/` and one main execution file.

### File 1: `exp6_1.java` (Saved inside `pack/` directory)
```java
package pack;
public class exp6_1 {
    // Method to display a message
    public void display() {
        System.out.println("Hello from package 1!");
    }
}
```

### File 2: `exp6_2.java` (Saved inside `pack/` directory)
```java
package pack;
public class exp6_2 {
    // Method to display a message
    public void display() {
        System.out.println("Hello from package 2!");
    }
}
```

### File 3: `exp6.java` (Saved in parent directory)
```java
// Write a program to demonstrate package concept

import pack.*; // Importing the class from the package

public class exp6 {
    public static void main(String[] args) {
        // Creating object of the first class from the package
        exp6_1 obj = new exp6_1();
        obj.display();

        // Creating object of the second class from the package
        exp6_2 obj2 = new exp6_2();
        obj2.display();
    }
}
```

---

## 4. Expected Output

```text
Hello from package 1!
Hello from package 2!
```

---

## 5. Viva / Discussion Questions
1. **What is a package in Java?**  
   It is a container that groups related classes, interfaces, and sub-packages together under a unified namespace.
2. **How does the directory structure relate to packages in Java?**  
   The package name must match the directory hierarchy (e.g., class in package `pack` must reside in the directory named `pack/`).
3. **How do you compile a Java file and automatically create its package directory?**  
   Using the command `javac -d . FileName.java`, where `-d` specifies the destination directory and `.` indicates the current directory.
4. **What is the difference between `import pack.*` and `import pack.ClassName`?**  
   `import pack.*` imports all public classes and interfaces within the package, whereas `import pack.ClassName` imports only that specific class.
5. **What access modifier allows a member to be accessed only within its own package?**  
   The **default** (package-private) access modifier (when no access modifier is specified).

---

[Back to Main Index](../README.md)
