public class TwoDimensionalArray {

    public static void main(String[] args) {

        int[][] arr = {
                { 1, 99, 91, 11, 44 },
                { 0, 10, 9, 9, 11 },
                { 3, 23, 21, 5, 20 },
                { 13, 4, 45, 66, 33 },
                { 11, 0, 1, 20, 56 }
        };

        // Bubble short using for each.
        for (int[] arr1 : arr) {
            for (int i = 0; i < arr1.length - 1; i++) {
                for (int j = 0; j < arr1.length - i - 1; j++) {
                    if (arr1[j] > arr1[j + 1]) {
                        int temp = arr1[j];
                        arr1[j] = arr1[j + 1];
                        arr1[j + 1] = temp;
                    }
                }
            }
        }

        // Print the array
        System.out.println("\n===========Sorted array:===========");
        for (int[] arr1 : arr) {
            for (int j = 0; j < arr1.length; j++) {
                System.out.print(arr1[j] + " ");
            }
            System.out.println();
        }
    }
}
