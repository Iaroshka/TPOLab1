package Task3;

public class Engine {
    private boolean active;
    private final double power;
    private double rpm;
    private final double whistleThreshold;
    private final double roarThreshold;

    public Engine(double power, double whistleThreshold, double roarThreshold) {
        this.power = power;
        this.whistleThreshold = whistleThreshold;
        this.roarThreshold = roarThreshold;
    }

    public void start(double targetRpm) {
        this.rpm = targetRpm;
        this.active = true;
    }

    public void stop() {
        this.rpm = 0;
        this.active = false;
    }

    public String soundProfile() {
        if (rpm == 0) return "тишина";
        if (rpm < whistleThreshold) return "жужжание";
        if (rpm < roarThreshold) return "тоненький свист";
        return "рев воздуха";
    }

    public double vibrationLevel() {
        return power * rpm / 1000.0;
    }

    public boolean isActive() {
        return active;
    }

    public String describeState() {
        return "Двигатель " + (active ? "запущен" : "выключен")
                + ": мощность = " + power + " кВт"
                + ", обороты = " + rpm + " об/мин"
                + ", уровень вибрации = " + String.format("%.2f", vibrationLevel()) + " усл. ед";
    }
}