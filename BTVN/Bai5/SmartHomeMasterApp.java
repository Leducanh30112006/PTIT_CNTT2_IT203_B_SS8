package BTVN.Bai5;

public class SmartHomeMasterApp {
    public static void main(String[] args) {
        Light light = new Light();
        AirConditioner ac = new AirConditioner();
        Fan fan = new Fan();
        TemperatureSensor sensor = new TemperatureSensor();

        sensor.attach(ac);
        sensor.attach(fan);

        Command sleepMode = new SleepModeCommand(light, ac, fan);


        sleepMode.execute();

        sensor.setTemperature(27);

        sensor.setTemperature(32);
    }
}
