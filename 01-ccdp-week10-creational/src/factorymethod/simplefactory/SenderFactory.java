package factorymethod.simplefactory;

import factorymethod.EmailSender;
import factorymethod.Sender;
import factorymethod.TelegramSender;
import factorymethod.WhatsappSender;

public class SenderFactory {
    public static Sender create(String kanal) {
        switch (kanal) {
            case "email": return new EmailSender();
            case "whatsapp": return new WhatsappSender();
            case "telegram": return new TelegramSender();
            default: throw new IllegalArgumentException("unknown channel: " + kanal);
        }
    }
}
