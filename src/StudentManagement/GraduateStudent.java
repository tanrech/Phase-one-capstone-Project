package StudentManagement;

import StudentManagement.Student;

public class GraduateStudent extends Student {
    private int researchFee;
    private int totalCredits;

    public GraduateStudent(String name, String id, String studentId, String department,
                           int researchFee, int totalCredits) {
        super(name, id, studentId, department);
        this.researchFee = researchFee;
        this.totalCredits = totalCredits;
    }
    @Override
    public double calculateTuition() {

        return (totalCredits * 300) + researchFee;
    }


}
