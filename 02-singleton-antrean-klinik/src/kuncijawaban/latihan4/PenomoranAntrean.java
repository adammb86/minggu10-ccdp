package kuncijawaban.latihan4;

public class PenomoranAntrean implements SumberNomor {
    private int nomor = 0;

    private PenomoranAntrean() { }

    private static class Holder {
        static final PenomoranAntrean INSTANCE = new PenomoranAntrean();
    }

    public static PenomoranAntrean getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized String ambilNomor() {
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
