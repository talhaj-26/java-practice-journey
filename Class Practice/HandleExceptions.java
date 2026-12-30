public class HandleExceptions {
    public static void main(String[] args) {

        System.out.println("\n===== Program Started =====");

        // 2. Exception Handling.
        try {

            int a = 20;
            int b = 0;

            int result = a / b;

            System.out.println("Result = " + result);

        } catch (ArithmeticException e) {

            System.out.println("Exception Caught: " + e.getMessage());

        } finally {

            System.out.println("Finally Block Always Executes.");

        }

        System.out.println("===== Program Finished =====");

    }
}
