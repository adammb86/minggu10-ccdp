package kuncijawaban.latihan1;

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
    private final boolean lateCheckout;
    private final long total;

    Reservasi(Tamu tamu, TipeKamar tipeKamar, LocalDate checkIn, int jumlahMalam, int jumlahTamu, boolean sarapan, boolean extraBed, String permintaanKhusus, String kodeVoucher, boolean lateCheckout, long total) {
        this.tamu = tamu;
        this.tipeKamar = tipeKamar;
        this.checkIn = checkIn;
        this.jumlahMalam = jumlahMalam;
        this.jumlahTamu = jumlahTamu;
        this.sarapan = sarapan;
        this.extraBed = extraBed;
        this.permintaanKhusus = permintaanKhusus;
        this.kodeVoucher = kodeVoucher;
        this.lateCheckout = lateCheckout;
        this.total = total;
    }

    public Tamu getTamu() {
        return tamu;
    }

    public TipeKamar getTipeKamar() {
        return tipeKamar;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public int getJumlahMalam() {
        return jumlahMalam;
    }

    public int getJumlahTamu() {
        return jumlahTamu;
    }

    public boolean isSarapan() {
        return sarapan;
    }

    public boolean isExtraBed() {
        return extraBed;
    }

    public String getPermintaanKhusus() {
        return permintaanKhusus;
    }

    public String getKodeVoucher() {
        return kodeVoucher;
    }

    public boolean isLateCheckout() {
        return lateCheckout;
    }

    public long getTotal() {
        return total;
    }

    public String toString() {
        String s = "Reservasi " + tamu.getNama() + ": " + tipeKamar + ", " + jumlahMalam + " malam, " + jumlahTamu + " tamu, sarapan " + (sarapan ? "ya" : "tidak") + ", extra bed " + (extraBed ? "ya" : "tidak") + ", late checkout " + (lateCheckout ? "ya" : "tidak") + ", total " + Rupiah.format(total);
        if (!permintaanKhusus.isEmpty()) {
            s = s + ", catatan: " + permintaanKhusus;
        }
        return s;
    }
}
