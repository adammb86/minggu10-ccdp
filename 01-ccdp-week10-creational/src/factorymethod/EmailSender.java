package factorymethod;

import model.Anggota;

public class EmailSender implements Sender {
    public void kirim(Anggota anggota, String pesan) {
        System.out.println("[Email to " + anggota.getEmail() + "] " + pesan);
    }
}
