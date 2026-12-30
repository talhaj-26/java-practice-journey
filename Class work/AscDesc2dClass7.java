public class AscDesc2dClass7 {
    public static void main(String[] args) {

        // 2d Array Sorting ascending or descending order.
        System.out.println("\n==========2d Array Sorting ascending or descending order==========");
        int[][] arr = {
            { 2, 1, 3 },
            { 5, 6, 4 },
            { 9, 7, 8 }
        };

        // show un-sorted array.
        // System.out.println("\nUnsorted Array: ");
        // for (int[] arr1 : arr) {
        //     for (int j = 0; j < arr1.length; j++) {
        //         System.out.print(arr1[j] + " ");
        //     }
        //     System.out.println();
        // }

        for (int[] arr1 : arr) {
            for (int j = 0; j < arr1.length; j++) {
                for (int k = j + 1; k < arr1.length; k++) {
                    if (arr1[j] > arr1[k]) {
                        int temp = arr1[j];
                        arr1[j] = arr1[k];
                        arr1[k] = temp;
                    }
                }
            }
        }
        System.out.println("\nAscending Order: ");

        for (int[] arr1 : arr) {
            for (int j = 0; j < arr1.length; j++) {
                System.out.print(arr1[j] + " ");
            }
            System.out.println();
        }

        for (int[] arr1 : arr) {
            for (int j = 0; j < arr1.length; j++) {
                for (int k = j + 1; k < arr1.length; k++) {
                    if (arr1[j] < arr1[k]) {
                        int temp = arr1[j];
                        arr1[j] = arr1[k];
                        arr1[k] = temp;
                    }
                }
            }
        }
        System.out.println("\nDescending Order: ");

        for (int[] arr1 : arr) {
            for (int j = 0; j < arr1.length; j++) {
                System.out.print(arr1[j] + " ");
            }
            System.out.println();
        }
    }
}
