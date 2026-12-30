import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ByteIOExample {

    private final static String FILE_NAME = "byteData.bin";

    // Write bytes
    public static void write(){
        try{
            FileOutputStream fos = new FileOutputStream(FILE_NAME);
            fos.write(84);
            fos.write(65);
            fos.write(76);
            fos.write(72);
            fos.write(65);

            System.out.println("File written successfully.");
        }catch (Exception e){
            System.out.println(e);
        }
    }

    // Reader bytes
    public static void read(){
        try{
            FileInputStream fis = new FileInputStream(FILE_NAME);
            int data;
            while ((data = fis.read()) != -1){
                System.out.println(data + " -> " + (char)data);
            }

            System.out.println(data);
        }catch (Exception e){
            System.out.println(e);
        }
    }

    // Main method
    public static void main(String[] args) {
        write();
        read();
    }
}
