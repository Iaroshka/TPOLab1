package Task3;

public abstract class CharacterOfScene {
    protected String name;
    protected double mass;
    protected double gripStrength;
    protected double panicLevel;
    protected boolean inSpace;
    protected double velocity;

    public CharacterOfScene(String name, double mass, double gripStrength, double panicLevel) {
        this.name = name;
        this.mass = mass;
        this.gripStrength = gripStrength;
        this.panicLevel = panicLevel;
    }

    public String getName() {
        return name;
    }

    public boolean isInSpace() {
        return inSpace;
    }

    public double resistanceToEjection() {
        return mass * 0.3 + gripStrength - panicLevel * 0.2;
    }

    public boolean willBeEjected(double force) {
        return force > resistanceToEjection();
    }

    public void eject(double force) {
        if (willBeEjected(force)) {
            inSpace = true;
            velocity = force / mass;
        }
    }

    public String describeMotion() {
        if (inSpace) {
            return name + " летит со скоростью " + String.format("%.2f", velocity) + " м/с";
        }
        return name + " удержался внутри отсека";
    }

    public String describeState() {
        return name
                + ": масса = " + mass + " кг"
                + ", сила хвата = " + gripStrength
                + ", уровень паники = " + panicLevel
                + ", сопротивление выбросу = " + String.format("%.2f", resistanceToEjection()) + " усл. ед";
    }
}