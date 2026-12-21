package kuncijawaban.latihan1;

import java.time.LocalDate;

public class PenomoranAntrean {
    private int nomor = 0;
    private LocalDate tanggalTerakhir;

    private PenomoranAntrean() { }

    private static class Holder {
        static final PenomoranAntrean INSTANCE = new PenomoranAntrean();
    }

    public static PenomoranAntrean getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized String ambilNomor(LocalDate hari) {
        if (!hari.equals(tanggalTerakhir)) {
            tanggalTerakhir = hari;
            nomor = 0;
        }
        nomor++;
        return String.format("A-%03d", nomor);
    }

    public synchronized String nomorTerakhir() {
        if (nomor == 0) {
            return "belum ada";
        }
        return String.format("A-%03d", nomor);
    }
}
