# Experiment 10 — Swing GUI Applications

**Subject:** Java Programming Lab  
**Location:** RGPV, Bhopal  

---

## 1. Aim
To write a program to create a graphical user interface (GUI) application using the concepts of Java Swing.

## 2. Theory
**Java Swing** is a part of Java Foundation Classes (JFC) used to build lightweight window-based applications. It is built on top of the older Abstract Window Toolkit (AWT).

Key features of Swing:
- **Lightweight Components:** Written entirely in Java, giving them a platform-independent look and feel.
- **`JFrame`:** Represents the main window container of the application.
- **Event Handling:** Follows the delegation event model. When a user interacts with a component (like clicking a `JButton`), an event object is generated and dispatched to registered **`ActionListener`** handlers.
- **Absolute Positioning (Null Layout):** By setting layout to `null`, components can be explicitly positioned inside the container using `setBounds(x, y, width, height)`.

---

## 3. Implementation Code

```java
// Write a program to create an application using concept of swing

import javax.swing.*; // Importing Swing components
import java.awt.event.*; // Importing event handling classes

public class exp10 {
    public static void main(String[] args) {
        // Create a new JFrame
        JFrame frame = new JFrame("Experiment 10");
        frame.setSize(300, 250); // Set the size of the window
        frame.setLayout(null); // Set layout to null
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close operation

        JTextArea ta1 = new JTextArea("Enter First Number"); // Create a text area
        ta1.setBounds(50, 20, 200, 50); // Set text area position and size
        frame.getContentPane().add(ta1); // Add text area to the frame

        JTextArea ta2 = new JTextArea("Enter Second Number"); // Create another text area
        ta2.setBounds(50, 80, 200, 50); // Set text area position and size
        frame.getContentPane().add(ta2); // Add text area to the frame

        // Create a button
        JButton button = new JButton("Click here");
        button.setBounds(100, 140, 100, 30); // Set button position and size
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Action to be performed when button is clicked
                String num1 = ta1.getText(); // Get text from first text area
                String num2 = ta2.getText(); // Get text from second text area
                try { // try block to catch exceptions
                    int sum = Integer.parseInt(num1) + Integer.parseInt(num2); // Calculate the sum
                    JOptionPane.showMessageDialog(frame, "First Number: " + num1 + "\nSecond Number: " + num2 + "\nTheir Addition is " + sum); // Show message dialog with the numbers and their sum
                } catch (Exception exp) { // Catch any exception
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers."); // Show error message
                }
            }
        });

        // Add the button to the frame
        frame.getContentPane().add(button);
        frame.setVisible(true); // Make the frame visible
    }
}
```

---

## 4. Expected Output

When run, a GUI window of size 300x250 opens containing two text inputs and a button.

```text
  ┌─────────────────────────────────┐
  │  Experiment 10              _ X │
  ├─────────────────────────────────┤
  │   [ 12                        ] │
  │   [ 8                         ] │
  │                                 │
  │           [Click here]          │
  └─────────────────────────────────┘
```

Clicking the button triggers a popup message dialog:

```text
  ┌──────────────────────────────┐
  │ Message                  X   │
  ├──────────────────────────────┤
  │ First Number: 12             │
  │ Second Number: 8             │
  │ Their Addition is 20         │
  │                              │
  │             [ OK ]           │
  └──────────────────────────────┘
```

---

## 5. Viva / Discussion Questions
1. **What is Java Swing?**  
   It is a GUI widget toolkit that provides lightweight, platform-independent GUI components for Java applications.
2. **What is the difference between AWT and Swing?**  
   AWT components are heavyweight (platform-dependent peer components), whereas Swing components are lightweight (written entirely in Java and platform-independent).
3. **What is the purpose of `setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE)`?**  
   It ensures that the application terminates and exits the JVM process when the window frame is closed.
4. **How does the Null layout work?**  
   It disables the automatic layout managers, requiring developers to manually set positions and sizes for each component using coordinates (`setBounds`).
5. **What is an anonymous inner class in the context of event handling?**  
   It is an inline class declaration without a name that implements an interface (like `ActionListener`), used to define event listener callbacks concisely.

---

[Back to Main Index](../README.md)
