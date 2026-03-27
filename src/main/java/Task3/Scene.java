package Task3;

import java.util.List;

public class Scene {
    private final int chapterNumber;
    private final String chapterTitle;
    private final Spacecraft spacecraft;
    private final Space space;
    private final List<CharacterOfScene> characters;
    private final EjectionEvent ejectionEvent;

    public Scene(int chapterNumber, String chapterTitle, Spacecraft spacecraft, Space space,
                 List<CharacterOfScene> characters, EjectionEvent ejectionEvent) {
        this.chapterNumber = chapterNumber;
        this.chapterTitle = chapterTitle;
        this.spacecraft = spacecraft;
        this.space = space;
        this.characters = characters;
        this.ejectionEvent = ejectionEvent;
    }

    public boolean isReady() {
        return spacecraft != null && space != null
                && characters != null && !characters.isEmpty()
                && ejectionEvent != null;
    }

    public String buildNarration() {
        if (!isReady()) {
            return "Сцена \"" + chapterTitle + "\" не готова.";
        }

        StringBuilder sb = new StringBuilder();

        spacecraft.startEngine();

        sb.append("Зажужжал мотор корабля ").append(spacecraft.getName()).append(".\n" );

        if (ejectionEvent.canOccur()) {
            sb.append(ejectionEvent.describeAirEscape()).append(".\n");
        } else {
            sb.append("Воздух оставался внутри отсека.\n");
        }

        sb.append(spacecraft.getEngine().describeState()).append(".\n");
        sb.append(spacecraft.getCompartment().getHatch().describeState()).append(".\n");
        sb.append(spacecraft.getCompartment().getAtmosphere().describe()).append("\n");
        sb.append(space.describeState()).append("\n");
        sb.append(spacecraft.getCompartment().describeState(space.getPressure())).append(".\n");

        for (CharacterOfScene character : characters) {
            sb.append(character.describeState()).append(".\n");
        }

        if (ejectionEvent.canOccur()) {
            sb.append(ejectionEvent.describeForce()).append("\n");
            ejectionEvent.resolve();
            sb.append(ejectionEvent.describeCharacterEjection()).append("\n");

            for (CharacterOfScene character : characters) {
                sb.append(character.describeMotion()).append(".\n");
            }
        } else {
            sb.append("Выброса в космос не произошло.\n");
        }

        sb.append("Глава ").append(chapterNumber).append(".\n");
        sb.append("\"").append(chapterTitle).append("\".");

        return sb.toString();
    }
}