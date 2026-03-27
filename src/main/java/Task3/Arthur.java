package Task3;

public class Arthur extends CharacterOfScene {

    public Arthur(double mass, double gripStrength, double panicLevel) {
        super("Артур", mass, gripStrength, panicLevel);
    }

    public double panicPenalty() {
        return panicLevel * 0.5;
    }

    @Override
    public double resistanceToEjection() {
        return super.resistanceToEjection() - panicPenalty();
    }
}