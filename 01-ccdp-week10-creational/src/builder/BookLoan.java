package builder;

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

    // (4) constructor produk private
    private BookLoan(Builder b) {
        this.anggota = b.anggota;
        this.buku = b.buku;
        this.dueInDays = b.dueInDays;
        this.kanal = b.kanal;
        this.note = b.note;
        this.reminder = b.reminder;
        this.sms = b.sms;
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

    public String toString() {
        return anggota.getNama() + " borrows \"" + buku.getJudul() + "\" for " + dueInDays + " days, notify via " + kanal + ", reminder " + reminder + ", note: " + note;
    }

    public static class Builder {
        // (1) nilai wajib di constructor Builder
        private final Anggota anggota;
        private final Buku buku;
        private int dueInDays = 7;
        private String kanal = "email";
        private String note = "";
        private boolean reminder = false;
        private boolean sms = false;

        public Builder(Anggota anggota, Buku buku) {
            this.anggota = anggota;
            this.buku = buku;
        }

        // (2) langkah opsional mengembalikan this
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

        // (3) build() memeriksa dulu
        public BookLoan build() {
            if (dueInDays <= 0) throw new IllegalStateException("dueInDays must be more than 0");
            return new BookLoan(this);
        }
    }
}
