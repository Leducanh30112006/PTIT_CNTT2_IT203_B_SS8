package BTVN.Bai5;

interface Observer {
    void update(int temperature);
}

class Light {
    public void off() { System.out.println("Đèn: Đã tắt."); }
}

class Fan implements Observer {
    private String speed = "Tắt";

    public void setSpeed(String speed) {
        this.speed = speed;
        System.out.println("Quạt: Chạy tốc độ " + speed);
    }

    @Override
    public void update(int temperature) {
        if (temperature > 30) {
            setSpeed("MẠNH (Tự động do nóng)");
        }
    }
}

class AirConditioner implements Observer {
    private int temperature = 25;

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Điều hòa: Nhiệt độ = " + temperature + "°C");
    }

    @Override
    public void update(int temperature) {
        if (temperature > 30 && this.temperature > 26) {
            System.out.print("Hệ thống tự động: ");
            setTemperature(26);
        }
    }
}