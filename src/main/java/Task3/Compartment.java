package Task3;

public class Compartment {
    private String name;
    private double volume;
    private Atmosphere atmosphere;
    private Hatch hatch;

    public Compartment(String name, double volume, Atmosphere atmosphere, Hatch hatch) {
        this.name = name;
        this.volume = volume;
        this.atmosphere = atmosphere;
        this.hatch = hatch;
    }

    public double pressureDifference(double externalPressure) {
        return atmosphere.getPressure() - externalPressure;
    }

    public boolean isDepressurizing(double externalPressure) {
        return hatch.isOpen() && pressureDifference(externalPressure) > 0;
    }

    public double airOutflowRate(double externalPressure) {
        if (!isDepressurizing(externalPressure)) return 0;
        double diff = pressureDifference(externalPressure);
        return hatch.getOpenArea() * diff * 10;
    }

    public boolean canLaunchObjectsOut() {
        return hatch.isOpen();
    }

    public Atmosphere getAtmosphere() {
        return atmosphere;
    }

    public Hatch getHatch() {
        return hatch;
    }

    public String getName() {
        return name;
    }

    public String describeState(double externalPressure) {
        return "Отсек \"" + name + "\": объем = " + volume + " м³"
                + ". " + (isDepressurizing(externalPressure)
                ? "Идет разгерметизация"
                : "Разгерметизации нет")
                + "; перепад давления = " + String.format("%.2f", pressureDifference(externalPressure))
                + " атм, скорость утечки воздуха = "
                + String.format("%.2f", airOutflowRate(externalPressure)) + " усл. ед.";
    }
}