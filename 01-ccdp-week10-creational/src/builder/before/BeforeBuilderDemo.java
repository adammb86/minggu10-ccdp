package builder.before;

import model.Anggota;
import model.Buku;

public class BeforeBuilderDemo {
    public static void main(String[] args) {
        Anggota budi = new Anggota("Budi", "budi@mail.com", "0812-1111");
        Buku cleanCode = new Buku("Clean Code", 10000);
        System.out.println("Intended: reminder true, sms false");
        BookLoan loan = new BookLoan(budi, cleanCode, 14, "email", null, false, true);
        System.out.println(loan);
        System.out.println("Oops: reminder and sms were swapped, but it still compiles.");
    }
}
