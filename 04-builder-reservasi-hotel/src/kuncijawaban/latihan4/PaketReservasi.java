package kuncijawaban.latihan4;

import java.time.LocalDate;

import builder.ReservasiBuilder;
import model.Tamu;
import model.TipeKamar;

public class PaketReservasi {
    public static ReservasiBuilder bulanMadu(Tamu tamu, LocalDate checkIn) {
        return new ReservasiBuilder(tamu, TipeKamar.DELUXE, checkIn)
                .jumlahMalam(2)
                .jumlahTamu(2)
                .denganSarapan()
                .permintaanKhusus("Dekorasi bunga");
    }
}
