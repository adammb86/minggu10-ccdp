package before;

import model.Pasien;

public class LoketPendaftaran {
    private final String nama;
    private final PenomoranAntrean penomoran = new PenomoranAntrean();

    public LoketPendaftaran(String nama) {
        this.nama = nama;
    }

    public String daftar(Pasien p) {
        String nomor = penomoran.ambilNomor();
        System.out.println("Loket " + nama + ": " + p.getNama() + " mendapat nomor " + nomor);
        return nomor;
    }
}
