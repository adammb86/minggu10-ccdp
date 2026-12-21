package singleton.threadsafety;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadSafetyDemo {
    public static void main(String[] args) throws InterruptedException {
        uji("LazyConfig", () -> LazyConfig.getInstance(), InstanceCounter.LAZY, " (may differ each run)");
        uji("SynchronizedConfig", () -> SynchronizedConfig.getInstance(), InstanceCounter.SYNC, "");
        uji("HolderConfig", () -> HolderConfig.getInstance(), InstanceCounter.HOLDER, "");
        uji("EnumConfig", () -> EnumConfig.INSTANCE.getFineRate(), InstanceCounter.ENUM, "");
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
