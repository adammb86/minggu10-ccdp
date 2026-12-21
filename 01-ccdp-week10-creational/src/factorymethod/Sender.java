package factorymethod;

import model.Anggota;

public interface Sender {
    void kirim(Anggota anggota, String pesan);
}
