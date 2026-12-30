import java.util.Arrays;
import java.util.Scanner;

public class ArrayLargestNumClass7 {
    public static void main(String[] args) {

        // Check the largest number from an array.
        System.out.println("\n==========Check the largest number from an array==========");

        // int[] num = {25, 80, 15, 100, 45, 70};
        // int Max = num[0];
        // int Min = num[0];
        // for (int nummax : num){
        //     if (nummax > Max){
        //         Max = nummax;
        //     }
        //     if (nummax < Min){
        //         Min = nummax;
        //     }
        // }
        // System.out.println("\nThe largest number is: " + Max);
        // System.out.println("\nThe smallest number is: " + Min);
    
    
        Scanner scan = new Scanner(System.in);

    System.out.println("\nPlease input comma separated numbers: ");
    String line = scan.nextLine();
    String[] arr = line.split(",");
    System.out.println("\nThe array: " + Arrays.toString(arr));

    int Max = Integer.parseInt(arr[0].trim());
    int Min = Integer.parseInt(arr[0].trim());

    for (String str : arr){
        int val = Integer.parseInt(str.trim());
        if (val > Max){
            Max = val;
        }
        if (val < Min){
            Min = val;
        }
    }
    System.out.println("\nThe largest number is: " + Max);
    System.out.println("\nThe smallest number is: " + Min);
    }
    }
