package kuncijawaban.latihan3;

import factorymethod.Sender;
import model.Anggota;

public class SmsSender implements Sender {
    public void kirim(Anggota anggota, String pesan) {
        System.out.println("[SMS to " + anggota.getTelepon() + "] " + pesan);
    }
}
