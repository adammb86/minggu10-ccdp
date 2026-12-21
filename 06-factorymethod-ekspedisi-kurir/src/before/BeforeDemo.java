package before;

import model.Paket;

public class BeforeDemo {
    public static void main(String[] args) {
        Paket p = new Paket("INV-101", "Jalan Merdeka 1");
        KirimServiceBefore s = new KirimServiceBefore();
        s.kirim(p, "jne");
        s.kirim(p, "sicepat");
        s.lacak(p, "jnt");
    }
}
