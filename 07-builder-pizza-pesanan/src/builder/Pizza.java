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

    private Pizza(Builder b, long total) {
        this.pemesan = b.pemesan;
        this.ukuran = b.ukuran;
        this.rotiTepi = b.rotiTepi;
        this.jumlahTopping = b.jumlahTopping;
        this.extraKeju = b.extraKeju;
        this.catatan = b.catatan;
        this.kodePromo = b.kodePromo;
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

    public static class Builder {
        private final String pemesan;
        private final UkuranPizza ukuran;
        private String rotiTepi = "reguler";
        private int jumlahTopping = 0;
        private boolean extraKeju = false;
        private String catatan = "";
        private String kodePromo = null;

        public Builder(String pemesan, UkuranPizza ukuran) {
            this.pemesan = pemesan;
            this.ukuran = ukuran;
        }

        public Builder rotiTepi(String s) {
            rotiTepi = s;
            return this;
        }

        public Builder jumlahTopping(int n) {
            jumlahTopping = n;
            return this;
        }

        public Builder denganExtraKeju() {
            extraKeju = true;
            return this;
        }

        public Builder catatan(String s) {
            catatan = s;
            return this;
        }

        public Builder kodePromo(String s) {
            kodePromo = s;
            return this;
        }

        public Pizza build() {
            if (pemesan == null || pemesan.isEmpty()) {
                throw new IllegalStateException("nama pemesan tidak boleh kosong");
            }
            if (jumlahTopping < 0) {
                throw new IllegalStateException("jumlahTopping tidak boleh negatif");
            }
            if (jumlahTopping > 4) {
                throw new IllegalStateException("jumlahTopping maksimal 4");
            }
            if (kodePromo != null && !kodePromo.startsWith("PIZZA-")) {
                throw new IllegalStateException("kode promo harus diawali PIZZA-");
            }
            long total = ukuran.getHarga() + jumlahTopping * 12000 + (extraKeju ? 10000 : 0);
            return new Pizza(this, total);
        }
    }
}
