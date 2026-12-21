package product;

import model.Pesanan;

public class QrisGateway implements PaymentGateway {
    public String nama() {
        return "QRIS";
    }

    public long hitungBiayaAdmin(Pesanan p) {
        return p.getTotal() * 7 / 1000;
    }

    public String bayar(Pesanan p) {
        return "tampilkan kode QR";
    }
}
