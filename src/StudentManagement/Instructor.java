package StudentManagement;

public class Instructor extends Person {
    private String department;

    public Instructor(String name, String nationalId, String department) {
        super(name, nationalId);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "StudentManagement.Instructor Name: " + getName() +
                ", Department: " + department;
    }

}
