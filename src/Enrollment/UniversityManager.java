package Enrollment;

import FileManagement.FileManager;
import StudentManagement.Course;
import StudentManagement.Student;

import java.util.*;
import java.util.stream.Collectors;

public class UniversityManager {

    private List<Student> students;
    private List<Course> courses = new ArrayList<>();

    public UniversityManager() {
        students = FileManager.loadStudents();
        if (students == null) {
            students = new ArrayList<>();
        }
    }

    public void setStudents(List<Student> students) {

        this.students = students;
    }

    public List<Student> getStudents() {

        return students;
    }


    public void registerStudent(Student student) {
        students.add(student);
        FileManager.saveStudents(students);
    }

    public void createCourse(Course course) {

        courses.add(course);
    }


    public void enrollStudentById(String studentId, String courseCode)
            throws CourseFullException, StudentAlreadyEnrolledException {

        Student student = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        Course course = courses.stream()
                .filter(c -> c.getCourseId().equals(courseCode))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));

        if (course.isFull()) {
            throw new CourseFullException(course.getCourseName());
        }

        if (student.isEnrolled(course)) {
            throw new StudentAlreadyEnrolledException(
                    student.getName(),
                    course.getCourseName()
            );
        }

        course.addStudent(student);
        student.addCourse(course);
    }


    public void updateStudentGrade(String studentId, String courseId, double grade) {

        Student student = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        Course course = courses.stream()
                .filter(c -> c.getCourseId().equals(courseId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));

        student.setGrade(course, grade);
    }


    public List<Student> getDeansList() {
        return students.stream()
                .filter(s -> s.calculateGpa() > 3.5)
                .sorted(Comparator.comparingDouble(Student::calculateGpa).reversed())
                .collect(Collectors.toList());
    }


    public Student findTopStudent() {
        return students.stream()
                .max(Comparator.comparingDouble(Student::calculateGpa))
                .orElseThrow(() -> new IllegalStateException("No students available"));
    }


    public double calculateAverageGPAByDepartment(String departmentName) {
        return students.stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(departmentName))
                .mapToDouble(Student::calculateGpa)
                .average()
                .orElseThrow(() -> new IllegalArgumentException("No students found in department"));
    }
}