package Task3;

import java.util.ArrayList;
import java.util.List;

public class EjectionEvent {
    private Compartment compartment;
    private Space space;
    private List<CharacterOfScene> targets;
    private double impulseFactor;

    public EjectionEvent(Compartment compartment, Space space,
                         List<CharacterOfScene> targets, double impulseFactor) {
        this.compartment = compartment;
        this.space = space;
        this.targets = targets;
        this.impulseFactor = impulseFactor;
    }

    public Compartment getCompartment() {
        return compartment;
    }

    public boolean canOccur() {
        return compartment.getHatch().isOpen()
                && compartment.isDepressurizing(space.getPressure());
    }

    public double calculateEjectionForce() {
        return compartment.airOutflowRate(space.getPressure()) * impulseFactor;
    }

    public List<CharacterOfScene> resolve() {
        double force = calculateEjectionForce();
        List<CharacterOfScene> ejected = new ArrayList<>();

        for (CharacterOfScene c : targets) {
            if (c.willBeEjected(force)) {
                c.eject(force);
                ejected.add(c);
            }
        }
        return ejected;
    }

    public String describeAirEscape() {
        double flow = compartment.airOutflowRate(space.getPressure());
        return compartment.getAtmosphere().describeEscapeSound(flow)
                + " в " + space.describe();
    }

    public String describeCharacterEjection() {
        List<String> names = new ArrayList<>();

        for (CharacterOfScene c : targets) {
            if (c.isInSpace()) {
                names.add(c.getName());
            }
        }

        if (names.isEmpty()) {
            return "Никто не был выброшен наружу.";
        }

        if (names.size() == 1) {
            return names.get(0) + " вылетел в открытый космос.";
        }

        return String.join(" и ", names)
                + " вылетели в открытый космос, как конфетти из хлопушки.";
    }

    public String describeForce() {
        return "Сила выброса составила " + String.format("%.2f", calculateEjectionForce()) + " Н.";
    }
}