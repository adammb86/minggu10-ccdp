package kuncijawaban.latihan3;

public class PenomoranTanpaSync {
    private int nomor = 0;

    private PenomoranTanpaSync() { }

    private static class Holder {
        static final PenomoranTanpaSync INSTANCE = new PenomoranTanpaSync();
    }

    public static PenomoranTanpaSync getInstance() {
        return Holder.INSTANCE;
    }

    public String ambilNomor() {
        int n = nomor;
        Thread.yield();
        nomor = n + 1;
        return String.format("A-%03d", nomor);
    }
}
