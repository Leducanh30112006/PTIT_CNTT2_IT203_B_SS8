package BTVN.Bai6;

class OrderService {
    private DiscountStrategy discount;
    private PaymentMethod payment;
    private NotificationService notification;

    public OrderService(SalesChannelFactory factory) {
        this.discount = factory.createDiscountStrategy();
        this.payment = factory.createPaymentMethod();
        this.notification = factory.createNotificationService();
    }

    public void processOrder(String product, double price) {
        double discountAmount = discount.applyDiscount(price);
        double finalAmount = price - discountAmount;

        System.out.println("Sản phẩm: " + product + " giá " + price);
        System.out.println("Áp dụng giảm giá: " + discountAmount);
        payment.processPayment(finalAmount);
        notification.send("Đơn hàng " + product + " thành công!");
    }
}