package injection;

import model.Pasien;

public class LoketPendaftaran {
    private final String nama;
    private final PenomoranAntrean penomoran;

    public LoketPendaftaran(String nama, PenomoranAntrean penomoran) {
        this.nama = nama;
        this.penomoran = penomoran;
    }

    public String daftar(Pasien p) {
        String nomor = penomoran.ambilNomor();
        System.out.println("Loket " + nama + ": " + p.getNama() + " mendapat nomor " + nomor);
        return nomor;
    }
}
