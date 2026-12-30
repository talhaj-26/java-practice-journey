public class RunnableExample {

    // main method
    public static void main(String[] args) {
        // Runnable interface
        // Thead t = new Thread(new RunnableTask());
        Runnable r = new RunnableTask();
        Thread t = new Thread(r);
        t.setName("Runnable-Thread");
        t.start();

        System.out.println("Main Thread Finished");
    }
}

// Runnable class
class RunnableTask implements Runnable {
    // run method
    @Override
    public void run() {
        // thread execution
        for (int i = 1; i <= 10; i++) {
            System.out.println(
                    Thread.currentThread().getName()
                            + " : "
                            + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
