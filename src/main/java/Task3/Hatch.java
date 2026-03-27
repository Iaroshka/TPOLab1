package Task3;

public class Hatch {
    private boolean open;
    private double openArea;
    private double durability;
    private double requiredForceToOpen;

    public Hatch(double openArea, double durability, double requiredForceToOpen) {
        this.openArea = openArea;
        this.durability = durability;
        this.requiredForceToOpen = requiredForceToOpen;
    }

    public void open(double appliedForce) {
        if (canBeOpened(appliedForce)) {
            open = true;
        }
    }

    public void close() {
        open = false;
    }

    public boolean isOpen() {
        return open;
    }

    public boolean canBeOpened(double appliedForce) {
        return appliedForce >= requiredForceToOpen;
    }

    public double openingResistance() {
        return durability * 0.5 + requiredForceToOpen;
    }

    public double getOpenArea() {
        return openArea;
    }


    public String describeState() {
        return "Люк " + (open ? "открыт" : "закрыт")
                + "; площадь проема = " + openArea + " м²"
                + ", прочность = " + durability + " усл. ед."
                + ", минимальная сила для открытия = " + requiredForceToOpen + " Н";
    }
}