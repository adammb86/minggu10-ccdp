package factorymethod;

public class EmailReminder extends Reminder {
    protected Sender create() {
        return new EmailSender();
    }
}
