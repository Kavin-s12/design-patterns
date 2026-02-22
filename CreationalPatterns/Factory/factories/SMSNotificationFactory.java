package Factory.factories;

import Factory.notifications.SMSNotification;

public class SMSNotificationFactory implements NotificationFactory {

    @Override
    public SMSNotification createNotification(){
        return new SMSNotification();
    }
}
