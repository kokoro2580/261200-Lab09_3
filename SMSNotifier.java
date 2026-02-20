package oop.dip;

public class SMSNotifier implements NotificationService {

    @Override
    public void notify(String message) {
        System.out.println("Check your SMS!!!" + message);
    }
}
