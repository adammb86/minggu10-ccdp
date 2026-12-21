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

    private BookLoan(Builder b) {
        this.anggota = b.anggota;
        this.buku = b.buku;
        this.dueInDays = b.dueInDays;
        this.kanal = b.kanal;
        this.note = b.note;
        this.reminder = b.reminder;
        this.sms = b.sms;
        this.maxRenewals = b.maxRenewals;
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

    public static class Builder {
        private final Anggota anggota;
        private final Buku buku;
        private int dueInDays = 7;
        private String kanal = "email";
        private String note = "";
        private boolean reminder = false;
        private boolean sms = false;
        private int maxRenewals = 0;

        public Builder(Anggota anggota, Buku buku) {
            this.anggota = anggota;
            this.buku = buku;
        }

        public Builder dueInDays(int n) {
            dueInDays = n;
            return this;
        }

        public Builder notifyVia(String k) {
            kanal = k;
            return this;
        }

        public Builder note(String n) {
            note = n;
            return this;
        }

        public Builder withReminder() {
            reminder = true;
            return this;
        }

        public Builder viaSms() {
            sms = true;
            return this;
        }

        public Builder maxRenewals(int n) {
            maxRenewals = n;
            return this;
        }

        public BookLoan build() {
            if (dueInDays <= 0) throw new IllegalStateException("dueInDays must be more than 0");
            if (maxRenewals < 0 || maxRenewals > 3) throw new IllegalStateException("maxRenewals must be between 0 and 3");
            return new BookLoan(this);
        }
    }
}
