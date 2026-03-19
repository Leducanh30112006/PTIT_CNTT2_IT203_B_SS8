package BTVN.Bai1;

interface Device {
    void turnOn();
    void turnOff();
}

class Light implements Device {
    public void turnOn() { System.out.println("Đèn: Bật sáng."); }
    public void turnOff() { System.out.println("Đèn: Tắt."); }
}

class Fan implements Device {
    public void turnOn() { System.out.println("Quạt: Đang quay."); }
    public void turnOff() { System.out.println("Quạt: Dừng quay."); }
}

class AirConditioner implements Device {
    public void turnOn() { System.out.println("Điều hòa: Đang làm mát."); }
    public void turnOff() { System.out.println("Điều hòa: Ngừng làm mát."); }
}
abstract class DeviceFactory {
    public abstract Device createDevice();
}

class LightFactory extends DeviceFactory {
    public Device createDevice() {
        System.out.println("LightFactory: Đã tạo đèn mới.");
        return new Light();
    }
}

class FanFactory extends DeviceFactory {
    public Device createDevice() {
        System.out.println("FanFactory: Đã tạo quạt mới.");
        return new Fan();
    }
}

class AirConditionerFactory extends DeviceFactory {
    public Device createDevice() {
        System.out.println("AirConditionerFactory: Đã tạo điều hòa mới.");
        return new AirConditioner();
    }
}