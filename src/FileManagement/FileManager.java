package FileManagement;

import StudentManagement.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String FILE_NAME = "students.txt";


    public static void saveStudents(List<Student> students) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {

                String line =
                        s.getId() + "," +
                                s.getName() + "," +
                                s.getStudentId() + "," +
                                s.getDepartment() + "," +
                                s.getGpa();

                writer.write(line);
                writer.newLine();
            }

            System.out.println("Students saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    public static List<Student> loadStudents() {

        List<Student> students = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 5) {

                    String Id = data[0];
                    String name = data[1];
                    String studentId = data[2];
                    String department = data[3];
                    double gpa = Double.parseDouble(data[4]);

                    Student student = new Student(name, Id, studentId, department);
                    student.loadGpa(gpa);

                    students.add(student);
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }

        return students;
    }
}