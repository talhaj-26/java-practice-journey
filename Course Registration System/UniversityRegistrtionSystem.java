// package com.mycompany.universityregistrtionsystem;

// import com.mycompany.universityregistrtionsystem.entity.Student;
// import com.mycompany.universityregistrtionsystem.exception.InvalidStudentException;
// import com.mycompany.universityregistrtionsystem.service.StudentService;
import java.util.ArrayList;
import java.util.Scanner;

public class UniversityRegistrtionSystem {

    private static StudentService studentService;
    private static Scanner scanner;

    // Display menu options.
    private static void displayMenu() {

        System.out.println("\n========= Main Menu =========");
        System.out.println("1. Register Student for Course");
        System.out.println("2. Display All Student");
        System.out.println("3. Search Students by name");
        System.out.println("4. Search Student by ID");
        System.out.println("5. Update Student CGPA by ID");
        System.out.println("6. Update Student Completed Credits by ID");
    }

    // Input student data.
    public static Student inputStudent() {

        System.out.println("\n========== Add New Student ==========");

        System.out.print("Enter Student ID: ");
        int studentId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter course: ");
        String course = scanner.nextLine();

        System.out.print("Enter CGPA: ");
        double cgpa = scanner.nextDouble();

        System.out.print("Enter Completed Credits: ");
        int completedCredits = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        return new Student(
                studentId,
                name,
                course,
                cgpa,
                completedCredits);
    }

    // Main Method.
    public static void main(String[] args) {

        studentService = new StudentService();
        scanner = new Scanner(System.in);

        while (true) {

            displayMenu();

            System.out.println("Insert your Choice");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> {
                    Student std = inputStudent();
                    try {
                        studentService.addStudent(std);
                    } catch (InvalidStudentException e) {
                    }
                }
                case 2 ->
                    studentService.displayAllStudent();
                case 3 -> {
                    System.out.println("Enter the Name: ");
                    String name = scanner.nextLine();
                    ArrayList<Student> result = studentService.findStudentsByName(name);

                    for (Student student : result) {
                        System.out.println(student);
                    }
                }
                case 4 -> {
                    System.out.println("Enter the ID");
                    int studentId = Integer.parseInt(scanner.nextLine());
                    Student student = studentService.findStudentById(studentId);
                    System.out.println(student);
                }
                case 5 -> {
                    System.out.println("Enter the ID");
                    int studentId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Student New CGPA");
                    double CGPA = scanner.nextDouble();
                    scanner.nextLine();

                    try {
                        studentService.updateStudentCGPA(studentId, CGPA);
                    } catch (InvalidStudentException e) {
                    }
                }
                case 6 -> {
                    System.out.println("Enter the Student ID");
                    int studentId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Student New Completed Credits: ");
                    int credits = Integer.parseInt(scanner.nextLine());
                    try {
                        studentService.updateStudentCredits(studentId, credits);
                    } catch (InvalidStudentException e) {
                    }
                }
                default ->
                    System.out.println("Insert a valid Choice.");
            }
        }

    }

}
