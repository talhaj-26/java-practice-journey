public class Two_Dimensional {
    public static void main(String[] args) {

        // 7. Two Dimensional Array.

        // Store the values in 2D array.
        int[][] arr = {
                { 1, 99, 91, 11, 44 },
                { 0, 10, 9, 9, 11 },
                { 3, 23, 21, 5, 20 },
                { 13, 4, 45, 66, 33 },
                { 11, 0, 1, 20, 56 },
        };

        // Print Original 2D array without sorting.
        System.out.println("\n====Original 2D array: ====");
        for (int[] arr1 : arr) {
            for (int is : arr1) {
                System.out.print(is + "\t");
            }
            System.out.println();
        }

        // Bubble Sort the 2D array
        for (int[] arr1 : arr) {
            for (int i = 0; i < arr1.length - 1; i++) {
                for (int j = 0; j < arr1.length - i - 1; j++) {
                    if (arr1[j] > arr1[j + 1]) {
                        // Swap the elements
                        int temp = arr1[j];
                        arr1[j] = arr1[j + 1];
                        arr1[j + 1] = temp;
                    }
                }
            }
        }

        // Print the bubble sorted 2D array
        System.out.println("\n====Bubble sorted 2D array: =====");
        for (int[] arr1 : arr) {
            for (int j = 0; j < arr1.length; j++) {
                System.out.print(arr1[j] + "\t");
            }
            System.out.println();
        }
    }
}
