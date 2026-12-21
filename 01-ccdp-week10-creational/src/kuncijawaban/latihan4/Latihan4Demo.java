package kuncijawaban.latihan4;

import model.Anggota;
import model.Buku;

public class Latihan4Demo {
    public static void main(String[] args) {
        Anggota budi = new Anggota("Budi", "budi@mail.com", "0812-1111");
        Buku cleanCode = new Buku("Clean Code", 10000);
        BookLoan loan = new BookLoan.Builder(budi, cleanCode)
                .dueInDays(14)
                .notifyVia("whatsapp")
                .note("Return at desk 2")
                .withReminder()
                .maxRenewals(2)
                .build();
        System.out.println(loan);
        try {
            new BookLoan.Builder(budi, cleanCode).dueInDays(14).maxRenewals(5).build();
        } catch (IllegalStateException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
