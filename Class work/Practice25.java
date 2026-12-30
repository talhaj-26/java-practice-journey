
public class Practice25 {

    public static void main(String[] args) {

        // 1. Even or Odd Number:
        // Take a number from the user. Check whether the number is even or odd.
        // A number is even if it can be divided by 2 without remainder, otherwise it is odd.
        // System.out.print("============1. Even or Odd Number============");
        // System.out.print("\nEnter a number: ");
        // try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
        //     int num = scanner.nextInt();
        //     if (num % 2 == 0) {
        //         System.out.println(num + " is an Even number");
        //     } else {
        //         System.out.println(num + " is an Odd number");
        //     }
        // }

        // 2. Positive, Negative, or Zero
        // Take a number from the user and check its nature.
        // If the number is greater than 0, it is positive.
        // If it is less than 0, it is negative.
        // If it is exactly 0, then it is zero.
        // System.out.println("==========2. Positive, Negative or Zero==========");
        // System.out.print("Enter a number: ");
        // try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
        //     int num1 = scanner.nextInt();
        //     if (num1 > 0){
        //         System.out.println(num1 + " is a positive number");
        //     }else if (num1 < 0){
        //         System.out.println(num1 + " is a negative number");
        //     }else {
        //         System.out.println(num1 + " is a zero");
        //     }
        //     }
        // 3. Largest of Two Numbers
        // Take two numbers as input and compare them.
        // Print the number that is bigger.
        // System.out.println("==========3. Largest of Two Numbers==========");
        // System.out.print("Enter the first number: ");
        // try(java.util.Scanner scanner = new java.util.Scanner(System.in)){
        //     int num2 = scanner.nextInt();
        //     System.out.print("Enter the second number: ");
        //     int num3 = scanner.nextInt();
        //     if (num2 > num3){
        //         System.out.println(num2 + " is the Largest number");
        //     }else {
        //         System.out.println(num3 + " is the Largest number");
        //     }
        // }
        // 4. Largest of Three Numbers
        // Take three numbers from the user.
        // Compare all three and print the largest number among them.
        // System.out.println("==========4. Largest of Three Numbers==========");
        // System.out.print("Enter the first number: ");
        // try(java.util.Scanner scanner = new java.util.Scanner(System.in)){
        //     int num4 = scanner.nextInt();
        //     System.out.print("Enter the second number: ");
        //     int num5 = scanner.nextInt();
        //     System.out.print("Enter the third number: ");
        //     int num6 = scanner.nextInt();
        //     if (num4 > num5 && num4 > num6){
        //         System.out.println(num4 + " is the Largest number");
        //     }else if (num5 > num4 && num5 > num6){
        //         System.out.println(num5 + " is the Largest number");
        //     }else {
        //         System.out.println(num6 + " is the Largest number");
        //     }
        // }
// 5. Voting Eligibility
// Take age as input.
// Check whether the person can vote or not.
// A person can vote only if age is 18 or above.
// System.out.println("==========5. Voting Eligibility==========");
// int age = 17;
// if (age >= 18){
//     System.out.println("Your are eligible for voting");
// }else {
//     System.out.println("You are not eligible for voting");
// }
// 6. Pass or Fail
// Take marks as input.
// If marks are 40 or above, the student passes.
// Otherwise, the student fails.
// System.out.println("==========6. Pass or Fail==========");
// int marks = 39;
// if (marks >= 40){
//     System.out.println("You are Pass");
// }else {
//     System.out.println("You are Fail");
// }
// 7. Leap Year Checker
// Take a year as input and check whether it is a leap year or not.
// A leap year follows special rules related to divisibility by 4, 100, and 400.
        System.out.println("==========7. Leap Year Checker==========");
        int year = 2028;
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " is a leap year");
        } else {
            System.out.println(year + " is not a leap year");
        }

    }
}
