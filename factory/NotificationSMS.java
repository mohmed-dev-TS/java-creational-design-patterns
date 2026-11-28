package factory;

public class NotificationSMS implements Notification {
    private String numero ;



    public void envoyer(String message ){ System.out.println(message);};
}
