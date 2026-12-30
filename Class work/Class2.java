
import java.util.Scanner;

public class Class2 {

    public static void main(String[] args) {
        Scanner abc = new Scanner(System.in);

        // University Admission eligibility System.
        // Problem Statement: A Student will be admitted
        // only if all conditions are satisfied.
        // Conditions:
        // 1. Student must be at least 18 years old.
        // 2. Student have minimum GPA 3.5
        // 3. if GPA >= 3.8 Eligible for Scholarship program.
        // 4. Otherwise eligible for regular admission.
        // 5. if GPA < 3.5 not eligible for admission.
        // 6. if age < 18 not eligible for admission.


        // System.out.print("Enter your age: ");
        // int age = abc.nextInt();
        // System.out.print("Enter your GPA: ");
        // double gpa = abc.nextDouble();
        // if (age >= 18 && gpa >= 3.5) {
        // if (gpa >= 3.8) {
        // System.out.println("You are eligible for scholarship program.");
        // } else {
        // System.out.println("You are eligible for regular admission.");
        // }
        // } else {
        // System.out.println("You are not eligible for admission.");
        // }
// ===============================================================================================


        // if the candidate age is 20 to 30 then the male candidate going to the room no
        // 512
        // and female candidate going to the room no 510.
        // if the candidate age is not matched with the condition then
        // the candidate in not eligible for this position.


        // System.out.print("Enter your age: ");
        // int age = abc.nextInt();
        // System.out.print("Enter your gender: ");
        // String gender = abc.next();
        // if (age >= 20 && age <= 30) {
        // if (gender.equals("male")) {
        // System.out.println("You are eligible for room no 512.");
        // } else if (gender.equals("female")) {
        // System.out.println("You are eligible for room no 510.");
        // } else {
        // System.out.println("You are not eligible for this position.");
        // }
        // } else {
        // System.out.println("You are not eligible for this position.");
        // }
// ===============================================================================================


        // Switch Case.


        // System.out.print("Enter the day ");
        // String day = abc.nextLine();

        // switch (day) {
        //     case "Monday" ->
        //         System.out.println("Today is Monday");
        //     case "Tuesday" ->
        //         System.out.println("Today is Tuesday");
        //     case "Wednesday" ->
        //         System.out.println("Today is Wednesday");
        //     case "Thursday" ->
        //         System.out.println("Today is Thursday");
        //     case "Friday" ->
        //         System.out.println("Today is Friday");
        //     case "Saturday" ->
        //         System.out.println("Today is Saturday");
        //     case "Sunday" ->
        //         System.out.println("Today is Sunday");
        //     default ->
        //         System.out.println("Invalid Day");
        // }
// ===========================================================================================

        // Ternary Operator.

        // System.out.print("Enter your age: ");
        // int age = abc.nextInt();

        // String result = (age >= 18) ? "Adult" : "Minor";
        // System.out.println(result);
// ===============================================================================================


        // Conditional/Relational Operator.

        // System.out.print("Enter your age: ");
        // int age1 = abc.nextInt();
        // System.out.print("Enter your age: ");
        // int age2 = abc.nextInt();

        // System.out.println(age1 == age2);
        // System.out.println(age1 != age2);
        // System.out.println(age1 > age2);
        // System.out.println(age1 < age2);
        // System.out.println(age1 >= age2);
        // System.out.println(age1 <= age2);
// ==========================================================================================

        // When amount is 2000 or more then discount is 20%. if amount 1000 or more then discount is 10%. or 0%.

        System.out.print("Enter your amount: ");
        int amount = abc.nextInt();
        double discount;
        if (amount >= 2000) {
            discount = amount * 0.2;
        } else if (amount >= 1000) {
            discount = amount * 0.1;
        } else {
            discount = 0;
        }
        System.out.println("Amount: " + amount);
        System.out.println("Discount: " + discount);
        System.out.println("Payable amount: " + (amount - discount));

    }
}
