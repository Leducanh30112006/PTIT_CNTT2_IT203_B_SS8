package BTVN.Bai4;

public class SmartHomeObserverApp {
    public static void main(String[] args) {
        TemperatureSensor sensor = new TemperatureSensor();

        Fan livingRoomFan = new Fan();
        Humidifier masterHumidifier = new Humidifier();

        System.out.println("--- Đăng ký thiết bị ---");
        sensor.attach(livingRoomFan);
        System.out.println("Quạt: Đã đăng ký nhận thông báo.");

        sensor.attach(masterHumidifier);
        System.out.println("Máy tạo ẩm: Đã đăng ký nhận thông báo.");

        sensor.setTemperature(18);

        sensor.setTemperature(26);

        System.out.println("\n--- Hủy đăng ký Quạt ---");
        sensor.detach(livingRoomFan);
        sensor.setTemperature(30);
    }
}
