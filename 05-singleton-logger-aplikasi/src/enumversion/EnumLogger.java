package enumversion;

import java.util.ArrayList;
import java.util.List;

public enum EnumLogger {
    INSTANCE;

    private final List<String> baris = new ArrayList<>();

    public void tambah(String isi) {
        baris.add(isi);
        System.out.println("[LOG] " + isi);
    }

    public void cetakSemua() {
        System.out.println("Total baris log: " + baris.size());
    }
}
