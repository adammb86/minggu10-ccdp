package kuncijawaban.latihan2;

import model.Pelanggan;
import model.Pesanan;

public class Latihan2Demo {
    public static void main(String[] args) {
        Pelanggan dewi = new Pelanggan("Dewi", "0812-2222", "1234");
        Pesanan p1 = new Pesanan("INV-001", dewi, 150000);
        Pesanan p2 = new Pesanan("INV-002", dewi, 5000);
        new EWalletCheckout().prosesPembayaran(p1);
        new QrisCheckout().prosesPembayaran(p2);
    }
}
