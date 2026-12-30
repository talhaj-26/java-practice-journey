public class NIOMain {
    public static void main(String[] args) {

        NIOReadWrite fileService = new NIOReadWrite();

        // Write into file
        fileService.writeFile();

        // Read from file
        fileService.readFile();

    }
}
