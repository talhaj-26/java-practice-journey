import java.util.Arrays;

public class AscDesc {
    public static void main(String[] args) {

        // 6. Array Sorting ascending or descending order.
        System.out.println("\n========== Array Sorting ascending or descending order==========");

        int[] arr = { 3, 5, 9, 7, 2, 1, 8, 4, 6 };

        // show un-sorted array.
        System.out.println("\nUnsorted Array: " + Arrays.toString(arr));

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("\nAscending Order: ");

        // printing sorted array.
        for (int i : arr) {
            System.out.print(i + " ");
        }
        // System.out.println("\nAscending Order: " + Arrays.toString(arr));

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("\nDescending Order: ");

        // printing sorted array.
        for (int i : arr) {
            System.out.print(i + " ");
        }
        // System.out.println("\nDescending Order: " + Arrays.toString(arr));
    }
}
