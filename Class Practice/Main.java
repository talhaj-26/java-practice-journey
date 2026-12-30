public class Main {

    public static void main(String[] args) {

        System.out.println("\n===== Program Started =====");

        Student student = new Student(101, "Talha");

        // Update Data using Setter
        student.setName("Talha Jubayer");

        // Display Information
        student.displayStudent();

        // Interface Method
        student.exampleMethod();

        // Abstract Class Method
        student.searchThePakna();
    }
}