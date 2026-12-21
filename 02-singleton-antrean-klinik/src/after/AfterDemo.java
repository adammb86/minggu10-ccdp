package after;

import model.Pasien;

public class AfterDemo {
    public static void main(String[] args) {
        Pasien andi = new Pasien("Andi");
        Pasien budi = new Pasien("Budi");
        Pasien citra = new Pasien("Citra");
        LoketPendaftaran loketA = new LoketPendaftaran("A");
        LoketPendaftaran loketB = new LoketPendaftaran("B");
        loketA.daftar(andi);
        loketB.daftar(budi);
        loketA.daftar(citra);
        new PapanDisplay().tampilkan();
        System.out.println("Same object? " + (PenomoranAntrean.getInstance() == PenomoranAntrean.getInstance()));
    }
}
