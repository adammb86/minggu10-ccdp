package kuncijawaban.latihan1;

import java.time.LocalDate;

public class Latihan1Demo {
    public static void main(String[] args) {
        PenomoranAntrean p = PenomoranAntrean.getInstance();
        LocalDate d1 = LocalDate.of(2026, 12, 21);
        LocalDate d2 = LocalDate.of(2026, 12, 22);
        String n1 = p.ambilNomor(d1);
        String n2 = p.ambilNomor(d1);
        String n3 = p.ambilNomor(d2);
        System.out.println(d1 + ": " + n1 + ", " + n2);
        System.out.println(d2 + ": " + n3);
    }
}
