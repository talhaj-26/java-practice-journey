import java.util.*;

public class SumOfPositiveIntegers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q1. Sum of all integers without negative integers.
        int num;
        int sum = 0;

        while (true) {
            System.out.print("\nEnter a number: ");
            num = sc.nextInt();
            if (num < 0) {
                break;
            } else {
                sum += num;
            }
        }

        // Print sum of all positive integers.
        System.out.println("\n=====Results:=====");
        System.out.println("Sum of all positive integers: " + sum);

        sc.close();
    }
}
