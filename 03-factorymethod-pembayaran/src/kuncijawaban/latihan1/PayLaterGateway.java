package kuncijawaban.latihan1;

import model.Pesanan;
import product.PaymentGateway;

public class PayLaterGateway implements PaymentGateway {
    public String nama() {
        return "PayLater";
    }

    public long hitungBiayaAdmin(Pesanan p) {
        return p.getTotal() * 25 / 1000;
    }

    public String bayar(Pesanan p) {
        return "cicilan 3x Rp" + (p.getTotal() + hitungBiayaAdmin(p)) / 3;
    }
}
