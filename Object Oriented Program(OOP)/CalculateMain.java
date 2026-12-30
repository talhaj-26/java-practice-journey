public class CalculateMain {
    public static void main(String[] args) {

        Calculator result = new Calculator();

        System.out.println("\n");

        System.out.println("Addition of two integers: " + result.add(10, 20));
        System.out.println("Addition of three integers: " + result.add(10, 20, 30));
        System.out.println("Multiplication of two doubles: " + result.add(10.5, 20.5));
        System.out.println("Subtraction and addition of three doubles: " + result.add(10.5, 20.5, 30.5));
    }
}
