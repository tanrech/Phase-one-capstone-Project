package StudentManagement;

public abstract class Person {
    private String name;
    private String id;

    public Person(String name, String id) {
        if (id == null || !id.matches("\\d{16}")) {
            throw new IllegalArgumentException("ID must contain exactly 16 numbers.");
        }
        this.name = name;
        this.id = id;
    }

    public String getName() {

         return name;
    }

    public String getId() {

        return id;
    }

    public void setId(String id) {
        if (id == null || !id.matches("\\d{16}")) {
            throw new IllegalArgumentException("ID must contain exactly 16 numbers.");
        }
        this.id = id;
    }

    public void setName(String name) {

        this.name = name;
    }
}
