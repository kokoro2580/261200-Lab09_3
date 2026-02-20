package oop.dip;

public class EmailNotifier implements NotificationService {

    @Override
    public void notify(String message) {
        System.out.println("Check your Email!!!" + message);
    }
}
