package after;

public class PenomoranAntrean {
    private int nomor = 0;

    // (1) constructor private
    private PenomoranAntrean() { }

    // (2)(4) satu field static, dibuat saat pertama dipakai
    private static class Holder {
        static final PenomoranAntrean INSTANCE = new PenomoranAntrean();
    }

    // (3) satu pintu akses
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
