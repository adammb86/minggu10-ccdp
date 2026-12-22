package builder;

import model.UkuranPizza;

public class PizzaBuilder {
    // (1) nilai wajib di constructor Builder
    private final String pemesan;
    private final UkuranPizza ukuran;
    private String rotiTepi = "reguler";
    private int jumlahTopping = 0;
    private boolean extraKeju = false;
    private String catatan = "";
    private String kodePromo = null;

    public PizzaBuilder(String pemesan, UkuranPizza ukuran) {
        this.pemesan = pemesan;
        this.ukuran = ukuran;
    }

    // (2) langkah opsional mengembalikan this
    public PizzaBuilder rotiTepi(String s) {
        rotiTepi = s;
        return this;
    }

    public PizzaBuilder jumlahTopping(int n) {
        jumlahTopping = n;
        return this;
    }

    public PizzaBuilder denganExtraKeju() {
        extraKeju = true;
        return this;
    }

    public PizzaBuilder catatan(String s) {
        catatan = s;
        return this;
    }

    public PizzaBuilder kodePromo(String s) {
        kodePromo = s;
        return this;
    }

    // (3) build() memeriksa dulu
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
        return new Pizza(pemesan, ukuran, rotiTepi, jumlahTopping, extraKeju, catatan, kodePromo, total);
    }
}
