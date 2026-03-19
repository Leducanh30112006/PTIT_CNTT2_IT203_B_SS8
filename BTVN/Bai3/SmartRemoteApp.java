package BTVN.Bai3;

public class SmartRemoteApp {
    public static void main(String[] args) {
        Light livingRoomLight = new Light();
        AirConditioner bedroomAC = new AirConditioner();

        RemoteControl remote = new RemoteControl();

        remote.setCommand(1, new LightOnCommand(livingRoomLight));
        remote.pressButton(1);

        remote.setCommand(2, new LightOffCommand(livingRoomLight));
        remote.pressButton(2);

        remote.pressUndo();

        System.out.println("--------------------");

        // --- Kịch bản 2: Điều hòa ---
        remote.setCommand(3, new ACSetTemperatureCommand(bedroomAC, 26));
        remote.pressButton(3);

        remote.pressUndo();
    }
}
