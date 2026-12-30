import java.io.*;
import java.nio.charset.StandardCharsets;
public class FileWriterExample {

    // Write Method.
    public static void writeFile() {
        try {
            String filePath = "F:\\JAVA - 71\\Web Development\\JAVA\\My Project\\ABC\\Newfile.txt";
            File file = new File(filePath);

            if (file.getParentFile() != null && !file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }

            FileWriter writer = new FileWriter(file, StandardCharsets.UTF_8, true);
            // FileWriter writer = new FileWriter("D:\\JAVA - 71\\filewriter.txt");

            writer.write("Welcome to java file writer. \nWe are learning java file writer.\n");
            writer.write(
                    "This file is created using FileWriter class. \nThen we read this file using FileReader class.");
            writer.write("\nসরাসরি ফাইলে বসিয়ে দিতে পারেন。");
            writer.close();

            System.out.println("File written successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read Method.
    public static void readFile() {
        try {
            FileReader reader = new FileReader("F:\\JAVA - 71\\Web Development\\JAVA\\My Project\\ABC\\Newfile.txt", StandardCharsets.UTF_8);
            // FileReader reader = new FileReader("D:\\JAVA - 71\\filewriter.txt");

            int Character;
            while ((Character = reader.read()) != -1) {
                System.out.print((char) Character);
            }

            reader.close();

        } catch (IOException e) {
            {
                e.printStackTrace();
            }
        }
    }

    // Main Method.
    public static void main(String[] args) {
        // writeFile();
        readFile();
    }
}
