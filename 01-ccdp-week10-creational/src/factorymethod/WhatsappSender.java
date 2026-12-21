package factorymethod;

import model.Anggota;

public class WhatsappSender implements Sender {
    public void kirim(Anggota anggota, String pesan) {
        System.out.println("[WhatsApp to " + anggota.getTelepon() + "] " + pesan);
    }
}
