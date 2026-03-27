package Task3;

public class Atmosphere {
    private double pressure;
    private double temperature;
    private double oxygenRatio;

    public Atmosphere(double pressure, double temperature, double oxygenRatio) {
        this.pressure = pressure;
        this.temperature = temperature;
        this.oxygenRatio = oxygenRatio;
    }

    public boolean supportsBreathing() {
        return oxygenRatio > 0.15 && oxygenRatio < 0.3;
    }

    public double densityFactor() {
        return pressure / Math.max(temperature, 1);
    }

    public double expansionPotential(double externalPressure) {
        return Math.max(0, pressure - externalPressure);
    }

    public String describeEscapeSound(double flowRate) {
        if (flowRate < 1) return "Едва слышный воздух уходил наружу ";
        if (flowRate < 5) return "Тоненький свист перерос в шипение воздуха ";
        return "Тоненький свист перерос в рев воздуха, вырывающегося";
    }

    public double getPressure() {
        return pressure;
    }

    public String describe() {
        return "Атмосфера отсека: давление = " + pressure + " атм, температура = "
                + temperature + " K, доля кислорода = " + oxygenRatio
                + ". Для дыхания она " + (supportsBreathing() ? "пригодна" : "непригодна") + ".";
    }
}