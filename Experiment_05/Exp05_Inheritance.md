# Experiment 05 — Inheritance

**Subject:** Java Programming Lab  
**Location:** RGPV, Bhopal  

---

## 1. Aim
To write a program to display the details of students using the concept of inheritance.

## 2. Theory
**Inheritance** is an important pillar of Object-Oriented Programming (OOP) that allows a new class (subclass/child class) to inherit features (fields and methods) from an existing class (superclass/parent class). 

Key features of Inheritance:
- **`extends` keyword:** Used to implement inheritance in Java.
- **IS-A relationship:** Represents parent-child relationships (e.g., `StudentDetails` is a `Student`).
- **Code Reusability:** Subclasses inherit fields and methods of parent classes, reducing code duplication.
- **Single Inheritance:** Java supports single inheritance with classes, meaning a class can extend only one superclass directly.

---

## 3. Implementation Code

```java
// Write a program to show the detail of students using concept of inheritance

import java.util.Scanner;

class Student {
    String name, roll_number, branch;
    int age;

    // Display Student details
    void display()
    {
        System.out.println("Student name is "+name);
        System.out.println("Student age is "+age);
        System.out.println("Student Roll Number is "+roll_number);
        System.out.println("Student Branch is "+branch);
    }
}

class StudentDetails extends Student // StudentDetails inherits class Student
{
    Scanner sc = new Scanner(System.in);

    // Input Student details
    void input()
    {
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.print("Enter age: ");
        age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Roll Number: ");
        roll_number = sc.nextLine();
        System.out.print("Enter Branch: ");
        branch = sc.nextLine();
        sc.close();
    }
    
}

public class exp5 {
    public static void main(String[] args) {
        StudentDetails sd = new StudentDetails();
        sd.input();
        sd.display();
    }
}
```

---

## 4. Expected Output

```text
Enter name: Amit Patel
Enter age: 21
Enter Roll Number: 0101IT221034
Enter Branch: IT
Student name is Amit Patel
Student age is 21
Student Roll Number is 0101IT221034
Student Branch is IT
```

---

## 5. Viva / Discussion Questions
1. **What is inheritance in Java?**  
   It is a mechanism by which one class acquires the properties (fields) and behaviors (methods) of another class.
2. **Which keyword is used to implement inheritance in Java?**  
   The `extends` keyword is used.
3. **Why does Java not support multiple inheritance with classes?**  
   To avoid the **Diamond Problem** (compiler ambiguity when two parent classes define a method with the same signature).
4. **What is the default superclass of all classes in Java?**  
   The `java.lang.Object` class.
5. **What is the difference between `super` and `this` keywords?**  
   `this` references the current class instance, whereas `super` refers to the immediate parent class instance.

---

[Back to Main Index](../README.md)
