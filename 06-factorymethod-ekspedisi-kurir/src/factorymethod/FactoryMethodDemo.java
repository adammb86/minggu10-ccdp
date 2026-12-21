package factorymethod;

import model.Paket;

public class FactoryMethodDemo {
    public static void main(String[] args) {
        Paket p = new Paket("INV-101", "Jalan Merdeka 1");
        Pengiriman[] daftar = { new JnePengiriman(), new JntPengiriman(), new SicepatPengiriman(), new AnterajaPengiriman() };
        for (Pengiriman pengiriman : daftar) {
            pengiriman.kirimPaket(p);
        }
    }
}
