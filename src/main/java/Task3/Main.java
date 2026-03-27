package Task3;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine(12, 1000, 3000);

        Hatch hatch = new Hatch(2.5, 8, 10);
        hatch.open(15);

        Atmosphere atmosphere = new Atmosphere(1.0, 293, 0.21);
        Compartment compartment = new Compartment("Главный отсек", 120, atmosphere, hatch);

        Spacecraft spacecraft = new Spacecraft("Малыш", engine, compartment);

        StarField starField = new StarField(10, 0.01, 100.0);
        Space space = new Space(0.0, 3.0, starField);

        Arthur arthur = new Arthur(75, 10, 8);
        Ford ford = new Ford(80, 12, 3);

        List<CharacterOfScene> characters = List.of(arthur, ford);

        EjectionEvent ejectionEvent = new EjectionEvent(compartment, space, characters, 5000);

        Scene scene = new Scene(
                8,
                "Вылет в космос",
                spacecraft,
                space,
                characters,
                ejectionEvent
        );

        System.out.println(scene.buildNarration());
    }
}