import java.util.Scanner;

public class CheckOddEven {

    // 1. Check the Odd or Even Number by giving input during runtime
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("\n====== Enter the Number =======");

            int num = sc.nextInt();
            if (num % 2 == 0) {
                System.out.println("Number is Even");
            } else {
                System.out.println("Number is Odd");
            }
        }
    }
}
