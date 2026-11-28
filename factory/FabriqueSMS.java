package factory;

public class FabriqueSMS extends FabriqueNotification{


    @Override
    public Notification creerNotification() {
        return new NotificationSMS();
    }



    @Override
    public void notifier(String message) {
        Notification  n = this.creerNotification();
        n.envoyer(message);

    }
}
