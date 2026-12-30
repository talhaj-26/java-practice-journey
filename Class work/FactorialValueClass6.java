import java.util.Scanner;

public class FactorialValueClass6 {
    public static void main(String[] args) {

        // 1. Calculate factorial value of a number.
        System.out.println("\n==========1. Calculate factorial value of a number==========");
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter a number: ");

        int num = scanner.nextInt();

        int factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }
        System.out.println("\nFactorial of " + num + " is " + factorial);

        scanner.close();
    }
}
