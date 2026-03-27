package Task3;

public class Ford extends CharacterOfScene {

    public Ford(double mass, double gripStrength, double panicLevel) {
        super("Форд", mass, gripStrength, panicLevel);
    }

    public double adaptiveResistanceBonus() {
        return 5.0;
    }

    @Override
    public double resistanceToEjection() {
        return super.resistanceToEjection() + adaptiveResistanceBonus();
    }
}