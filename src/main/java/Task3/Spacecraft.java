package Task3;

public class Spacecraft {
    private String name;
    private Engine engine;
    private Compartment compartment;

    public Spacecraft(String name, Engine engine, Compartment compartment) {
        this.name = name;
        this.engine = engine;
        this.compartment = compartment;
    }

    public void startEngine() {
        engine.start(5000);
    }

    public boolean canEjectToSpace() {
        return engine.isActive()
                && compartment.getHatch().isOpen()
                && compartment.isDepressurizing(0);
    }

    public double currentVibrationLevel() {
        return engine.vibrationLevel();
    }

    public Engine getEngine() {
        return engine;
    }

    public Compartment getCompartment() {
        return compartment;
    }

    public String getName() {
        return name;
    }
}
