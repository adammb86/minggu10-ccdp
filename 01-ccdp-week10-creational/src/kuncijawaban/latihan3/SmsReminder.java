package kuncijawaban.latihan3;

import factorymethod.Reminder;
import factorymethod.Sender;

public class SmsReminder extends Reminder {
    protected Sender create() {
        return new SmsSender();
    }
}
