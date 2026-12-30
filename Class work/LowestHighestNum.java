import java.util.*;

public class LowestHighestNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q2. Find the Highest and Lowest of 3 numbers.
        int num1, num2, num3;
        System.out.print("\nEnter first number: ");
        num1 = sc.nextInt();
        System.out.print("\nEnter second number: ");
        num2 = sc.nextInt();
        System.out.print("\nEnter third number: ");
        num3 = sc.nextInt();

        // Highest number.
        int highest = num1;
        if (num2 > highest) {
            highest = num2;
        }
        if (num3 > highest) {
            highest = num3;
        }

        // Lowest number.
        int lowest = num1;
        if (num2 < lowest) {
            lowest = num2;
        }
        if (num3 < lowest) {
            lowest = num3;
        }

        System.out.println("\n=====Results:=====");
        System.out.println("Highest number is: " + highest);
        System.out.println("Lowest number is: " + lowest);

        sc.close();
    }
}
