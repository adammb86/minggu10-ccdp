package builder;

import java.time.LocalDate;

import model.Tamu;
import model.TipeKamar;

public class BuilderDemo {
    public static void main(String[] args) {
        Tamu sinta = new Tamu("Sinta", "0813-3333");
        Reservasi r = new Reservasi.Builder(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3))
                .jumlahMalam(2)
                .jumlahTamu(3)
                .denganExtraBed()
                .denganSarapan()
                .permintaanKhusus("Kamar lantai atas")
                .build();
        System.out.println(r);

        try {
            new Reservasi.Builder(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3)).jumlahMalam(0).build();
        } catch (IllegalStateException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
        try {
            new Reservasi.Builder(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3)).jumlahTamu(4).denganExtraBed().build();
        } catch (IllegalStateException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
        try {
            new Reservasi.Builder(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3)).kodeVoucher("DISKON10").build();
        } catch (IllegalStateException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
    }
}
