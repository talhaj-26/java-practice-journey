import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        StudentService stinfo = new StudentService();

        ArrayList<Student> students = stinfo.createStudentList();

        stinfo.printAllStudents(students);

        stinfo.printPassedStudents(students);

        stinfo.printFailedStudents(students);

        stinfo.printHighestScore(students);

        stinfo.printAverageMark(students);

    }

}