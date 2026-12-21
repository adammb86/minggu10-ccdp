package factorymethod.before;

import factorymethod.EmailSender;
import factorymethod.TelegramSender;
import factorymethod.WhatsappSender;
import model.Anggota;
import model.Buku;

public class LibraryServiceBefore {
    public void kirimPengingat(Anggota a, String kanal, String msg) {
        if (kanal.equals("email"))
            new EmailSender().kirim(a, msg);
        else if (kanal.equals("whatsapp"))
            new WhatsappSender().kirim(a, msg);
        else if (kanal.equals("telegram"))
            new TelegramSender().kirim(a, msg);
    }

    public void pinjam(Anggota a, Buku b, String kanal) {
        String msg = "Borrowed: " + b.getJudul();
        if (kanal.equals("email"))
            new EmailSender().kirim(a, msg);
        else if (kanal.equals("whatsapp"))
            new WhatsappSender().kirim(a, msg);
        else if (kanal.equals("telegram"))
            new TelegramSender().kirim(a, msg);
    }

    public void kembalikan(Anggota a, Buku b, String kanal) {
        String msg = "Returned: " + b.getJudul();
        if (kanal.equals("email"))
            new EmailSender().kirim(a, msg);
        else if (kanal.equals("whatsapp"))
            new WhatsappSender().kirim(a, msg);
        else if (kanal.equals("telegram"))
            new TelegramSender().kirim(a, msg);
    }
}
