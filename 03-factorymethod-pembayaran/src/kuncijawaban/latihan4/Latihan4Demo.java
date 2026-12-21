package kuncijawaban.latihan4;

import model.Pelanggan;
import model.Pesanan;

public class Latihan4Demo {
    public static void main(String[] args) {
        Pelanggan dewi = new Pelanggan("Dewi", "0812-2222", "1234");
        Pesanan p = new Pesanan("INV-001", dewi, 150000);
        String[] inputs = { "qris", "bitcoin" };
        for (String input : inputs) {
            System.out.println("Input: " + input);
            try {
                CheckoutRegistry.pilih(input).prosesPembayaran(p);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
