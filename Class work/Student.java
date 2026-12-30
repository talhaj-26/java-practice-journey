public class Student extends AbstractPakna implements HumanInterface {

    // Instance variables
    private int id;
    private String name;

    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter and setter methods
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void exampleMethod() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void searchThePakna() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    
}
