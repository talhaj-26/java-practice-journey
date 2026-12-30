import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BinaryIO {

    // Write Binary File
    public static void ReadWriteFile(String sourceFile, String destinationFile) {

        try {

            BufferedInputStream bis = new BufferedInputStream(new FileInputStream(sourceFile));
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(destinationFile));

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
            }

            bis.close();
            bos.flush();
            bos.close();

            System.out.println("\n====== File Copied Successfully =======");

        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("File Read and Write Process Completed.");
        }
    }

    // // Read Binary File
    // public static void readFile(String fileName) {

    // try {

    // BufferedInputStream bis = new BufferedInputStream(new
    // FileInputStream(fileName));
    // byte[] buffer = new byte[1024];
    // int bytesRead;

    // while ((bytesRead = bis.read(buffer)) != -1) {
    // System.out.println(new String(buffer, 0, bytesRead, StandardCharsets.UTF_8));
    // }

    // System.out.println("\n====== File Read Successfully =======");

    // bis.close();

    // } catch (IOException e) {
    // System.out.println("Error : " + e.getMessage());
    // }
    // }
}
