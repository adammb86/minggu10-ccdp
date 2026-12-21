package singleton.before;

import model.Buku;

public class LateFeeCalculator {
    private final LibraryConfig config = new LibraryConfig();

    public double hitung(Buku buku, int hariTerlambat) {
        return buku.getHarga() * config.getFineRate() * hariTerlambat;
    }
}
