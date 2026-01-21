package com.student;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // single Scanner for whole program
        StudentService service = new StudentService(sc); // pass Scanner

        int choice;

        do {
        	System.out.println("1. Add Student");
        	System.out.println("2. View Students");
        	System.out.println("3. Search Student by ID");
        	System.out.println("4. Update Student");
        	System.out.println("5. Delete Student");
        	System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
            case 1:
                service.addStudent();
                break;

            case 2:
                service.viewStudents();
                break;

            case 3:
                service.searchStudent();
                break;

            case 4:
                service.updateStudent();
                break;

            case 5:
                service.deleteStudent();
                break;

            case 6:
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid choice");
        
            }
        } while (choice != 5);
    }
}
