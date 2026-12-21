package singleton.after;

import model.Buku;

public class LateFeeCalculator {
    private final LibraryConfig config = LibraryConfig.getInstance();

    public double hitung(Buku buku, int hariTerlambat) {
        return buku.getHarga() * config.getFineRate() * hariTerlambat;
    }
}
