import java.util.Scanner;

public class ConditionalSumClass6 {
    public static void main(String[] args) {

        // 1. Find Out the conditional sum until input (-1).
        System.out.println("\n==========1. Find Out the conditional sum until input (-1)==========");
        Scanner scanner = new Scanner(System.in);

        int num;
        int sum = 0;
        System.out.println("Enter numbers (-1 to stop):");

        while (true) {
            num = scanner.nextInt();

            if (num == -1) {
                break; // Stop taking input
            }
            sum = sum + num;
        }
        System.out.println("\nTotal Conditional Sum = " + sum);

        scanner.close();
    }
}
