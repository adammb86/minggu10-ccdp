package product;

import model.Pesanan;

public interface PaymentGateway {
    String nama();

    long hitungBiayaAdmin(Pesanan p);

    String bayar(Pesanan p);

    default String ringkasan(Pesanan p) {
        return String.format("%-15s Pesanan #%s Rp%d + admin Rp%d -> %s", "[" + nama() + "]", p.getId(), p.getTotal(), hitungBiayaAdmin(p), bayar(p));
    }
}
