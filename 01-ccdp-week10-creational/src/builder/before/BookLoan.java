package builder.before;

import model.Anggota;
import model.Buku;

public class BookLoan {
    private Anggota anggota;
    private Buku buku;
    private int days;
    private String kanal;
    private String note;
    private boolean reminder;
    private boolean sms;

    public BookLoan(Anggota anggota, Buku buku, int days, String kanal, String note, boolean reminder, boolean sms) {
        this.anggota = anggota;
        this.buku = buku;
        this.days = days;
        this.kanal = kanal;
        this.note = note;
        this.reminder = reminder;
        this.sms = sms;
    }

    public String toString() {
        return anggota.getNama() + " borrows \"" + buku.getJudul() + "\" for " + days + " days, notify via " + kanal + ", reminder " + reminder + ", sms " + sms;
    }
}
