package StudentManagement;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String courseId;
    private String courseName;
    private int credits;
    private int capacity;
    private List<Student> enrolledStudents;

    public Course(String courseId, String courseName, int credits, int capacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.capacity = capacity;
        this.enrolledStudents = new ArrayList<>();
    }
    public String getCourseId() {

        return courseId;
    }

    public String getCourseName() {

        return courseName;
    }

    public int getCredits() {

        return credits;
    }
    public void setCredits(int credits) {
        if (credits > 0) {
            this.credits = credits;
        }
    }
    public void setCapacity(int capacity) {
        if (capacity >= enrolledStudents.size()) {
            this.capacity = capacity;
        }
    }
    public boolean isFull() {

        return enrolledStudents.size() >= capacity;
    }
    public void addStudent(Student student) {
        if (!isFull() && !enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }

    }
    public List<Student> getEnrolledStudents() {

        return enrolledStudents;
    }
}
