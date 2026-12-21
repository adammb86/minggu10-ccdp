package before;

import java.util.ArrayList;
import java.util.List;

public class Logger {
    private List<String> baris = new ArrayList<>();

    public void tambah(String isi) {
        baris.add(isi);
        System.out.println("[LOG] " + isi);
    }

    public void cetakSemua() {
        System.out.println("Total baris log: " + baris.size());
    }
}
