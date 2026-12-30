import java.util.Scanner;

public class MaxMinIn3Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q3. Find the Highest and Lowest of 3 numbers.
        int num1, num2, num3;
        System.out.print("\nEnter first number: ");
        num1 = sc.nextInt();
        System.out.print("\nEnter second number: ");
        num2 = sc.nextInt();
        System.out.print("\nEnter third number: ");
        num3 = sc.nextInt();

        // Highest number.
        int max = num1;
        if (num2 > max) {
            max = num2;
        }
        if (num3 > max) {
            max = num3;
        }

        // Lowest number.
        int min = num1;
        if (num2 < min) {
            min = num2;
        }
        if (num3 < min) {
            min = num3;
        }

        System.out.println("\n=====Results:=====");
        System.out.println("Highest number is: " + max);
        System.out.println("Lowest number is: " + min);

        sc.close();
    }
}
