package kuncijawaban.latihan3;

import java.time.LocalDate;

import model.Rupiah;
import model.Tamu;
import model.TipeKamar;

public class Latihan3Demo {
    public static void main(String[] args) {
        Tamu sinta = new Tamu("Sinta", "0813-3333");
        Reservasi asli = new Reservasi.Builder(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3))
                .jumlahMalam(2)
                .jumlahTamu(3)
                .denganExtraBed()
                .denganSarapan()
                .permintaanKhusus("Kamar lantai atas")
                .build();
        Reservasi baru = asli.toBuilder().jumlahMalam(3).build();
        System.out.println("Asli: " + asli.getJumlahMalam() + " malam, total " + Rupiah.format(asli.getTotal()));
        System.out.println("Baru: " + baru.getJumlahMalam() + " malam, total " + Rupiah.format(baru.getTotal()));
        System.out.println("Objek asli tidak berubah? " + (asli.getJumlahMalam() == 2));
    }
}
