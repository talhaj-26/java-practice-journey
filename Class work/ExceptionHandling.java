public class ExceptionHandling {

    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;

            System.out.println(a / b);

        } catch (ArithmeticException e) {

            System.out.println("\nArithmetic Exception Occurred.");

        } finally {

            System.out.println("\nFinally block always executes.");
        }
    }
}