import java.util.*;

public class EmailClass7 {
    public static void main(String[] args) {

        // Retrieve Email address from a text field and validate whether “@” & "."
        // symbol available or not.
        System.out.println(
                "\n==========Retrieve Email address from a text field and validate whether “@” symbol available or not==========");
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter your email address: ");
        String email = scanner.nextLine();

        if (email.contains("@") && email.contains(".")) {
            System.out.println("\nThe email address is valid");
        } else {
            System.out.println("\nThe email address is invalid");
        }

        scanner.close();
    }
}