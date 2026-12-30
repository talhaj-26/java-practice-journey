import java.io.*;
public class ExceptionHandel {
    public static void main(String[] args) {
        System.out.println("\n=====----------Start the Program-------------=====");

        // // 1. Arithmetic Exception.
        // System.out.println("\n===== 1. Arithmetic Exception=====");
        // try {
        // int a = 10;
        // int x = 0;
        // System.out.println("Enter the value of a & x: ");
        // int result = a / x;
        // System.out.println("Result: " + result);
        // } catch (ArithmeticException e) {
        // System.out.println("ARITHMETIC EXCEPTION: " + e.getMessage());
        // }
        // System.out.println("After Catch block");

        // // 2. Null pointer Exception.
        // System.out.println("\n===== 2. Null Pointer Exception=====");
        // try {
        // String str = null;
        // System.out.println(str.length());
        // } catch (NullPointerException e) {
        // System.out.println("\nNULL POINTER EXCEPTION: " + e.getMessage());
        // }

        // // 3. Multiple Catch Example.
        // System.out.println("\n===== 3. Multiple Catch Example=====");
        // try {
        // int[] arr = { 1, 2, 3 };
        // System.out.println(arr[5]);
        // } catch (ArithmeticException e) {
        // System.out.println("ARITHMETIC EXCEPTION: " + e.getMessage());
        // } catch (ArrayIndexOutOfBoundsException e) {
        // System.out.println("ARRAY INDEX OUT OF BOUND EXCEPTION: " + e.getMessage());
        // } catch (Exception e) {
        // System.out.println("EXCEPTION: " + e.getMessage());
        // }

        // // 4. Number Format Exception.
        // System.out.println("\n===== 4. Number Format Exception=====");
        // try {
        // String str = "xyz";
        // int num = Integer.parseInt(str) + 100;
        // System.out.println("Number: " + num);
        // } catch (NumberFormatException e) {
        // System.out.println("NUMBER FORMAT EXCEPTION: " + e.getMessage());
        // }

        // // 5. File Not Found Exception.
        // System.out.println("\n===== 5. File Not Found Exception=====");
        // try {
        // FileReader file = new FileReader("xyz.txt");
        // System.out.println("File opened successfully.");
        // } catch (java.io.FileNotFoundException e) {
        // System.out.println("FILE NOT FOUND EXCEPTION: " + e.getMessage());
        // }

        // // 6. IO Exception.
        // System.out.println("\n===== 6. IO Exception=====");
        // try {
        // FileWriter fw = new FileWriter("test.txt");
        // fw.write("Hello Java");
        // fw.close();
        // System.out.println("File written successfully.");
        // } catch (IOException e) {
        // System.out.println("Input/Output Exception: " + e.getMessage());
        // } catch (Exception e) {
        // System.out.println("Something went wrong: " + e.getMessage());
        // } finally {
        // System.out.println("Finally block executed.");
        // }

        // 7. Custom Exception Method (throwing exception).
        System.out.println("\n===== 7. Custom Exception Method (throwing exception)=====");
        try {
            checkAge(15);
        } catch (ArithmeticException e) {
            System.out.println("ARITHMETIC EXCEPTION: " + e.getMessage());
        } finally {
            System.out.println("Normal Execution.");
        }

        // 8. Throws Keyword.
        System.out.println("\n===== 8. Throws Keyword=====");
        try {
            readFile();
        } catch (IOException e) {
            System.out.println("INPUT/OUTPUT EXCEPTION: " + e.getMessage());
        }

        System.out.println("\n=====----------End the Program---------=====");
    }











    // 7. Custom Exception Method (throwing exception).
    static void checkAge(int age) {
        if (age < 18) {
            throw new ArithmeticException("\nYou are not eligible to vote.");
        } else {
            System.out.println("You are eligible to vote.");
        }
    }

    // 8. Throws Keyword.
    static void readFile() throws IOException {
        FileReader file = new FileReader("\nxyz.txt");
        System.out.println("File opened successfully.");
        file.close();
    }
}
