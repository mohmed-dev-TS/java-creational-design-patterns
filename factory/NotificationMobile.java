package factory;

public class NotificationMobile implements Notification  {
    private String appareil ;

    public void envoyer(String message ){ System.out.println(message);};
}
