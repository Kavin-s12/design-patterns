package Factory.factories;

import Factory.notifications.PushNotification;

public class PushNotificationFactory implements NotificationFactory {

    @Override
    public PushNotification createNotification(){
        return new PushNotification();
    }
}
