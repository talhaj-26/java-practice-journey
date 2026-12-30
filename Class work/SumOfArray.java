public class SumOfArray {
    public static void main(String[] args) {
        // 2. Print an Array and Sum of the array elements.

        // Declare and initialize array
        int[] numbers = { 10, 20, 30,};
        int sum = 0;

        System.out.println("\n====== Array Elements: ======");

        // Print array elements and calculate sum (use for each loop)
        for (int number : numbers) {
            System.out.println(number + " ");
            sum = sum + number;
        }

        // Print total sum
        System.out.println("\nSum of Array Elements = " + sum);
    }
}
