package kuncijawaban.latihan2;

import model.Pesanan;
import product.PaymentGateway;

public abstract class Checkout {
    protected abstract PaymentGateway createGateway();

    public void prosesPembayaran(Pesanan p) {
        if (p.getTotal() < 10000) {
            System.out.println("Ditolak: minimal transaksi Rp10000 (pesanan #" + p.getId() + " Rp" + p.getTotal() + ")");
            return;
        }
        PaymentGateway g = createGateway();
        System.out.println(g.ringkasan(p));
    }
}
