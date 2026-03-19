package BTVN.Bai6;

interface DiscountStrategy {
    double applyDiscount(double amount);
}

interface PaymentMethod {
    void processPayment(double amount);
}

interface NotificationService {
    void send(String message);
}