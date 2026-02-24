package Enrollment;

public class CourseFullException extends Exception{
    public CourseFullException(String courseName) {
        super("Cannot enroll: " + courseName + " is full!");
    }
}
