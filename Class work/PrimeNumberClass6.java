import java.util.Scanner;

public class PrimeNumberClass6 {
    public static void main(String[] args) {

        // 1. Check Prime Number using Scanner.
        System.out.println("\n==========1. Check Prime Number using Scanner==========");
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter a number: ");

        int num = scanner.nextInt();

        boolean isPrime = true;

        if (num < 2) {
            isPrime = false;
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(num + " \nis a prime number");
        } else {
            System.out.println(num + " \nis not a prime number");
        }

        scanner.close();
    }
}
