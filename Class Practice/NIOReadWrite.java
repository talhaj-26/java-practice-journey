import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class NIOReadWrite {

    // Write data into file
    public void writeFile() {

        Path path = Paths.get("student.txt");

        String data = """
                ID     : 1295661
                Name   : Talha Jubayer
                Course : Java
                Status : চলোমান।
                """;

        try {
            Files.writeString(
                    path,
                    data,
                    StandardCharsets.UTF_8);
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }

    }

    // Read data from file
    public void readFile() {

        Path path = Paths.get("student.txt");

        try {
            String content = Files.readString(
                    path,
                    StandardCharsets.UTF_8);

            System.out.println("\n===== File Read Successfully =====");
            System.out.println(content);

        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}
