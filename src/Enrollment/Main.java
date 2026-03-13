package Enrollment;

import FileManagement.ActivityLogger;
import FileManagement.FileManager;
import StudentManagement.Course;
import StudentManagement.Student;

import java.util.*;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        authenticate();

        UniversityManager manager = new UniversityManager();
        manager.setStudents(FileManager.loadStudents());

        System.out.println("System ready.");

        int choice;

        do {
            showMenu();
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    registerStudent(manager);
                    break;

                case 2:
                    createCourse(manager);
                    break;

                case 3:
                    enrollStudent(manager);
                    break;

                case 4:
                    recordGrade(manager);
                    break;
                case 5:
                    viewStudents(manager);
                    break;

                case 6:
                    showDeansList(manager);
                    break;

                case 7:
                    showTopStudent(manager);
                    break;

                case 8:
                    averageByDepartment(manager);
                    break;

                case 9:
                    exitSystem(manager);
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 9);
    }


    private static void authenticate() {
        while (true) {
            System.out.println("===== AUTHENTICATION =====");
            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            System.out.print("Username: ");
            String username = scanner.nextLine();

            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (choice == 1) {
                if (AuthManager.login(username, password)) {
                    System.out.println("Login successful. Welcome " + username);
                    ActivityLogger.log("User logged in: " + username);
                    break;
                } else {
                    System.out.println("Invalid credentials.");
                }
            }

            else if (choice == 2) {
                if (AuthManager.signUp(username, password)) {
                    System.out.println("Account created. Login now.");
                    ActivityLogger.log("New user registered: " + username);
                } else {
                    System.out.println("Username already exists.");
                }
            }
        }
    }


    private static void showMenu() {
        System.out.println("\n===== UNIVERSITY MANAGEMENT SYSTEM =====");
        System.out.println("1. Register Student");
        System.out.println("2. Create Course");
        System.out.println("3. Enroll in Course");
        System.out.println("4. Record Grade");
        System.out.println("5. View Students");
        System.out.println("6. Generate Dean's List");
        System.out.println("7. Top Student");
        System.out.println("8. Average GPA by Department");
        System.out.println("9. Save and Exit");
        System.out.print("Choose option: ");
    }


    private static void registerStudent(UniversityManager manager) {
        try {
            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            System.out.print("Enter National ID: ");
            String nationalId = scanner.nextLine();

            System.out.print("Enter Student ID: ");
            String studentId = scanner.nextLine();

            System.out.print("Enter Department: ");
            String department = scanner.nextLine();

            Student student = new Student(name, nationalId, studentId, department);
            manager.registerStudent(student);

            FileManager.saveStudents(manager.getStudents());
            ActivityLogger.log("Student registered: " + name);

            System.out.println("Student registered successfully.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private static void createCourse(UniversityManager manager) {
        System.out.print("Enter course code: ");
        String code = scanner.nextLine();

        System.out.print("Enter course name: ");
        String name = scanner.nextLine();

        System.out.print("Enter credit hours: ");
        int credit = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter capacity: ");
        int capacity = Integer.parseInt(scanner.nextLine());

        Course course = new Course(code, name, credit, capacity);
        manager.createCourse(course);

        ActivityLogger.log("Course created: " + code);
        System.out.println("Course created successfully.");
    }


    private static void enrollStudent(UniversityManager manager) {
        try {
            System.out.print("Enter Student ID: ");
            String studentId = scanner.nextLine();

            System.out.print("Enter Course Code: ");
            String courseCode = scanner.nextLine();

            manager.enrollStudentById(studentId, courseCode);

            ActivityLogger.log("Student enrolled: " + studentId + " -> " + courseCode);
            System.out.println("Enrollment successful.");

        } catch (Exception e) {
            System.out.println("Enrollment failed: " + e.getMessage());
        }
    }


    private static void viewStudents(UniversityManager manager) {
        List<Student> students = manager.getStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }


    private static void showDeansList(UniversityManager manager) {
        List<Student> list = manager.getDeansList();

        System.out.println("\n===== DEAN'S LIST (GPA > 3.5) =====");

        if (list.isEmpty()) {
            System.out.println("No students qualified.");
            return;
        }

        for (Student s : list) {
            System.out.println(s.getName() + " | GPA: " + s.calculateGpa());
        }
    }


    private static void exitSystem(UniversityManager manager) {
        FileManager.saveStudents(manager.getStudents());
        ActivityLogger.log("System closed");
        System.out.println("Data saved. Goodbye.");
    }

    private static void recordGrade(UniversityManager manager) {
        try {
            System.out.print("Enter Student ID: ");
            String id = scanner.nextLine();

            System.out.print("Enter Course Code: ");
            String courseId = scanner.nextLine();

            System.out.print("Enter grade: ");
            double grade = Double.parseDouble(scanner.nextLine());

            manager.updateStudentGrade(id, courseId, grade);

            ActivityLogger.log("Grade recorded for student: " + id);
            System.out.println("Grade recorded. GPA updated.");

        } catch (Exception e) {
            System.out.println("Operation failed: " + e.getMessage());
        }
    }

    private static void showTopStudent(UniversityManager manager) {
        try {
            Student top = manager.findTopStudent();
            System.out.println("===== TOP STUDENT =====");
            System.out.println(top);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void averageByDepartment(UniversityManager manager) {
        try {
            System.out.print("Enter department: ");
            String dept = scanner.nextLine();

            double avg = manager.calculateAverageGPAByDepartment(dept);
            System.out.println("Average GPA in " + dept + ": " + avg);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}