package factorymethod;

import model.Pelanggan;
import model.Pesanan;

public class FactoryMethodDemo {
    public static void main(String[] args) {
        Pelanggan dewi = new Pelanggan("Dewi", "0812-2222", "1234");
        Pesanan p = new Pesanan("INV-001", dewi, 150000);
        Checkout[] daftar = { new TransferBankCheckout(), new EWalletCheckout(), new KartuKreditCheckout(), new QrisCheckout() };
        for (Checkout c : daftar) {
            c.prosesPembayaran(p);
        }
    }
}
