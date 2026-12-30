import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileReadWriteNIO {

    public static void main(String[] args) {

        try {
            // Create file path
            Path path = Path.of("student.txt");

            // Write data to file
            Files.writeString(path, """
                    Name: Talha
                    ID: 1295661
                    Course: Java""");

            // Read data from file
            String data = Files.readString(path);

            // Display file content
            System.out.println("\n===== File Content =====");
            System.out.println(data);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}