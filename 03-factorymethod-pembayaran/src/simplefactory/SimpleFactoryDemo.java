package simplefactory;

import model.Pelanggan;
import model.Pesanan;

public class SimpleFactoryDemo {
    public static void main(String[] args) {
        Pelanggan dewi = new Pelanggan("Dewi", "0812-2222", "1234");
        Pesanan p = new Pesanan("INV-001", dewi, 150000);
        System.out.println(GatewayFactory.create("transfer").ringkasan(p));
        System.out.println(GatewayFactory.create("ewallet").ringkasan(p));
        System.out.println(GatewayFactory.create("kartu").ringkasan(p));
        System.out.println(GatewayFactory.create("qris").ringkasan(p));
        try {
            GatewayFactory.create("gopay");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
