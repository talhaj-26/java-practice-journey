public class Recursion {
    public static void main(String[] args) {

        int val = power(2, 5);
        System.out.println("\n" + val);
    }

    public static int power(int a, int b) {
        if (b == 0) {
            return 1;
        }
        return a * power(a, b - 1);
    }
}