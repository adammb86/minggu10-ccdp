package product;

import model.Pesanan;

public class KartuKreditGateway implements PaymentGateway {
    public String nama() {
        return "Kartu Kredit";
    }

    public long hitungBiayaAdmin(Pesanan p) {
        return p.getTotal() * 3 / 100;
    }

    public String bayar(Pesanan p) {
        return "otorisasi kartu **** " + p.getPelanggan().getDigitKartu();
    }
}
