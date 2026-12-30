import java.util.*;

public class GradeNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q3. Grade Marks.
        int marks;
        System.out.print("\nEnter marks: ");
        marks = sc.nextInt();

        // Grade Calculation.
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
