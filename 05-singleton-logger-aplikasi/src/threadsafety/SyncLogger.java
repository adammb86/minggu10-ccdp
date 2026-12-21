package threadsafety;

import java.util.ArrayList;
import java.util.List;

public class SyncLogger {
    private final List<String> baris = new ArrayList<>();

    private SyncLogger() { }

    private static class Holder {
        static final SyncLogger INSTANCE = new SyncLogger();
    }

    public static SyncLogger getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized void tambah(String isi) {
        baris.add(isi);
    }

    public synchronized void cetakSemua() {
        System.out.println("Total baris log: " + baris.size());
    }
}
