package kuncijawaban.latihan1;

import model.Pelanggan;
import model.Pesanan;

public class Latihan1Demo {
    public static void main(String[] args) {
        Pelanggan dewi = new Pelanggan("Dewi", "0812-2222", "1234");
        Pesanan p = new Pesanan("INV-001", dewi, 150000);
        new PayLaterCheckout().prosesPembayaran(p);
    }
}
