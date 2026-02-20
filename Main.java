import oop.dip.AppNotifier;
import oop.dip.EmailNotifier;
import oop.dip.OrderProcessor;
import oop.dip.SMSNotifier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    OrderProcessor email = new OrderProcessor(new EmailNotifier());
    OrderProcessor sms = new OrderProcessor(new SMSNotifier());
    OrderProcessor app = new OrderProcessor(new AppNotifier());

    email.processOrder("Job Application");
    sms.processOrder("คุณมีโปรเน็ตที่รอต่ออายุ");
    app.processOrder("Eimi Fukada posted reels");
}
