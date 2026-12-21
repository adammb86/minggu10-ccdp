package factorymethod;

import model.Anggota;

public class FactoryMethodDemo {
    public static void main(String[] args) {
        Anggota budi = new Anggota("Budi", "budi@mail.com", "0812-1111");
        Reminder[] reminders = { new EmailReminder(), new WhatsappReminder(), new TelegramReminder() };
        for (Reminder reminder : reminders) {
            reminder.remind(budi);
        }
        new EmailReminder().remind(budi, "Buku Anda sudah jatuh tempo");
    }
}
