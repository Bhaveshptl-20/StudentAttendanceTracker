# Student Attendance Tracker

A simple Java application to track student attendance.

## Features

*   **Add Student**: Register a new student with an ID and a Name.
*   **Mark Attendance**: Mark a student as present or absent for the day.
*   **View Students**: Display the list of all students along with their attendance percentage.
*   **Exit**: Close the application.

## Prerequisites

*   Java Development Kit (JDK) 11 or higher.

## How to Compile and Run

1.  **Compile the code**:
    Navigate to the root directory of the project and run the following command to compile the source code into the `bin` directory:
    ```bash
    javac -d bin src/module-info.java src/com/project/*.java
    ```

2.  **Run the application**:
    Run the application using the `java` command from the `bin` directory or specify the module path:
    ```bash
    java -p bin -m StudentAttendanceTracker/com.project.Main
    ```
    *(Alternatively, if running without the module system, you can use: `java -cp bin com.project.Main`)*

## Project Structure

*   `src/com/project/Main.java`: The main class containing the application menu and loop.
*   `src/com/project/Student.java`: The class representing a student and their attendance logic.
*   `src/module-info.java`: The module declaration file.
