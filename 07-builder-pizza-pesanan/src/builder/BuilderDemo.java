package builder;

import model.UkuranPizza;

public class BuilderDemo {
    public static void main(String[] args) {
        Pizza p = new Pizza.Builder("Rina", UkuranPizza.BESAR)
                .rotiTepi("tipis")
                .jumlahTopping(3)
                .denganExtraKeju()
                .catatan("Tanpa bawang")
                .build();
        System.out.println(p);

        try {
            new Pizza.Builder("", UkuranPizza.BESAR).build();
        } catch (IllegalStateException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
        try {
            new Pizza.Builder("Rina", UkuranPizza.BESAR).jumlahTopping(5).build();
        } catch (IllegalStateException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
        try {
            new Pizza.Builder("Rina", UkuranPizza.BESAR).kodePromo("HEMAT").build();
        } catch (IllegalStateException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
    }
}
