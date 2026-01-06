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