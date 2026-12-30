import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class ReadWriteIO {

    // copy file method
    public static void copyFile(String source, String destination) {

        try {

            Files.copy(
                    Path.of(source),
                    Path.of(destination),
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("\n======= File copied successfully =======");

        } catch (IOException e) {

            System.out.println("Error : " + e.getMessage());

        } finally {

            System.out.println("======= Read and Write completed =======");

        }
    }
}
