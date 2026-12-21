package kuncijawaban.latihan2;

import java.time.LocalDate;

import model.Tamu;
import model.TipeKamar;

public class Latihan2Demo {
    public static void main(String[] args) {
        Tamu sinta = new Tamu("Sinta", "0813-3333");
        try {
            new Reservasi.Builder(sinta, TipeKamar.SUITE, LocalDate.now().plusDays(3)).jumlahMalam(1).build();
        } catch (IllegalStateException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
        Reservasi r = new Reservasi.Builder(sinta, TipeKamar.SUITE, LocalDate.now().plusDays(3))
                .jumlahMalam(2)
                .jumlahTamu(2)
                .build();
        System.out.println(r);
    }
}
