package before;

import java.time.LocalDate;

import model.Rupiah;
import model.Tamu;
import model.TipeKamar;

public class Reservasi {
    private final Tamu tamu;
    private final TipeKamar tipeKamar;
    private final LocalDate checkIn;
    private final int jumlahMalam;
    private final int jumlahTamu;
    private final boolean sarapan;
    private final boolean extraBed;
    private final String permintaanKhusus;
    private final String kodeVoucher;
    private final long total;

    public Reservasi(Tamu tamu, TipeKamar tipeKamar, LocalDate checkIn, int jumlahMalam, int jumlahTamu, boolean sarapan, boolean extraBed, String permintaanKhusus, String kodeVoucher) {
        this.tamu = tamu;
        this.tipeKamar = tipeKamar;
        this.checkIn = checkIn;
        this.jumlahMalam = jumlahMalam;
        this.jumlahTamu = jumlahTamu;
        this.sarapan = sarapan;
        this.extraBed = extraBed;
        this.permintaanKhusus = permintaanKhusus;
        this.kodeVoucher = kodeVoucher;
        this.total = jumlahMalam * (tipeKamar.getHargaPerMalam() + (extraBed ? 100000 : 0) + (sarapan ? jumlahTamu * 50000 : 0));
    }

    public String toString() {
        String s = "Reservasi " + tamu.getNama() + ": " + tipeKamar + ", " + jumlahMalam + " malam, " + jumlahTamu + " tamu, sarapan " + (sarapan ? "ya" : "tidak") + ", extra bed " + (extraBed ? "ya" : "tidak") + ", total " + Rupiah.format(total);
        if (!permintaanKhusus.isEmpty()) {
            s = s + ", catatan: " + permintaanKhusus;
        }
        return s;
    }
}
