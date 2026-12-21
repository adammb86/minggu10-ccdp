package kuncijawaban.latihan3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class Latihan3Demo {
    public static void main(String[] args) throws InterruptedException {
        for (int i = 1; i <= 5; i++) {
            int unik = jalankan();
            System.out.println("Percobaan " + i + ": 100 nomor, " + unik + " unik");
        }
        System.out.println("Tanpa synchronized, jumlah unik bisa kurang dari 100 dan berbeda setiap kali dijalankan.");
    }

    private static int jalankan() throws InterruptedException {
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
                    hasil.add(PenomoranTanpaSync.getInstance().ambilNomor());
                }
            });
            threads[i].start();
        }
        mulai.countDown();
        for (Thread t : threads) {
            t.join();
        }
        return new HashSet<String>(hasil).size();
    }
}
