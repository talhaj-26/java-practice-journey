public class Student extends Pakna implements Human {

    // Properties (Fields)
    private int id;
    private String name;

    // Default Constructor
    public Student() {
    }

    // Constructor with Parameters
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Interface Method
    @Override
    public void exampleMethod() {
        System.out.println("Example Method from Human Interface.");
    }

    // Display Method
    public void displayStudent() {
        System.out.println("Student ID   : " + getId());
        System.out.println("Student Name : " + getName());
    }
}