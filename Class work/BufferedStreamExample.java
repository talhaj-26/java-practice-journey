import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BufferedStreamExample {

    public static void readWrite() {
        String source = "F:\\JAVA - 71\\Software\\netbeans-27-bin.zip";
        String destination = "F:\\JAVA - 71\\Web Development\\netbeans27bin.zip";

        long stratTime = System.nanoTime();
        long count = 0;

        try {
            BufferedInputStream bis = new BufferedInputStream(
                    new FileInputStream(source));

            BufferedOutputStream bos = new BufferedOutputStream(
                    new FileOutputStream(destination));

            byte[] buffer = new byte[256 * 1024];
            int bytesRead;

            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
                count++;
            }

            bos.flush();

            bis.close();
            bos.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        long endTime = System.nanoTime();

        System.out.println("===========================================");
        System.out.println("File copied successfully.");
        System.out.println("Execution time: " + (endTime - stratTime) / 1000000 + " ms");

        System.out.println("Number of loop iterations: " + count);
        System.out.println("Number of bytes copied: " + (count*(256 * 1024)));
    }

    public static void main(String[] args) {
        readWrite();
    }
}
