public class Student {

    private final int id;
    private final String name;
    private final double mark;

    // Constructor
    public Student(int id, String name, double mark) {
        this.id = id;
        this.name = name;
        this.mark = mark;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMark() {
        return mark;
    }

    // Display
    @Override
    public String toString() {
        return "[" +
                "id=" + id +
                ",  name='" + name + '\'' +
                ",  mark=" + mark +
                ']';
    }
}