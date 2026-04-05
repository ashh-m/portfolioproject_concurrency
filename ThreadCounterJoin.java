import java.util.concurrent.CountDownLatch;

public class ThreadCounterJoin {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        Thread upThread = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                System.out.println("Up: " + i);
            }
            latch.countDown();
        });

        Thread downThread = new Thread(() -> {
            try {
                latch.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            for (int i = 20; i >= 0; i--) {
                System.out.println("Down: " + i);
            }
        });

        upThread.start();
        downThread.start();

        upThread.join();
        downThread.join();
    }
}