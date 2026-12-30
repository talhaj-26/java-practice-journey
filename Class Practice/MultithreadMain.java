public class MultithreadMain {
    public static void main(String[] args) {

        Multithread t1 = new Multithread();
        Multithread t2 = new Multithread();

        System.out.println("\n======= Multithreading Start  =======");

        // set name
        t1.setName("Thread-1");
        t2.setName("Thread-2");

        // start
        t1.start();
        t2.start();
    }
}
