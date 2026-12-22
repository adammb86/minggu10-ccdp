package kuncijawaban.latihan1;

import java.time.LocalDate;

import model.Tamu;
import model.TipeKamar;

public class ReservasiBuilder {
    private final Tamu tamu;
    private final TipeKamar tipeKamar;
    private final LocalDate checkIn;
    private int jumlahMalam = 1;
    private int jumlahTamu = 1;
    private boolean sarapan = false;
    private boolean extraBed = false;
    private String permintaanKhusus = "";
    private String kodeVoucher = null;
    private boolean lateCheckout = false;

    public ReservasiBuilder(Tamu tamu, TipeKamar tipeKamar, LocalDate checkIn) {
        this.tamu = tamu;
        this.tipeKamar = tipeKamar;
        this.checkIn = checkIn;
    }

    public ReservasiBuilder jumlahMalam(int n) {
        jumlahMalam = n;
        return this;
    }

    public ReservasiBuilder jumlahTamu(int n) {
        jumlahTamu = n;
        return this;
    }

    public ReservasiBuilder denganSarapan() {
        sarapan = true;
        return this;
    }

    public ReservasiBuilder denganExtraBed() {
        extraBed = true;
        return this;
    }

    public ReservasiBuilder permintaanKhusus(String s) {
        permintaanKhusus = s;
        return this;
    }

    public ReservasiBuilder kodeVoucher(String s) {
        kodeVoucher = s;
        return this;
    }

    public ReservasiBuilder lateCheckout() {
        lateCheckout = true;
        return this;
    }

    public Reservasi build() {
        if (checkIn.isBefore(LocalDate.now())) {
            throw new IllegalStateException("tanggal check-in tidak boleh di masa lalu");
        }
        if (jumlahMalam <= 0) {
            throw new IllegalStateException("jumlahMalam harus lebih dari 0");
        }
        if (jumlahTamu > tipeKamar.getKapasitas() + (extraBed ? 1 : 0)) {
            throw new IllegalStateException("jumlah tamu " + jumlahTamu + " melebihi kapasitas " + tipeKamar + " (" + tipeKamar.getKapasitas() + (extraBed ? " + 1 extra bed" : "") + ")");
        }
        if (kodeVoucher != null && !kodeVoucher.startsWith("HTL-")) {
            throw new IllegalStateException("kode voucher harus diawali HTL-");
        }
        long total = jumlahMalam * (tipeKamar.getHargaPerMalam() + (extraBed ? 100000 : 0) + (sarapan ? jumlahTamu * 50000 : 0));
        if (lateCheckout) {
            total = total + 150000;
        }
        return new Reservasi(tamu, tipeKamar, checkIn, jumlahMalam, jumlahTamu, sarapan, extraBed, permintaanKhusus, kodeVoucher, lateCheckout, total);
    }
}
