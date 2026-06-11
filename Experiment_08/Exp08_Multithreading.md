# Experiment 08 — Multithreading

**Subject:** Java Programming Lab  
**Location:** RGPV, Bhopal  

---

## 1. Aim
To write a program to demonstrate multithreading in Java.

## 2. Theory
**Multithreading** is a Java feature that allows concurrent execution of two or more parts of a program to maximize CPU utilization. Each part of such a program is called a **Thread**. Threads are lightweight sub-processes within a process.

In Java, threads can be created in two ways:
1. By inheriting/extending the **`Thread`** class.
2. By implementing the **`Runnable`** interface.

This experiment uses the first method. When we extend the `Thread` class, we must override the `run()` method, which contains the entry point code for the new thread. To execute the thread, we invoke the `start()` method, which registers the thread with the JVM's scheduler and runs `run()` asynchronously.

---

## 3. Implementation Code

```java
// Write a program to demonstrate multithreading

public class exp8 {
    public static void main(String[] args) {

        // Creating a thread by extending Thread class
        MyThread thread1 = new MyThread("Thread 1");
        MyThread thread2 = new MyThread("Thread 2");

        // Starting the threads
        thread1.start();
        thread2.start();
    }
}

// Custom thread class extending Thread
class MyThread extends Thread {
    private String threadName;

    // Constructor for initializing thread name
    public MyThread(String name) {
        this.threadName = name;
    }

    // Overriding the run() method
    public void run() {
        // Thread has started execution
        System.out.println(threadName + " is running.");

        // Simulating some work
        for (int i = 0; i < 5; i++) {
            System.out.println(threadName + ": " + i);
        }

        // Thread has finished execution
        System.out.println(threadName + " has finished execution.");
    }
}
```

---

## 4. Expected Output

*Note: The output sequence can vary on each run because thread scheduling is non-deterministic and managed by the operating system.*

```text
Thread 1 is running.
Thread 2 is running.
Thread 1: 0
Thread 2: 0
Thread 1: 1
Thread 2: 1
Thread 1: 2
Thread 2: 2
Thread 1: 3
Thread 2: 3
Thread 1: 4
Thread 2: 4
Thread 1 has finished execution.
Thread 2 has finished execution.
```

---

## 5. Viva / Discussion Questions
1. **What is a thread in Java?**  
   A thread is a lightweight, independent path of execution within a program.
2. **What are the two ways to create a thread in Java?**  
   By extending the `java.lang.Thread` class or by implementing the `java.lang.Runnable` interface.
3. **What is the difference between calling `start()` and calling `run()` directly?**  
   Calling `start()` creates a new call stack and executes the thread concurrently, whereas calling `run()` directly executes it on the current main thread synchronously like a normal method call.
4. **What is thread scheduling?**  
   It is the OS/JVM mechanism that decides which thread gets to run on the processor at any given moment, often using preemptive or time-sliced scheduling.
5. **How can you pause a thread for a specific duration?**  
   By calling the static method `Thread.sleep(milliseconds)`, which throws a checked `InterruptedException`.

---

[Back to Main Index](../README.md)
