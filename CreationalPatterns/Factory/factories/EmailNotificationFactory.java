package Factory.factories;

import Factory.notifications.EmailNotification;

public class EmailNotificationFactory implements NotificationFactory {
    
    @Override
    public EmailNotification createNotification(){
        return new EmailNotification();
    }
}

