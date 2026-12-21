package kuncijawaban.latihan3;

import factorymethod.EmailReminder;
import factorymethod.Reminder;
import factorymethod.TelegramReminder;
import factorymethod.WhatsappReminder;
import model.Anggota;

public class Latihan3Demo {
    public static void main(String[] args) {
        Anggota budi = new Anggota("Budi", "budi@mail.com", "0812-1111");
        Reminder[] reminders = { new EmailReminder(), new WhatsappReminder(), new TelegramReminder(), new SmsReminder() };
        for (Reminder r : reminders) {
            r.remind(budi);
        }
    }
}
