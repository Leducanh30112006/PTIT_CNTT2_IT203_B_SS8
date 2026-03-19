package BTVN.Bai1;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class SmartHomeSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Device> myDevices = new ArrayList<>();

        while (true) {
            System.out.println("\n--- MENU ĐIỀU KHIỂN ---");
            System.out.println("1. Kết nối phần cứng (Singleton)");
            System.out.println("2. Tạo thiết bị mới (Factory Method)");
            System.out.println("3. Điều khiển thiết bị (Bật/Tắt)");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    HardwareConnection.getInstance();
                    break;

                case 2:
                    System.out.println("Chọn loại: 1. Đèn, 2. Quạt, 3. Điều hòa");
                    int type = scanner.nextInt();
                    DeviceFactory factory = null;

                    if (type == 1) factory = new LightFactory();
                    else if (type == 2) factory = new FanFactory();
                    else if (type == 3) factory = new AirConditionerFactory();

                    if (factory != null) {
                        myDevices.add(factory.createDevice());
                    }
                    break;

                case 3:
                    if (myDevices.isEmpty()) {
                        System.out.println("Chưa có thiết bị nào được tạo!");
                    } else {
                        System.out.println("Danh sách thiết bị (Chọn số thứ tự):");
                        for (int i = 0; i < myDevices.size(); i++) {
                            System.out.println((i + 1) + ". " + myDevices.get(i).getClass().getSimpleName());
                        }
                        int idx = scanner.nextInt() - 1;
                        if (idx >= 0 && idx < myDevices.size()) {
                            myDevices.get(idx).turnOn();
                        }
                    }
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}
