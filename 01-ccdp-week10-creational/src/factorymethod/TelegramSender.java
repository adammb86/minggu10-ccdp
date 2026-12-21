package factorymethod;

import model.Anggota;

public class TelegramSender implements Sender {
    public void kirim(Anggota anggota, String pesan) {
        System.out.println("[Telegram to " + anggota.getChatId() + "] " + pesan);
    }
}
