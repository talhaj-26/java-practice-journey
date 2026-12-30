import java.util.ArrayList;

public class StudentService {

    // Create Student List
    public ArrayList<Student> createStudentList() {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(101, "Talha", 85));
        students.add(new Student(102, "Rahim", 45));
        students.add(new Student(103, "Karim", 72));
        students.add(new Student(104, "Sakib", 30));
        students.add(new Student(105, "Nayeem", 65));
        students.add(new Student(106, "Jubayer", 95));
        students.add(new Student(107, "Hasan", 55));
        students.add(new Student(108, "Rifat", 38));
        students.add(new Student(109, "Mim", 80));
        students.add(new Student(110, "Nusrat", 60));

        return students;
    }

    // 1. Print All Students
    public void printAllStudents(ArrayList<Student> students) {

        System.out.println("\n========== All Students ==========");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // 2. Passed Students
    public void printPassedStudents(ArrayList<Student> students) {

        System.out.println("\n===== Passed Students =====");

        for (Student student : students) {
            if (student.getMark() >= 50) {
                System.out.println(student);
            }
        }
    }

    // 3. Failed Students
    public void printFailedStudents(ArrayList<Student> students) {

        System.out.println("\n===== Failed Students =====");

        for (Student student : students) {
            if (student.getMark() < 50) {
                System.out.println(student);
            }
        }
    }

    // 4. Highest Score
    public void printHighestScore(ArrayList<Student> students) {

        Student topper = students.get(0);

        for (Student student : students) {
            if (student.getMark() > topper.getMark()) {
                topper = student;
            }
        }

        System.out.println("\n========== Highest Scorer ==========");
        System.out.println(topper);
    }

    // 5. Average
    public void printAverageMark(ArrayList<Student> students) {

        double total = 0;

        for (Student student : students) {
            total += student.getMark();
        }

        double average = total / students.size();

        System.out.println("\nAverage Mark : " + average);
    }

}