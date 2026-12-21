package threadsafety;

import java.util.concurrent.CountDownLatch;

public class ConcurrencyDemo {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch mulai = new CountDownLatch(1);
        Thread[] threads = new Thread[5];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                try {
                    mulai.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                for (int j = 0; j < 20; j++) {
                    SyncLogger.getInstance().tambah("log ke-" + j);
                }
            });
            threads[i].start();
        }
        mulai.countDown();
        for (Thread t : threads) {
            t.join();
        }
        System.out.println("5 komponen x 20 baris log = 100 baris");
        SyncLogger.getInstance().cetakSemua();
    }
}
