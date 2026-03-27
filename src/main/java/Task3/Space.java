package Task3;

public class Space {
    private double pressure;
    private double temperature;
    private StarField starField;

    public Space(double pressure, double temperature, StarField starField) {
        this.pressure = pressure;
        this.temperature = temperature;
        this.starField = starField;
    }

    public boolean isVacuum() {
        return pressure < 0.01;
    }

    public String describe() {
        return starField.describe();
    }

    public double visualContrast() {
        return starField.sparkleIndex();
    }

    public double getPressure() {
        return pressure;
    }


    public String describeState() {
        return "Снаружи: давление = " + pressure + " атм, температура = "
                + temperature + " K. Это "
                + (isVacuum() ? "вакуум" : "не вакуум" + ".");
    }
}