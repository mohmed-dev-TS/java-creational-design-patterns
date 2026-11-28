package factory;

public class Main {
    static void main(String[] args) {

        FabriqueSMS  sms = new FabriqueSMS();
        FabriqueEmail email = new FabriqueEmail();
        FabriqueMobile mobile = new FabriqueMobile();

        sms.notifier("sms message");
        mobile.notifier("mobile message");
        email.notifier("email message");


    }
}
