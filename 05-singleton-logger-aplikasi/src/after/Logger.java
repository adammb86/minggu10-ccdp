package after;

import java.util.ArrayList;
import java.util.List;

public class Logger {
    private List<String> baris = new ArrayList<>();

    // (1) constructor private
    private Logger() { }

    // (2) satu field static
    private static Logger instance;

    // (3) satu pintu akses
    public static Logger getInstance() {
        // (4) dibuat saat pertama dipakai
        if (instance == null) instance = new Logger();
        return instance;
    }

    public void tambah(String isi) {
        baris.add(isi);
        System.out.println("[LOG] " + isi);
    }

    public void cetakSemua() {
        System.out.println("Total baris log: " + baris.size());
    }
}
