package kuncijawaban.latihan3;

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

    private Reservasi(Builder b, long total) {
        this.tamu = b.tamu;
        this.tipeKamar = b.tipeKamar;
        this.checkIn = b.checkIn;
        this.jumlahMalam = b.jumlahMalam;
        this.jumlahTamu = b.jumlahTamu;
        this.sarapan = b.sarapan;
        this.extraBed = b.extraBed;
        this.permintaanKhusus = b.permintaanKhusus;
        this.kodeVoucher = b.kodeVoucher;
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

    public long getTotal() {
        return total;
    }

    public String toString() {
        String s = "Reservasi " + tamu.getNama() + ": " + tipeKamar + ", " + jumlahMalam + " malam, " + jumlahTamu + " tamu, sarapan " + (sarapan ? "ya" : "tidak") + ", extra bed " + (extraBed ? "ya" : "tidak") + ", total " + Rupiah.format(total);
        if (!permintaanKhusus.isEmpty()) {
            s = s + ", catatan: " + permintaanKhusus;
        }
        return s;
    }

    public static class Builder {
        private final Tamu tamu;
        private final TipeKamar tipeKamar;
        private final LocalDate checkIn;
        private int jumlahMalam = 1;
        private int jumlahTamu = 1;
        private boolean sarapan = false;
        private boolean extraBed = false;
        private String permintaanKhusus = "";
        private String kodeVoucher = null;

        public Builder(Tamu tamu, TipeKamar tipeKamar, LocalDate checkIn) {
            this.tamu = tamu;
            this.tipeKamar = tipeKamar;
            this.checkIn = checkIn;
        }

        public Builder jumlahMalam(int n) {
            jumlahMalam = n;
            return this;
        }

        public Builder jumlahTamu(int n) {
            jumlahTamu = n;
            return this;
        }

        public Builder denganSarapan() {
            sarapan = true;
            return this;
        }

        public Builder denganExtraBed() {
            extraBed = true;
            return this;
        }

        public Builder permintaanKhusus(String s) {
            permintaanKhusus = s;
            return this;
        }

        public Builder kodeVoucher(String s) {
            kodeVoucher = s;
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
            return new Reservasi(this, total);
        }
    }

    public Builder toBuilder() {
        Builder b = new Builder(tamu, tipeKamar, checkIn);
        b.jumlahMalam = jumlahMalam;
        b.jumlahTamu = jumlahTamu;
        b.sarapan = sarapan;
        b.extraBed = extraBed;
        b.permintaanKhusus = permintaanKhusus;
        b.kodeVoucher = kodeVoucher;
        return b;
    }
}
