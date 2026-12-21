package product;

import model.Pesanan;

public class EWalletGateway implements PaymentGateway {
    public String nama() {
        return "E-Wallet";
    }

    public long hitungBiayaAdmin(Pesanan p) {
        return p.getTotal() * 1 / 100;
    }

    public String bayar(Pesanan p) {
        return "push notifikasi ke " + p.getPelanggan().getTelepon();
    }
}
