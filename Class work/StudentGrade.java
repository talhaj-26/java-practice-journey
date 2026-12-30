import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q4. Student Grade.
        int marks;
        System.out.print("\nEnter marks: ");
        marks = sc.nextInt();

        // Student grade.
        if (marks > 100 || marks < 0) {
            System.out.println("Invalid input. Please enter marks between 0 and 100.");
        } else if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks > 69 && marks < 90) {
            System.out.println("Grade: A");
        } else if (marks > 59 && marks < 70) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: Failed");
        }

        sc.close();
    }
}
