package Factory.notifications;

public class SMSNotification implements Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending notification via SMS: " + message);
    }
}

