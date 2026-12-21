package product;

import model.Pesanan;

public class TransferBankGateway implements PaymentGateway {
    public String nama() {
        return "Transfer Bank";
    }

    public long hitungBiayaAdmin(Pesanan p) {
        return 4000;
    }

    public String bayar(Pesanan p) {
        return "menunggu transfer ke VA 8808-" + p.getId().replace("INV-", "");
    }
}
