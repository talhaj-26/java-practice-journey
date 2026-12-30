public class IOMain {
    public static void main(String[] args) {

        // copy file method call
        String source = "Cat.jpg";
        String destination = "Cat_Copy.jpg";

        ReadWriteIO.copyFile(source, destination);
    }

}
