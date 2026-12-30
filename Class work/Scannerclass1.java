import java.util.Scanner;
public class Scannerclass1 {

    public static void main(String[] arges) {
        Scanner scan = new Scanner (System.in);

        // 1. Input Name.
        // System.out.print("Enter your name: ");
        // String name = scan.nextLine();
        // System.out.println("system on " + name);

        // 2. Input Age.
        // System.out.print("Enter your age: ");
        // int age = scan.nextInt();
        // System.out.println("Your age " + age + " is accepted");

        // if (age < 18) {
        //     System.out.println("Your age " + age + " is Minor");
        // } else if (age >= 18 && age <= 30){
        //     System.out.println("Your age"+ age + "Adult");
        // }else {
        //     System.out.println("You are a Senior Citizen");
        // }

        // 3. Input Odd/Even checker.
        // System.out.print ("Enter a number: ");
        // int num = scan.nextInt();

        // if (num % 2 == 0) {
        //     System.out.println(num + " is Even number");
        // } else {
        //     System.out.println(num + " is Odd number");
        // }

        // 4. Check the positive/Negative number.
        // System.out.print("Enter a nmber: ");
        // int num1 = scan.nextInt();

        // if (num1 > 0){
        //     System.out.println(num1 + " is a positive number");
        // }else if (num1 < 0){
        //     System.out.println(num1 + " is a negative number");
        // }else {
        //     System.out.println(num1 + " is a zero");
        // }

        // 5. Largest of Two Numbers.
        System.out.print("Enter the First number: ");
        int num2 = scan.nextInt();
        System.out.print("Enter the Second number: ");
        int num3 = scan.nextInt();

        if (num2 > num3) {
            System.out.println(num2 + " is the Largest number");
        } else {
            System.out.println(num3 + " is the Largest number");
        }

        scan.close();
    }
}
