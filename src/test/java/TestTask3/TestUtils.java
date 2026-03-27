package TestTask3;

import Task3.*;
import java.util.List;

public class TestUtils {

    public static Scene createValidScene() {
        Spacecraft sc = createSpacecraft();
        Space space = new Space(0, 0, createStarField());
        List<CharacterOfScene> chars = List.of(
                new Ford(70, 10, 1),
                new Arthur(70, 10, 5)
        );
        EjectionEvent event = new EjectionEvent(
                sc.getCompartment(), space, chars, 10
        );

        return new Scene(8, "test", sc, space, chars, event);
    }

    public static Spacecraft createSpacecraft() {
        Engine engine = new Engine(10, 2000, 4000);
        Compartment comp = createCompartment();
        return new Spacecraft("ship", engine, comp);
    }

    public static Compartment createCompartment() {
        Atmosphere atm = new Atmosphere(10, 300, 0.21);
        Hatch hatch = new Hatch(2, 10, 100);
        return new Compartment("main", 100, atm, hatch);
    }

    public static StarField createStarField() {
        return new StarField(100, 0.9, 1);
    }

    public static EjectionEvent createEvent() {
        Compartment c = createCompartment();
        Space s = new Space(0, 0, createStarField());
        List<CharacterOfScene> chars = List.of(
                new Ford(70, 10, 1),
                new Arthur(70, 10, 5)
        );
        return new EjectionEvent(c, s, chars, 10);
    }
}