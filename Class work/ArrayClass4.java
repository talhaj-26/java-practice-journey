import java.util.Arrays;
import java.util.Collections;

public class ArrayClass4 {
    public static void main(String[] args) {
        // 1. Array Creation.
        // Create an integer array of size [5]
        System.out.println("\n==========1. Array Creation==========");
        int[] marks = new int[5];
        // Default Values for int array [0]
        System.out.println("Default first value:" + marks[0]);
        // Assigning Values
        marks[0] = 10;
        marks[1] = 20;
        marks[2] = 30;
        marks[3] = 40;
        marks[4] = 50;
        System.out.println("\n========Print Array=========");
        System.out.println(Arrays.toString(marks));
        System.out.println("\n========Loop Through Array=========");
        // Loop Through Array
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Index:" + i + "=" + marks[i]);
        }
        System.out.println("\n========Enhanced For Loop=========");
        for (int i : marks) {
            System.out.println(i);
        }
        System.out.println("\n========Normal assigning values print=========");
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        // // 2.Update Array.
        System.out.println("\n==========2. Update Array==========");
        marks[0] = 100;
        marks[1] = 200;
        marks[2] = 300;
        marks[3] = 400;
        marks[4] = 500;
        System.out.println(Arrays.toString(marks));

        // 3. Array Length.
        System.out.println("\n==========3. Array Length==========");
        System.out.println("Array Length: " + marks.length);

        // // 4. String Array.
        System.out.println("\n==========4. String Array==========");
        String[] names = new String[5];
        names[0] = "Talha";
        names[1] = "Jubayer";
        names[2] = "Talha";
        names[3] = "Jubayer";
        names[4] = "Talha";
        System.out.println(Arrays.toString(names));

        // // 5. Sum of Array.
        System.out.println("\n==========5. Sum of Array==========");
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];
        }
        System.out.println("Sum of Array: " + sum);
        for (int i : marks) {
            sum = sum + i;
        }
        System.out.println("Sum of Array: " + sum);

        // // 6. Max and Min values of Array.
        // 10, 50, 40, 20, 5, 9, 100.
        System.out.println("\n==========6. Max and Min values of Array==========");
        int[] marks2 = { 10, 50, 40, 20, 5, 9, 100 };
        int max = marks2[0];
        int min = marks2[0];
        for (int i = 0; i < marks2.length; i++) {
            if (marks2[i] > max) {
                max = marks2[i];
            }
            if (marks2[i] < min) {
                min = marks2[i];
            }
        }
        for (int i : marks2) {
            if (i > max) {
                max = i;
            }
            if (i < min) {
                min = i;
            }
        }
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);

        // 7. Sort Array.
        System.out.println("\n==========7. Sort Array==========");
        int[] sortArray = { 10, 50, 40, 20, 30, 100, 11, 60, 70, 80, 90 };
        Arrays.sort(sortArray);
        System.out.println(Arrays.toString(sortArray));

        System.out.println("\n=======Reverse Sort Array=======");
        Integer[] arr = { 9, 5, 7, 3, 1, 6, 8, 4, 2 };
        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println(Arrays.toString(arr));

        System.out.println("\n======Sorts index 1 to 5======");
        int[] sortIndex = { 10, 90, 40, 20, 70, 100, 11, 60, 30, 80, 50 };
        Arrays.sort(sortIndex, 1, 5);
        System.out.println(Arrays.toString(sortIndex));

        System.out.println("\n======Sorts String Arrays======");
        String[] names1 = { "Ali", "Sadia", "Mohammad", "Rakib", "Kamal", "Mamun" };
        Arrays.sort(names1);
        System.out.println(Arrays.toString(names1));
        System.out.println("\n======Custom comparator======");
        Arrays.sort(names1, (b, a) -> a.length() - b.length());
        System.out.println(Arrays.toString(names1));
        Arrays.sort(names1, (a, b) -> a.length() - b.length());
        System.out.println(Arrays.toString(names1));

        // 8. Use multithreading to sort an array.
        // Use an Babulsort algorithm.
        System.out.println("\n========8. Use multithreading to sort an array========");

        int[] arrA = { 5, 2, 9, 1, 3 };
        for (int arr1 : arrA) {
            for (int j = 0; j < arrA.length - 1; j++) {
                if (arrA[j] > arrA[j + 1]) {
                    int temp = arrA[j];
                    arrA[j] = arrA[j + 1];
                    arrA[j + 1] = temp;
                }
            }
        }
        for (int num : arrA) {
            System.out.println(num);
        }

        // 9. Binary Search.
        System.out.println("\n=======9. Binary Search=======");
        int position = Arrays.binarySearch(sortArray, 60);
        System.out.println(position);

        // 10. Copy Array.
        System.out.println("\n=====10. Copy Array=====");
        int[] abc = { 5, 2, 7, 9, 3, 4, 6 };
        int[] lmn = Arrays.copyOf(abc, abc.length);

        abc[0] = 100;
        lmn[1] = 200;

        System.out.println("abc = " + Arrays.toString(abc));
        System.out.println("lmn = " + Arrays.toString(lmn));

        // 11. Reverse Array.
        System.out.println("\n=====11. Reverse Array=====");
        int[] xyz = { 5, 6, 7, 1, 5, 3, 4 };
        // Use loop.
        int[] reversedArray = new int[xyz.length];
        for (int i = xyz.length - 1, j = 0; i >= 0; i--, j++) {
            reversedArray[j] = xyz[i];
        }
        System.out.println("Reversed Array: " + Arrays.toString(reversedArray));

        // 12. Multi_dimensional Array.
        System.out.println("\n=====12. Multi-dimensional Array=====");
        int[][] matrix = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };
        System.out.println("\n===2D Array===");
        for (int[] matrix1 : matrix) {
            // Use for each loop.
            for (int num : matrix1) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
        System.out.println(Arrays.deepToString(matrix));
    }
}
