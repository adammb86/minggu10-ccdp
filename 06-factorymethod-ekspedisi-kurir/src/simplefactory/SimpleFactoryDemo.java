package simplefactory;

import model.Paket;

public class SimpleFactoryDemo {
    public static void main(String[] args) {
        Paket p = new Paket("INV-101", "Jalan Merdeka 1");
        KurirFactory.create("jne").kirim(p);
        KurirFactory.create("sicepat").kirim(p);
        try {
            KurirFactory.create("tiki");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
