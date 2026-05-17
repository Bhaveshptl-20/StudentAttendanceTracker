package com.project;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Students");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                students.add(new Student(id, name));

                System.out.println("Student Added Successfully!");
                break;

            case 2:

                System.out.print("Enter Student ID: ");
                int searchId = sc.nextInt();

                boolean found = false;

                for (Student s : students) {

                    if (s.id == searchId) {

                        System.out.print("Present? (true/false): ");
                        boolean present = sc.nextBoolean();

                        s.markAttendance(present);

                        System.out.println("Attendance Updated!");

                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Student Not Found!");
                }

                break;

            case 3:

                for (Student s : students) {
                    s.display();
                }

                break;

            case 4:

                System.out.println("Exiting Program...");
                sc.close();
                System.exit(0);

            default:
                System.out.println("Invalid Choice!");
            }
        }
    }
}