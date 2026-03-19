package BTVN.Bai6;

class WebsiteDiscount implements DiscountStrategy {
    public double applyDiscount(double amount) { return amount * 0.1; } // Giảm 10%
}
class CreditCardPayment implements PaymentMethod {
    public void processPayment(double amount) { System.out.println("Xử lý thanh toán Thẻ tín dụng: " + amount); }
}
class EmailNotification implements NotificationService {
    public void send(String msg) { System.out.println("Gửi Email: " + msg); }
}

class WebsiteFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() { return new WebsiteDiscount(); }
    public PaymentMethod createPaymentMethod() { return new CreditCardPayment(); }
    public NotificationService createNotificationService() { return new EmailNotification(); }
}

class MobileDiscount implements DiscountStrategy {
    public double applyDiscount(double amount) { return amount * 0.15; } // Giảm 15%
}
class MomoPayment implements PaymentMethod {
    public void processPayment(double amount) { System.out.println("Xử lý thanh toán MoMo: " + amount); }
}
class PushNotification implements NotificationService {
    public void send(String msg) { System.out.println("Gửi Push Notification: " + msg); }
}

class MobileAppFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() { return new MobileDiscount(); }
    public PaymentMethod createPaymentMethod() { return new MomoPayment(); }
    public NotificationService createNotificationService() { return new PushNotification(); }
}