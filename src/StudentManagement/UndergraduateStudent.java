package StudentManagement;

public class UndergraduateStudent extends Student {
    private static final double FLAT_TUITION = 1500.0;
    public UndergraduateStudent(String name, String id, String studentId, String department) {
        super(name, id, studentId, department);
    }
    @Override
    public double calculateTuition() {

        return FLAT_TUITION;
    }
}
