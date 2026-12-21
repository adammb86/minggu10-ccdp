package kuncijawaban.latihan1;

import java.time.LocalDate;

import model.Tamu;
import model.TipeKamar;

public class Latihan1Demo {
    public static void main(String[] args) {
        Tamu sinta = new Tamu("Sinta", "0813-3333");
        Reservasi r = new Reservasi.Builder(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3))
                .jumlahMalam(2)
                .jumlahTamu(3)
                .denganExtraBed()
                .denganSarapan()
                .permintaanKhusus("Kamar lantai atas")
                .lateCheckout()
                .build();
        System.out.println(r);
    }
}
