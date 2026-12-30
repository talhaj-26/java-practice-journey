public class LamdaThreadExample {
    public static void main(String[] args) {
        // Thread t = new Thread();
        // Runnable r = new Runnable();


        Thread t = new Thread(() -> {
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
        });

        Thread t2 = new Thread(() -> {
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
        });

        t.setName("Lambda-Thread");
        t.start();

        t2.setName("Lambda 2-Thread");
        t2.start();
    }
}
