public class SumOf2dArray{
    public static void main(String[] args) {

        // 3. Print an 2D Array and Sum of the Array elements.

        // Declare and initialize 2D array
        int[][] numbers2D = {
            { 1, 2, 3 },
            { 4, 5, 6 },
            { 7, 8, 9 }
        };
        int sum2D = 0;

        System.out.println("\n====== 2D Array Elements: ======");

        // Print 2D array elements and calculate sum (use for each loop)
        for (int[] row : numbers2D) {
            for (int number : row) {
                System.out.print(number + "  ");
                sum2D = sum2D + number;
            }
            System.out.println();
        }

        // Print total sum
        System.out.println("\nSum of 2D Array Elements = " + sum2D);
    }
}
