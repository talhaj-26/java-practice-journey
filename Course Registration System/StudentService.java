// package com.mycompany.universityregistrtionsystem.service;

// import com.mycompany.universityregistrtionsystem.entity.Student;
// import com.mycompany.universityregistrtionsystem.exception.InvalidStudentException;
import java.util.ArrayList;

// Class StudentService.
public class StudentService {

    // ArrayList of Student.
    private ArrayList<Student> students;

    // Constructor of StudentService.
    public StudentService() {
        this.students = new ArrayList<>();
    }

    // Adding student.
    public void addStudent(Student student) throws InvalidStudentException {
        if (findStudentById(student.getStudentId()) != null) {
            throw new InvalidStudentException("Student ID Already exists: " + student.getStudentId());
        }
        students.add(student);
    }

    // Find student by ID.
    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return null;
    }

    // Find student by name.
    public ArrayList<Student> findStudentsByName(String name) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    // Update Student CGPA.
    public void updateStudentCGPA(int studentId, double newCgpa)
            throws InvalidStudentException {
        Student student = findStudentById(studentId);
        System.out.println("Before Update: " + student);

        if (student == null) {
            throw new InvalidStudentException("Student not found: " + studentId);
        }
        if (newCgpa < 0 || newCgpa > 4.0) {
            throw new IllegalArgumentException("CGPA must be between 0.0 and 4.0");
        }
        student.setCgpa(newCgpa);

        student = findStudentById(studentId);
        System.out.println("After Update: " + student);
    }

    // Update Student completedCredits.
    public void updateStudentCredits(int studentId, int newCredits)
            throws InvalidStudentException {
        Student student = findStudentById(studentId);
        System.out.println("Before Update: " + student);

        if (student == null) {
            throw new InvalidStudentException("Student not found: " + studentId);
        }
        if (newCredits < 0 || newCredits > 100) {
            throw new IllegalArgumentException("Credits must be between 0 and 100");
        }
        student.setCompletedCredits(newCredits);

        student = findStudentById(studentId);
        System.out.println("After update: " + student);
    }

    // Display all students.
    public void displayAllStudent() {
        System.out.println("\n======= All Student =======");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // 15 Student Information will be loaded.
    public void loadStudents() {
        students.add(new Student(101, "Saiful", "CSE", 3.82, 90));
        students.add(new Student(102, "Md. Talha", "CSE", 3.95, 96));
        students.add(new Student(103, "Rahim", "EEE", 3.45, 78));
        students.add(new Student(104, "MD. Karim", "BBA", 3.20, 70));
        students.add(new Student(105, "Nayeem", "CSE", 3.68, 85));
        students.add(new Student(106, "Hasan", "Civil", 3.10, 68));
        students.add(new Student(107, "mD. Rifat", "Textile", 2.95, 59));
        students.add(new Student(108, "Jubayer", "CSE", 3.90, 94));
        students.add(new Student(109, "Mim", "English", 3.75, 88));
        students.add(new Student(110, "Nusrat", "BBA", 3.60, 82));
        students.add(new Student(111, "Sakib", "EEE", 2.85, 56));
        students.add(new Student(112, "Farhan", "CSE", 3.50, 80));
        students.add(new Student(113, "Tanjim", "Civil", 3.30, 74));
        students.add(new Student(114, "Sadia", "Pharmacy", 3.98, 98));
        students.add(new Student(115, "Arafat", "Textile", 2.70, 48));
    }
}
