package com.mycompany.csc229_211review_lab02hw;

import java.util.Scanner;

/**
 * Simple driver to create a Student, read GPA from user, and print.
 */
public class DriverClass {

    public static void main(String[] args) {
        //Fixing Student constructor and class

        // Create a student with name + age
        Student std1 = new Student("James", 20);

        //Set the GPA using Scanner and user input, then print
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter GPA for " + std1.getName() + ": ");
            // read a double from console
            double gpaInput = sc.nextDouble();
            std1.setGpa(gpaInput);
        } catch (Exception e) {
            // basic handling if user types something invalid
            System.out.println("Invalid input. Setting default GPA = 0.0");
            std1.setGpa(0.0);
        }


        // Print the student
        System.out.println(std1);

        // ToDo 9: Comments added above explain each step.
        // ToDo 10: Commit and push your branch, then open a Pull Request on GitHub.
    }
}
