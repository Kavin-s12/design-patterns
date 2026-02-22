package Factory;

import Factory.factories.EmailNotificationFactory;
import Factory.factories.NotificationFactory;
import Factory.factories.PushNotificationFactory;
import Factory.factories.SMSNotificationFactory;
import Factory.notifications.Notification;

public class Main {

    public static void main(String[] args){
        NotificationFactory emailFactory = new EmailNotificationFactory();
        NotificationFactory smsFactory = new SMSNotificationFactory();
        NotificationFactory pushFactory = new PushNotificationFactory();

        // create it for every type of notification
        Notification emailNotification = emailFactory.createNotification();
        Notification smsNotification = smsFactory.createNotification();
        Notification pushNotification = pushFactory.createNotification();

        emailNotification.sendNotification("This is an email notification");
        smsNotification.sendNotification("This is an SMS notification");
        pushNotification.sendNotification("This is a PUSH notification");
    }
}
