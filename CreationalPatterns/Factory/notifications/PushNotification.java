package Factory.notifications;

public class PushNotification implements Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending notification via PUSH: " + message);
    }
}
