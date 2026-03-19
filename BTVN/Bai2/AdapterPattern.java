package BTVN.Bai2;

interface TemperatureSensor {
    double getTemperatureCelsius();
}

class OldThermometer {
    public int getTemperatureFahrenheit() {
        return 78;
    }
}

class ThermometerAdapter implements TemperatureSensor {
    private OldThermometer oldThermometer;

    public ThermometerAdapter(OldThermometer oldThermometer) {
        this.oldThermometer = oldThermometer;
    }

    @Override
    public double getTemperatureCelsius() {
        int farenheit = oldThermometer.getTemperatureFahrenheit();
        double celsius = (farenheit - 32) * 5.0 / 9.0;
        return Math.round(celsius * 10.0) / 10.0;
    }
}