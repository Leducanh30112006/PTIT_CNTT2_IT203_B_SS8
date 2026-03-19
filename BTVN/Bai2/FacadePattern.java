package BTVN.Bai2;

class Light { public void off() { System.out.println("FACADE: Tắt đèn"); } }
class Fan {
    public void off() { System.out.println("FACADE: Tắt quạt"); }
    public void setLow() { System.out.println("FACADE: Quạt chạy tốc độ thấp"); }
}
class AirConditioner {
    public void off() { System.out.println("FACADE: Tắt điều hòa"); }
    public void setTemperature(int temp) { System.out.println("FACADE: Điều hòa set " + temp + "°C"); }
}

class SmartHomeFacade {
    private Light light;
    private Fan fan;
    private AirConditioner ac;
    private TemperatureSensor sensor;

    public SmartHomeFacade(Light light, Fan fan, AirConditioner ac, TemperatureSensor sensor) {
        this.light = light;
        this.fan = fan;
        this.ac = ac;
        this.sensor = sensor;
    }

    public void leaveHome() {
        System.out.println("--- Kích hoạt chế độ rời nhà ---");
        light.off();
        fan.off();
        ac.off();
    }

    public void sleepMode() {
        System.out.println("--- Kích hoạt chế độ ngủ ---");
        light.off();
        ac.setTemperature(28);
        fan.setLow();
    }

    public void showCurrentTemperature() {
        System.out.println("Nhiệt độ hiện tại: " + sensor.getTemperatureCelsius() + "°C");
    }
}