import java.util.Scanner;

public class SumOfInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q1. Sum of all inputs without negative integers.
        int num;
        int sum = 0;
        while (true) {
            System.out.print("\nEnter a number: ");
            num = sc.nextInt();
            if (num < 1) {
                break;
            } else {
                sum += num;
            }
        }
        System.out.println("\nSum of all positive integers: " + sum);

        sc.close();
    }
}
