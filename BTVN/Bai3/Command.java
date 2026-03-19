package BTVN.Bai3;

interface Command {
    void execute();
    void undo();
}

class AirConditioner {
    private int temperature = 25; // Mặc định

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Điều hòa: Nhiệt độ = " + temperature);
    }

    public int getTemperature() { return temperature; }
}

class Light {
    public void on() { System.out.println("Đèn: Bật"); }
    public void off() { System.out.println("Đèn: Tắt"); }
}

// Command cho Đèn
class LightOnCommand implements Command {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
    public void undo() { light.off(); }
}

class LightOffCommand implements Command {
    private Light light;
    public LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
    public void undo() { light.on(); }
}

class ACSetTemperatureCommand implements Command {
    private AirConditioner ac;
    private int prevTemperature;
    private int newTemperature;

    public ACSetTemperatureCommand(AirConditioner ac, int newTemp) {
        this.ac = ac;
        this.newTemperature = newTemp;
    }

    public void execute() {
        prevTemperature = ac.getTemperature();
        ac.setTemperature(newTemperature);
    }

    public void undo() {
        System.out.print("Undo: ");
        ac.setTemperature(prevTemperature);
    }
}