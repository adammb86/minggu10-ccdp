package injection;

import model.Pasien;

public class InjectionDemo {
    public static void main(String[] args) {
        Pasien andi = new Pasien("Andi");
        Pasien budi = new Pasien("Budi");
        Pasien citra = new Pasien("Citra");
        PenomoranAntrean penomoran = new PenomoranAntrean();
        LoketPendaftaran loketA = new LoketPendaftaran("A", penomoran);
        LoketPendaftaran loketB = new LoketPendaftaran("B", penomoran);
        PapanDisplay papan = new PapanDisplay(penomoran);
        loketA.daftar(andi);
        loketB.daftar(budi);
        loketA.daftar(citra);
        papan.tampilkan();
        System.out.println("Satu objek dibuat di main() lalu dikirim ke semua client");
    }
}
