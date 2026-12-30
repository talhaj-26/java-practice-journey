public class AllMethodsExampleClass5 {
    // 1. Method without parameters and without return type.
    public static void displayMessage() {
    System.out.println("Welcome to Java Programming!");
    }

    // 2. Method without parameters and with return type.
    public static int  displayNumber() {
    return 1295661;
    }

    // 3. Method with parameters and without return type.
    public static void display(String name) {
    System.out.println("Welcome to Java Programming " + name);
    }

    // 4. Method with parameters and with return type.
    public static int Calculate(int x, int y) {
    return x + y;
    }

    // 5. Method Overloading.
    public static int Multiply(int x, int y) {
        return x * y;
    }

    // 6. Recursive Method.
    public static int Factorial(int n) {
        if (n == 1) {
            return 1;
        } else {
            return n * Factorial(n - 1);
        }
    }

    // 7. Method with return type.
    public static String abc() {
        System.out.println("abc Value: " + 69);
        return "KIRE CHULKAI TORE?";
    }

    // Main Method
    public static void main(String[] args) {
        System.out.println("\n====abc====");
        String xyz;
        xyz = abc();
        System.out.println(xyz);
        System.out.println(abc());

        System.out.println("\n====displayMessage====");
        displayMessage();

        System.out.println("\n====displayNumber====");
        System.out.println(displayNumber());

        System.out.println("\n====display====");
        display("Talha Jubayer");

        System.out.println("\n====Calculate====");
        System.out.println(Calculate(100, 200));

        System.out.println("\n====Multiply====");
        System.out.println(Multiply(100, 200));

        System.out.println("\n====Factorial====");
        System.out.println(Factorial(5));
    }
}
