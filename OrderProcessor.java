package oop.dip;

public class OrderProcessor {
    private final NotificationService notificationService; ///ใช้ private เพื่อไม่ให้ค่าถูกเปลี่ยนจากที่อื่น

    public OrderProcessor(NotificationService notificationService) {
        this.notificationService = notificationService; ///setter
    }

    public void processOrder(String order) {
        // Process order
        notificationService.notify("Order processed : " + order); ///ทุกแท็กที่มี notify จะใช้งานได้โดยไม่ต้องแก้
    }
}
