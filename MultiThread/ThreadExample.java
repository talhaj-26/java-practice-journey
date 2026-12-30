public class ThreadExample {

    // main method
    public static void main(String[] args) {

        // Thread 1
        SingleThread st = new SingleThread();
        st.setName("Thread 1");
        st.start();

        // Thread 2
        SingleThread st2 = new SingleThread();
        st2.setName("Thread 2");
        st2.start();

        // main thread execution
        for (int i = 1; i <= 5; i++) {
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

// Thread class
class SingleThread extends Thread {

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
