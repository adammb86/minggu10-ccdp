package kuncijawaban.latihan4;

import model.Anggota;
import model.Buku;

public class BookLoanBuilder {
    private final Anggota anggota;
    private final Buku buku;
    private int dueInDays = 7;
    private String kanal = "email";
    private String note = "";
    private boolean reminder = false;
    private boolean sms = false;
    private int maxRenewals = 0;

    public BookLoanBuilder(Anggota anggota, Buku buku) {
        this.anggota = anggota;
        this.buku = buku;
    }

    public BookLoanBuilder dueInDays(int n) {
        dueInDays = n;
        return this;
    }

    public BookLoanBuilder notifyVia(String k) {
        kanal = k;
        return this;
    }

    public BookLoanBuilder note(String n) {
        note = n;
        return this;
    }

    public BookLoanBuilder withReminder() {
        reminder = true;
        return this;
    }

    public BookLoanBuilder viaSms() {
        sms = true;
        return this;
    }

    public BookLoanBuilder maxRenewals(int n) {
        maxRenewals = n;
        return this;
    }

    public BookLoan build() {
        if (dueInDays <= 0) throw new IllegalStateException("dueInDays must be more than 0");
        if (maxRenewals < 0 || maxRenewals > 3) throw new IllegalStateException("maxRenewals must be between 0 and 3");
        return new BookLoan(anggota, buku, dueInDays, kanal, note, reminder, sms, maxRenewals);
    }
}
