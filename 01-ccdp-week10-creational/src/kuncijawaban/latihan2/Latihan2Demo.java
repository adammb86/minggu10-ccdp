package kuncijawaban.latihan2;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class Latihan2Demo {
    public static void main(String[] args) throws InterruptedException {
        uji("DclConfig", () -> DclConfig.getInstance(), DclConfig.CREATED, "");
    }

    private static void uji(String nama, Runnable panggil, AtomicInteger counter, String catatan) throws InterruptedException {
        CountDownLatch mulai = new CountDownLatch(1);
        Thread[] threads = new Thread[100];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                try {
                    mulai.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                panggil.run();
            });
            threads[i].start();
        }
        mulai.countDown();
        for (Thread t : threads) {
            t.join();
        }
        System.out.println(nama + " objects created: " + counter.get() + catatan);
    }
}
