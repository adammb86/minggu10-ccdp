package concurrency;

import after.PenomoranAntrean;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class ConcurrencyDemo {
    public static void main(String[] args) throws InterruptedException {
        List<String> hasil = Collections.synchronizedList(new ArrayList<String>());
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
                    hasil.add(PenomoranAntrean.getInstance().ambilNomor());
                }
            });
            threads[i].start();
        }
        mulai.countDown();
        for (Thread t : threads) {
            t.join();
        }
        int unik = new HashSet<String>(hasil).size();
        System.out.println("5 loket x 20 pasien = 100 nomor");
        System.out.println("Nomor unik: " + unik);
        System.out.println("Nomor ganda: " + (hasil.size() - unik));
    }
}
