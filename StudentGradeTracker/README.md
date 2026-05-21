# TASK 1: Student Grade Tracker

## Repository Name
`CodeAlpha_StudentGradeTracker`

## Student Name
Ibrahim Salieu Kamara 🌍

---

# Table of Contents

1. Project Overview
2. Java Source Code
3. Conclusion

---

# Project Overview

The Student Grade Tracker is a Java console application developed to manage and analyze student grades. <br> 
The application allows users to enter student names and grades, calculate the class average, identify <br>
the highest and lowest grades, and display the students associated with those grades.

This project demonstrates the practical use of:
- Arrays
- Loops
- Methods
- User input handling
- String manipulation
- Conditional statements
- Data processing techniques

---

# Java Source Code

```java
import java.util.Scanner; 
// Imports Scanner so we can take input from keyboard

public class GradeTracker { 
// Creates a class named GradeTracker

    public static void main(String[] args) { 
    // Program starts running from here

        Scanner scanner = new Scanner(System.in); 
        // Creates scanner object for input

        System.out.print("Enter the student names separated by commas: "); 
        // Ask user to input names like Ibrahim,Musa,John

        String inputNames = scanner.nextLine(); 
        // Reads full line of names as one string

        String[] studentsFilter = inputNames.split(","); 
        // Splits names into array using comma

        for (int i = 0; i < studentsFilter.length; i++) { 
        // Loop through each name

            studentsFilter[i] = studentsFilter[i].trim(); 
            // Remove spaces before/after names

            studentsFilter[i] = 
                studentsFilter[i].substring(0, 1).toUpperCase() 
                + studentsFilter[i].substring(1).toLowerCase(); 
            // Capitalize first letter, make rest lowercase
        }

        int numStudents = studentsFilter.length; 
        // Number of students = size of array

        int[] grades = new int[numStudents]; 
        // Create array to store grades

        for (int i = 0; i < numStudents; i++) { 
        // Loop for each student

            System.out.print("Enter the grade for " + studentsFilter[i] + ": "); 
            // Ask grade for each specific student name

            grades[i] = scanner.nextInt(); 
            // Store grade in array at position i
        }

        double average = calculateAverage(grades); 
        // Call method to calculate average

        int highest = findHighest(grades); 
        // Call method to find highest grade

        int lowest = findLowest(grades); 
        // Call method to find lowest grade

        int highestIndex = 0; 
        // Store index of highest scorer

        int lowestIndex = 0; 
        // Store index of lowest scorer

        for (int i = 0; i < grades.length; i++) { 
        // Loop through grades to match scores to students

            if (grades[i] == highest) { 
                highestIndex = i; 
                // Save index where highest grade is found
            }

            if (grades[i] == lowest) { 
                lowestIndex = i; 
                // Save index where lowest grade is found
            }
        }

        System.out.println("\nResults:"); 
        // Print results header

        System.out.println("The Average Grade of class is: " + average); 
        // Display average grade

        System.out.println("The Highest Grade of class is: " + highest + " by " + studentsFilter[highestIndex]); 
        // Show highest grade + student name

        System.out.println("The Lowest Grade of class is: " + lowest + " by " + studentsFilter[lowestIndex]); 
        // Show lowest grade + student name

        scanner.close(); 
        // Close scanner as good programming practice

    }

    private static double calculateAverage(int[] grades) { 
    // Method to calculate average

        int sum = 0; 
        // Store total sum

        for (int grade : grades) { 
            sum += grade; 
            // Add each grade to sum
        }

        return (double) sum / grades.length; 
        // Return average
    }

    private static int findHighest(int[] grades) { 
    // Method to find highest grade

        int highest = grades[0]; 
        // Assume first value is highest

        for (int grade : grades) { 
            if (grade > highest) { 
                highest = grade; 
                // Update if bigger value found
            }
        }

        return highest; 
        // Return highest value
    }

    private static int findLowest(int[] grades) { 
    // Method to find lowest grade

        int lowest = grades[0]; 
        // Assume first value is lowest

        for (int grade : grades) { 
            if (grade < lowest) { 
                lowest = grade; 
                // Update if smaller value found
            }
        }

        return lowest; 
        // Return lowest value
    }
}
```

---

# Conclusion

This project successfully demonstrates how Java can be used to collect, process, <br> 
and analyze student records using arrays, loops, methods, and conditional logic. <br>
The application also highlights clean code structure, modular programming, and <br>
user-friendly interaction in software development.