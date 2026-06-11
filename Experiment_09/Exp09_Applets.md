# Experiment 09 — Applets in Java

**Subject:** Java Programming Lab  
**Location:** RGPV, Bhopal  

---

## 1. Aim
To write a program to display "Hello World" in a web browser using a Java Applet.

## 2. Theory
An **Applet** is a special type of Java program that is embedded in a webpage to generate dynamic content. It runs inside a web browser and works on the client-side.

Key features of Applets:
- All applets must extend the **`java.applet.Applet`** class.
- They do not use a `main()` method. Instead, execution is controlled by browser plugins via lifecycle methods.
- The **`paint(Graphics g)`** method inside the `java.awt` package is called whenever the applet needs to redraw itself. The `Graphics` object provides methods to draw text, lines, and shapes.

> [!WARNING]
> Applets are a legacy Java technology. The Applet API was deprecated in Java 9 (2017) and completely removed in Java 11 (2018) due to security concerns and lack of browser support. They are included in academic syllabi for historical and educational context.

---

## 3. Implementation Code

This experiment requires two source files: a Java source code file and an HTML file to embed the compiled applet class.

### File 1: `exp9.java`
```java
// Write a program to display "Hello World" in web browser using applet

import java.applet.Applet;
import java.awt.Graphics;

public class exp9 extends Applet {
    public void paint(Graphics g) {
        g.drawString("Hello, World!", 20, 20);
    }
}
```

### File 2: `exp9.html`
```html
<!DOCTYPE html>
<html>
<head>
    <title>exp9 Applet</title>
</head>
<body>
    <applet code="exp9.class" width="300" height="100">
        This browser does not support Java applets. 
    </applet>
</body>
</html>
```

---

## 4. Expected Output

When compiled and opened using the legacy command-line tool `appletviewer exp9.html` (or in a compatible browser):

```text
┌──────────────────────────────────────────┐
│ Applet Viewer: exp9.class                │
├──────────────────────────────────────────┤
│                                          │
│  Hello, World!                           │
│                                          │
└──────────────────────────────────────────┘
```

---

## 5. Viva / Discussion Questions
1. **What is a Java Applet?**  
   It is a small, dynamic Java program designed to be embedded within an HTML page and executed inside a client web browser.
2. **Which package contains the `Applet` class and the `Graphics` class?**  
   `Applet` is in `java.applet.Applet`, and `Graphics` is in `java.awt.Graphics`.
3. **What is the entry point of an Applet?**  
   The browser calls the `init()` method to initialize the applet, followed by `start()`. There is no `main()` method.
4. **How do you execute a Java Applet from the command line?**  
   By compiling it (`javac exp9.java`) and then running it with the applet viewer command: `appletviewer exp9.html`.
5. **Why were Java Applets deprecated and removed from Java?**  
   Due to significant security vulnerabilities, heavy dependency on browser plugins that modern browsers stopped supporting, and the rise of native web standards like HTML5/CSS/JavaScript.

---

[Back to Main Index](../README.md)
