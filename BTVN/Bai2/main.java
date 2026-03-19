package BTVN.Bai2;

public class main {
    public static void main(String[] args) {
        Light livingRoomLight = new Light();
        Fan ceilingFan = new Fan();
        AirConditioner bedRoomAC = new AirConditioner();

        OldThermometer oldSensor = new OldThermometer();
        TemperatureSensor adapter = new ThermometerAdapter(oldSensor);

        SmartHomeFacade smartHome = new SmartHomeFacade(livingRoomLight, ceilingFan, bedRoomAC, adapter);

        System.out.println("1. XEM NHIỆT ĐỘ:");
        smartHome.showCurrentTemperature();

        System.out.println("\n2. CHẾ ĐỘ RỜI NHÀ:");
        smartHome.leaveHome();

        System.out.println("\n3. CHẾ ĐỘ NGỦ:");
        smartHome.sleepMode();
    }
}
