public class Factorial {
    public static void main(String[] args) {

        // Q2. Factorial of 5.
        int num = 5;
        int factorial = 1;

        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }

        System.out.println("\nFactorial of " + num + " is: " + factorial);
    }
}