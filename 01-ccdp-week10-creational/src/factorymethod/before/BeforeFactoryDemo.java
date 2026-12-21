package factorymethod.before;

import model.Anggota;
import model.Buku;

public class BeforeFactoryDemo {
    public static void main(String[] args) {
        Anggota budi = new Anggota("Budi", "budi@mail.com", "0812-1111");
        Buku cleanCode = new Buku("Clean Code", 10000);
        LibraryServiceBefore s = new LibraryServiceBefore();
        s.kirimPengingat(budi, "email", "Due tomorrow");
        s.pinjam(budi, cleanCode, "whatsapp");
        s.kembalikan(budi, cleanCode, "telegram");
    }
}
