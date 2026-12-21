package before;

import model.Rupiah;
import model.UkuranPizza;

public class Pizza {
    private final String pemesan;
    private final UkuranPizza ukuran;
    private final String rotiTepi;
    private final int jumlahTopping;
    private final boolean extraKeju;
    private final String catatan;
    private final String kodePromo;
    private final long total;

    public Pizza(String pemesan, UkuranPizza ukuran, String rotiTepi, int jumlahTopping, boolean extraKeju, String catatan, String kodePromo) {
        this.pemesan = pemesan;
        this.ukuran = ukuran;
        this.rotiTepi = rotiTepi;
        this.jumlahTopping = jumlahTopping;
        this.extraKeju = extraKeju;
        this.catatan = catatan;
        this.kodePromo = kodePromo;
        this.total = ukuran.getHarga() + jumlahTopping * 12000 + (extraKeju ? 10000 : 0);
    }

    public String toString() {
        String s = "Pizza " + pemesan + ": " + ukuran + ", roti " + rotiTepi + ", " + jumlahTopping + " topping, extra keju " + (extraKeju ? "ya" : "tidak") + ", total " + Rupiah.format(total);
        if (!catatan.isEmpty()) {
            s = s + ", catatan: " + catatan;
        }
        return s;
    }
}
