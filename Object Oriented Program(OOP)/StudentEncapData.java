public class StudentEncapData {
    public static void main(String[] args) {
        // Create a Student object and set the values using setter methods.
        Student info = new Student();

        info.setId(1001);
        info.setName("Md. Rafiqul Islam");
        info.setAge(25);
        info.setAddress("Narayanganj, Dhaka");

        System.out.print("\n");

        System.out.println("ID: " + info.getId());
        System.out.println("Name: " + info.getName());
        System.out.println("Age: " + info.getAge());
        System.out.println("Address: " + info.getAddress());
    }
}
