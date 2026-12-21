package factorymethod;

public class TelegramReminder extends Reminder {
    protected Sender create() {
        return new TelegramSender();
    }
}
