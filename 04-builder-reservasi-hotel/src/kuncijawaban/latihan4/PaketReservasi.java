package kuncijawaban.latihan4;

import java.time.LocalDate;

import builder.Reservasi;
import model.Tamu;
import model.TipeKamar;

public class PaketReservasi {
    public static Reservasi.Builder bulanMadu(Tamu tamu, LocalDate checkIn) {
        return new Reservasi.Builder(tamu, TipeKamar.DELUXE, checkIn)
                .jumlahMalam(2)
                .jumlahTamu(2)
                .denganSarapan()
                .permintaanKhusus("Dekorasi bunga");
    }
}
