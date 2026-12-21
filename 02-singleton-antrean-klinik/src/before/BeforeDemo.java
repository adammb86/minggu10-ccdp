package before;

import model.Pasien;

public class BeforeDemo {
    public static void main(String[] args) {
        Pasien andi = new Pasien("Andi");
        Pasien budi = new Pasien("Budi");
        Pasien citra = new Pasien("Citra");
        LoketPendaftaran loketA = new LoketPendaftaran("A");
        LoketPendaftaran loketB = new LoketPendaftaran("B");
        String nA = loketA.daftar(andi);
        String nB = loketB.daftar(budi);
        loketA.daftar(citra);
        new PapanDisplay().tampilkan();
        if (nA.equals(nB)) {
            System.out.println("Bug: Andi dan Budi mendapat nomor yang sama!");
        }
    }
}
