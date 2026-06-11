# Experiment 02 — Method Prototyping

**Subject:** Java Programming Lab  
**Location:** RGPV, Bhopal  

---

## 1. Aim
To write a program to calculate the addition of two numbers using prototyping of a method.

## 2. Theory
In Java, a method is a collection of statements that are grouped together to perform an operation.
- **Method Prototyping / Declaration:** Refers to defining the method's signature which includes its access specifier, return type, name, and parameter list.
- **Static Methods:** Java uses the `static` keyword to indicate that a method belongs to the class itself rather than to instances of the class. A static method can be called directly without creating an object of the class.

```java
// Method declaration structure
modifier returnType methodName(parameterList) {
    // method body
}
```

---

## 3. Implementation Code

```java
// Write a program to calculate addition of two numbers using prototyping of method

public class exp2 {
    // prototype of method
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;

        // call the method
        int sum = add(num1, num2);
        
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
    }
}
```

---

## 4. Expected Output

```text
The sum of 10 and 20 is: 30
```

---

## 5. Viva / Discussion Questions
1. **What is a method prototype in Java?**  
   It is the declaration of a method that specifies its name, return type, and arguments, telling the compiler how the method can be invoked.
2. **Why is the `add` method declared as `static` in this program?**  
   Since it is called from the static `main` method without creating an instance of the class `exp2`, it must also be declared static.
3. **What happens if you try to call a non-static method from a static method without creating an object?**  
   It results in a compilation error: *non-static method cannot be referenced from a static context*.
4. **What are the arguments called when defining a method versus when calling a method?**  
   They are called *formal parameters* in the method definition, and *actual arguments* in the method call.
5. **Can a method return multiple values in Java?**  
   No, a method can return only one value or object. To return multiple values, we must wrap them in an array or custom object.

---

[Back to Main Index](../README.md)
