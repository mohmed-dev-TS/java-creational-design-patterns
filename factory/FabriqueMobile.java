package factory;

public class FabriqueMobile extends FabriqueNotification {

    @Override
    public Notification creerNotification() {
        return new NotificationMobile();
    }

    @Override
    public void notifier(String message) {
        Notification  n = this.creerNotification();
        n.envoyer(message);

    }
}
