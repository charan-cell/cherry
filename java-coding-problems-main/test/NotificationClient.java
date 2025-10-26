package test;

public class NotificationClient {
    public static void main(String[] args) {

        NotificationAPI smsApi = () -> {
                System.out.println("Sms sent");
        };

        NotificationAPI emailApi = () -> {
                System.out.println("email sent");
        };

        Utility.triggerNotification(smsApi);

    }
}
