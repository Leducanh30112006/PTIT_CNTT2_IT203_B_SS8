package BTVN.Bai5;

interface Command {
    void execute();
}

class SleepModeCommand implements Command {
    private Light light;
    private AirConditioner ac;
    private Fan fan;

    public SleepModeCommand(Light light, AirConditioner ac, Fan fan) {
        this.light = light;
        this.ac = ac;
        this.fan = fan;
    }

    @Override
    public void execute() {
        System.out.println("\n--- KÍCH HOẠT KỊCH BẢN NGỦ THÔNG MINH ---");
        System.out.println("SleepMode: Đang thực hiện các bước...");
        light.off();
        ac.setTemperature(28);
        fan.setSpeed("Thấp");
        System.out.println("SleepMode: Kịch bản hoàn tất. Hệ thống bắt đầu giám sát.");
    }
}