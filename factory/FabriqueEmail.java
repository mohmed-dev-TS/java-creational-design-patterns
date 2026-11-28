package factory;

public class FabriqueEmail extends FabriqueNotification {


    @Override
    public Notification creerNotification() {
        return new NotificationEmail();
    }

    @Override
    public void notifier(String message) {
        Notification  n = this.creerNotification();
        n.envoyer(message);

    }
}
