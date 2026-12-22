package kuncijawaban.latihan4;

import model.Anggota;
import model.Buku;

public class BookLoan {
    private final Anggota anggota;
    private final Buku buku;
    private final int dueInDays;
    private final String kanal;
    private final String note;
    private final boolean reminder;
    private final boolean sms;
    private final int maxRenewals;

    // (4) constructor produk tidak public, hanya BookLoanBuilder yang memakai
    BookLoan(Anggota anggota, Buku buku, int dueInDays, String kanal, String note, boolean reminder, boolean sms, int maxRenewals) {
        this.anggota = anggota;
        this.buku = buku;
        this.dueInDays = dueInDays;
        this.kanal = kanal;
        this.note = note;
        this.reminder = reminder;
        this.sms = sms;
        this.maxRenewals = maxRenewals;
    }

    public Anggota getAnggota() {
        return anggota;
    }

    public Buku getBuku() {
        return buku;
    }

    public int getDueInDays() {
        return dueInDays;
    }

    public String getKanal() {
        return kanal;
    }

    public String getNote() {
        return note;
    }

    public boolean isReminder() {
        return reminder;
    }

    public boolean isSms() {
        return sms;
    }

    public int getMaxRenewals() {
        return maxRenewals;
    }

    public String toString() {
        return anggota.getNama() + " borrows \"" + buku.getJudul() + "\" for " + dueInDays + " days, notify via " + kanal + ", reminder " + reminder + ", note: " + note + ", renewals " + maxRenewals;
    }
}
