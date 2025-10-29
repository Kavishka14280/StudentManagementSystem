package studentmanagementsystem; 

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;


public class StudentManagementSystem {

    
    private static ArrayList<Student> studentList = new ArrayList<>();
    
   
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        boolean isRunning = true; 

        while (isRunning) {
            printMenu(); 
            
            try {
                System.out.print("Select an option (1-4): ");
                int choice = scanner.nextInt();
                

                scanner.nextLine(); 

                switch (choice) {
                    case 1:
                        addNewStudent();
                        break;
                    case 2:
                        addGradesToStudent();
                        break;
                    case 3:
                        viewStudentReport();
                        break;
                    case 4:
                        isRunning = false;
                        System.out.println("Exiting system. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please select from 1 to 4.");
                }
                
            } catch (InputMismatchException e) {
                
                System.out.println("Invalid input! Please enter a number.");
                scanner.next(); 
            }
        }
        
        scanner.close(); 
    }
    
  
    private static void printMenu() {
        System.out.println("\n--- Simple Student Management System ---");
        System.out.println("1. Add New Student");
        System.out.println("2. Add Grades to Student");
        System.out.println("3. View Student Report");
        System.out.println("4. Exit");
    }
    

    private static void addNewStudent() {
        System.out.print("Enter student's name: ");
        String name = scanner.nextLine();
        

        Student newStudent = new Student(name);
        
        
        studentList.add(newStudent);
        
        System.out.println("Student '" + name + "' added successfully.");
    }
    
   
    private static void addGradesToStudent() {
        System.out.print("Enter student's name to add grades: ");
        String name = scanner.nextLine();
        
        
        Student foundStudent = findStudentByName(name);
        
        if (foundStudent == null) {
           
            System.out.println("Error: Student '" + name + "' not found.");
            return; 
        }
        
       
        try {
            System.out.print("Enter grade to add (0-100) for " + name + ": ");
            int grade = scanner.nextInt();
            scanner.nextLine(); 
            
            
            foundStudent.addGrade(grade); 
            
            System.out.println("Grade added successfully.");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number for the grade.");
            scanner.next(); 
        }
    }
    

    private static void viewStudentReport() {
        System.out.print("Enter student's name to view report: ");
        String name = scanner.nextLine();
        
        Student foundStudent = findStudentByName(name);
        
        if (foundStudent == null) {
            System.out.println("Error: Student '" + name + "' not found.");
            return;
        }
        
       
        foundStudent.printReport();
    }
    

    private static Student findStudentByName(String name) {
        
        for (Student student : studentList) {

            if (student.getName().equalsIgnoreCase(name)) {
                return student; 
            }
        }
        return null; 
    }
}