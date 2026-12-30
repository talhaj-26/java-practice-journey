public class Student {

    // Create the private variables for the Student class.
    private int id;
    private String name;
    private int age;
    private String address;

    // Create the getter and setter methods for the private variables.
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
        if (name != null && name.toLowerCase().startsWith("md.")) {
            this.name = name;
        } else {
            System.out.println("Name must be start with md.");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 18 && age <= 30) {
            this.age = age;
        } else {
            System.out.println("Age must be between 18 to 30.");
        }
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

}
