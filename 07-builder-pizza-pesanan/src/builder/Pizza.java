package builder;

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

    // (4) constructor produk tidak public, hanya PizzaBuilder yang memakai
    Pizza(String pemesan, UkuranPizza ukuran, String rotiTepi, int jumlahTopping, boolean extraKeju, String catatan, String kodePromo, long total) {
        this.pemesan = pemesan;
        this.ukuran = ukuran;
        this.rotiTepi = rotiTepi;
        this.jumlahTopping = jumlahTopping;
        this.extraKeju = extraKeju;
        this.catatan = catatan;
        this.kodePromo = kodePromo;
        this.total = total;
    }

    public String getPemesan() {
        return pemesan;
    }

    public UkuranPizza getUkuran() {
        return ukuran;
    }

    public String getRotiTepi() {
        return rotiTepi;
    }

    public int getJumlahTopping() {
        return jumlahTopping;
    }

    public boolean isExtraKeju() {
        return extraKeju;
    }

    public String getCatatan() {
        return catatan;
    }

    public String getKodePromo() {
        return kodePromo;
    }

    public long getTotal() {
        return total;
    }

    public String toString() {
        String s = "Pizza " + pemesan + ": " + ukuran + ", roti " + rotiTepi + ", " + jumlahTopping + " topping, extra keju " + (extraKeju ? "ya" : "tidak") + ", total " + Rupiah.format(total);
        if (!catatan.isEmpty()) {
            s = s + ", catatan: " + catatan;
        }
        return s;
    }
}
