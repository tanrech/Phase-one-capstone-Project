package StudentManagement;

import FileManagement.ActivityLogger;

import java.util.HashMap;
import java.util.Map;

public class Student extends Person {

    private String studentId;
    private double gpa;
    private String department;


    private Map<Course, Double> courses;

    public Student(String name, String Id, String studentId, String department) {
        super(name, Id);
        this.studentId = studentId;
        this.department = department;
        this.courses = new HashMap<>();
        this.gpa = 0.0;
    }



    public String getStudentId() {
        return studentId;
    }


    public double getGpa() {
        return gpa;
    }
    public void loadGpa(double gpa) {
        this.gpa = gpa;
    }
    public String getDepartment() {
        return department;
    }


    public void setDepartment(String department) {
        this.department = department;
    }



    public boolean isEnrolled(Course course) {
        return courses.containsKey(course);
    }

    public void addCourse(Course course) {
        courses.put(course, 0.0);
    }

    public void setGrade(Course course, double grade) {

        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }

        if (!courses.containsKey(course)) {
            throw new IllegalArgumentException("Student not enrolled in this course.");
        }

        courses.put(course, grade);
        calculateGpa();
    }



    public double calculateGpa() {

        if (courses.isEmpty()) {
            this.gpa = 0.0;
            return 0.0;
        }

        double total = 0.0;

        for (double grade : courses.values()) {
            total += grade;
        }

        this.gpa = total / courses.size();

        ActivityLogger.log("GPA recalculated for student ID: " + studentId);

        return gpa;
    }



    public double calculateTuition() {
        return 0.0;
    }



    @Override
    public String toString() {
        return "Student ID: " + studentId +
                ", Name: " + getName() +
                ", GPA: " + gpa +
                ", Department: " + department;
    }
}