public class Multithread extends Thread {

    // run method
    @Override
    public void run() {

        // for loop
        for (int i = 1; i <= 5; i++) {

            System.out.println(getName() + " : " + i);

            // Try block
            try {

                Thread.sleep(500);

            } catch (InterruptedException e) {

                System.out.println(" Error : " + e.getMessage());

            }
        }
    }
}
