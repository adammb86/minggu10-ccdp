package before;

import model.Pelanggan;
import model.Pesanan;

public class BeforeDemo {
    public static void main(String[] args) {
        Pelanggan dewi = new Pelanggan("Dewi", "0812-2222", "1234");
        Pesanan p = new Pesanan("INV-001", dewi, 150000);
        CheckoutServiceBefore s = new CheckoutServiceBefore();
        s.bayar(p, "transfer");
        s.bayar(p, "ewallet");
        s.bayar(p, "kartu");
        s.bayar(p, "qris");
        s.refund(p, "ewallet");
        s.cetakStruk(p, "kartu");
    }
}
