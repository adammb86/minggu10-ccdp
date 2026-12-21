package factorymethod.simplefactory;

import model.Anggota;

public class SimpleFactoryDemo {
    public static void main(String[] args) {
        Anggota budi = new Anggota("Budi", "budi@mail.com", "0812-1111");
        ReminderService s = new ReminderService();
        s.remind(budi, "email");
        s.remind(budi, "whatsapp");
        s.remind(budi, "telegram");
        try {
            s.remind(budi, "emial");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
