package com.project;

public class Student {

    int id;
    String name;
    int presentDays;
    int totalDays;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.presentDays = 0;
        this.totalDays = 0;
    }

    void markAttendance(boolean present) {

        totalDays++;

        if (present) {
            presentDays++;
        }
    }

    double getAttendancePercentage() {

        if (totalDays == 0) {
            return 0;
        }

        return (presentDays * 100.0) / totalDays;
    }

    void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Attendance: " + getAttendancePercentage() + "%");
        System.out.println("----------------------");
    }
}