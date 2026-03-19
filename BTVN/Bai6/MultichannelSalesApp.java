package BTVN.Bai6;

import java.util.Scanner;

public class MultichannelSalesApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Chọn kênh bán hàng: 1. Website | 2. Mobile App");
        int choice = sc.nextInt();

        SalesChannelFactory factory;
        if (choice == 1) {
            factory = new WebsiteFactory();
            System.out.println("--- Bạn đã chọn kênh Website ---");
        } else {
            factory = new MobileAppFactory();
            System.out.println("--- Bạn đã chọn kênh Mobile App ---");
        }

        OrderService orderService = new OrderService(factory);
        orderService.processOrder("Laptop Gaming", 20000000);
    }
}
