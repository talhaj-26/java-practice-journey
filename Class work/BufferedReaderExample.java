import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class BufferedReaderExample {

    // // Write Method.
    // public static void writeFile() {
    // try {
    // String filePath = "F:\\JAVA - 71\\Web Development\\JAVA\\My
    // Project\\ABC\\Newfile.txt";
    // File file = new File(filePath);

    // if (file.getParentFile() != null && !file.getParentFile().exists()) {
    // file.getParentFile().mkdirs();
    // }
    // // BufferedWriter writer = new BufferedWriter(
    // // new OutputStreamWriter(
    // // new FileOutputStream("filewriter.txt"),
    // // StandardCharsets.UTF_8));

    // BufferedWriter writer = new BufferedWriter(
    // new FileWriter(file, StandardCharsets.UTF_8, true));

    // writer.write("Java BufferedWriter");
    // writer.newLine();
    // writer.write("Fast Writting Example");
    // writer.newLine();
    // writer.write("প্রতিটি Entity-এর আলাদা Responsibility থাকবে।");
    // writer.newLine();
    // writer.close();

    // System.out.println("File written successfully.");
    // } catch (IOException e) {
    // e.printStackTrace();
    // }
    // }

    // // Read Method.
    // public static void readFile() {
    // try {
    // String filePath = "F:\\JAVA - 71\\Web Development\\JAVA\\My
    // Project\\ABC\\Newfile.txt";
    // BufferedReader reader = new BufferedReader(
    // new FileReader(filePath, StandardCharsets.UTF_8));
    // String line;
    // while ((line = reader.readLine()) != null) {
    // System.out.println(line);
    // }
    // reader.close();
    // System.out.println("File read successfully.");
    // } catch (IOException e) {
    // e.printStackTrace();
    // }
    // }

    // Q1. Transfer Newfile.txt file to output folder.
    // public static void copyFile() {
    // try {
    // BufferedWriter writer;
    // try (BufferedReader reader = new BufferedReader(
    // new FileReader("F:\\JAVA - 71\\Web Development\\JAVA\\My Project\\In
    // put\\abc.txt",
    // StandardCharsets.UTF_8))) {
    // writer = new BufferedWriter(
    // new FileWriter(
    // "F:\\JAVA - 71\\Web Development\\JAVA\\My Project\\Out put\\Talha.txt",
    // StandardCharsets.UTF_8));
    // String line;
    // while ((line = reader.readLine()) != null) {
    // writer.write(line);
    // writer.newLine();
    // }
    // }
    // writer.close();

    // } catch (IOException e) {
    // e.printStackTrace();
    // }
    // }

    // Q2. Copy file using NIO.
    public static void copyFileNIO() {
        try {
            Path source = Path.of("F:\\JAVA - 71\\Web Development\\JAVA\\My Project\\In put\\Cat.jpg");
            Path destination = Path.of("F:\\JAVA - 71\\Web Development\\JAVA\\My Project\\Out put\\LionMother.jpg");

            // // Read the whole file.
            // String text = Files.readString(
            // source,
            // StandardCharsets.UTF_8);
            // System.out.println(text);
            // text += "\nHello Bangladesh";

            // // Write the whole file.
            // Files.writeString(
            // destination,
            // text,
            // StandardCharsets.UTF_8);

            Files.copy(
                    source,
                    destination,
                    StandardCopyOption.COPY_ATTRIBUTES,
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("File copied successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Main Method.
    public static void main(String[] args) {
        // writeFile();
        // readFile();
        // copyFile();
        copyFileNIO();
    }
}
