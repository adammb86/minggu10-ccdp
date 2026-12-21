package factorymethod.simplefactory;

import model.Anggota;

public class ReminderService {
    public void remind(Anggota a, String kanal) {
        SenderFactory.create(kanal).kirim(a, "Due tomorrow");
    }
}
