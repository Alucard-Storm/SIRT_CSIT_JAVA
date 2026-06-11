# Experiment 04 — Constructor Overloading

**Subject:** Java Programming Lab  
**Location:** RGPV, Bhopal  

---

## 1. Aim
To write a program to demonstrate constructor overloading for calculating the volume of a box.

## 2. Theory
A **Constructor** in Java is a special block of code similar to a method that is called when an instance of an object is created.
Key characteristics of a constructor:
- It must have the exact same name as the class.
- It must not have an explicit return type (not even `void`).
- It is invoked implicitly when we create an object using the `new` keyword.

**Constructor Overloading** is the technique of having more than one constructor in a class, each having a different parameter list. This allows objects to be initialized in different ways depending on the arguments supplied.

---

## 3. Implementation Code

```java
// Write a program to demonstrate overloaded constructor for calculating box volume

public class exp4 {
    double length;
    double width;
    double height;

    // Overloaded constructor with three parameters
    exp4(double l, double w, double h) {
        length = l;
        width = w;
        height = h;
    }

    // Overloaded constructor with two parameters
    exp4(double l, double w) {
        length = l;
        width = w;
        height = 1.0; // Default height
    }

    // Method to calculate volume
    double volume() {
        return length * width * height;
    }

    public static void main(String[] args) {
        // Using overloaded constructor with three parameters
        exp4 box1 = new exp4(10.0, 5.0, 2.0);
        // Using overloaded constructor with two parameters
        exp4 box2 = new exp4(8.0, 4.0);

        // Calculate and print volumes
        System.out.println("Volume of Box 1: " + box1.volume());
        System.out.println("Volume of Box 2: " + box2.volume());
    }
}
```

---

## 4. Expected Output

```text
Volume of Box 1: 100.0
Volume of Box 2: 32.0
```

---

## 5. Viva / Discussion Questions
1. **What is a constructor in Java?**  
   It is a special block of code used to initialize a newly created object.
2. **How does a constructor differ from a method?**  
   A constructor has no return type and must have the same name as the class, whereas a method must have a return type (or `void`) and can have any name.
3. **What is constructor overloading?**  
   It is the defining of multiple constructors in the same class with different parameter lists.
4. **Does compiler write a default constructor if we define our own parameterized constructor?**  
   No, if we write any constructor, the compiler does not generate the default no-argument constructor automatically.
5. **Can a constructor be declared as `final` or `static`?**  
   No, a constructor cannot be `final`, `static`, or `abstract` because it is not inherited and belongs to object initialization.

---

[Back to Main Index](../README.md)
