package factorymethod;

public class WhatsappReminder extends Reminder {
    protected Sender create() {
        return new WhatsappSender();
    }
}
