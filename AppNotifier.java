package oop.dip;

public class AppNotifier implements NotificationService {

    @Override
    public void notify(String message) {
        System.out.println("Check your App!!!" + message);
    }
}
