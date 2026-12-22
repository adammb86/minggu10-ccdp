package builder;

import model.Anggota;
import model.Buku;

public class BookLoanBuilder {
    // (1) nilai wajib di constructor Builder
    private final Anggota anggota;
    private final Buku buku;
    private int dueInDays = 7;
    private String kanal = "email";
    private String note = "";
    private boolean reminder = false;
    private boolean sms = false;

    public BookLoanBuilder(Anggota anggota, Buku buku) {
        this.anggota = anggota;
        this.buku = buku;
    }

    // (2) langkah opsional mengembalikan this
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

    // (3) build() memeriksa dulu
    public BookLoan build() {
        if (dueInDays <= 0) throw new IllegalStateException("dueInDays must be more than 0");
        return new BookLoan(anggota, buku, dueInDays, kanal, note, reminder, sms);
    }
}
