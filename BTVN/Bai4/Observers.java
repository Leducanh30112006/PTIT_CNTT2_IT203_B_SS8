package BTVN.Bai4;

class Fan implements Observer {
    @Override
    public void update(int temperature) {
        if (temperature < 20) {
            System.out.println("Quạt: Nhiệt độ thấp, tự động TẮT.");
        } else if (temperature <= 25) {
            System.out.println("Quạt: Nhiệt độ vừa phải, chạy tốc độ trung bình.");
        } else {
            System.out.println("Quạt: Nhiệt độ cao, chạy tốc độ MẠNH.");
        }
    }
}

class Humidifier implements Observer {
    @Override
    public void update(int temperature) {
        System.out.println("Máy tạo ẩm: Đang điều chỉnh độ ẩm tối ưu cho nhiệt độ " + temperature + "°C.");
    }
}