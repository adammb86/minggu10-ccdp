package factorymethod;

import model.Anggota;

public abstract class Reminder {
    protected abstract Sender create();

    public void remind(Anggota a) {
        remind(a, "Due tomorrow");
    }

    public void remind(Anggota a, String pesan) {
        create().kirim(a, pesan);
    }
}
