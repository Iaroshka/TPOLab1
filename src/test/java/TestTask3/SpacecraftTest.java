package TestTask3;

import Task3.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SpacecraftTest {

    @Test
    @DisplayName("Метод startEngine запускает двигатель на корабле")
    void testStartEngine() {
        Spacecraft sc = TestUtils.createSpacecraft();

        sc.startEngine();

        assertTrue(sc.getEngine().isActive());
    }

    @Test
    @DisplayName("Метод startEngine запускает двигатель корабля на 5000 оборотах в минуту")
    void testStartEngineSetsRpmTo5000() {
        Spacecraft sc = TestUtils.createSpacecraft();

        sc.startEngine();

        assertEquals("рев воздуха", sc.getEngine().soundProfile());
        assertEquals(50.0, sc.currentVibrationLevel());
    }

    @Test
    @DisplayName("Метод currentVibrationLevel возвращает 0 до запуска двигателя")
    void testCurrentVibrationLevelBeforeStart() {
        Spacecraft sc = TestUtils.createSpacecraft();

        assertEquals(0.0, sc.currentVibrationLevel());
    }

    @Test
    @DisplayName("Метод currentVibrationLevel возвращает уровень вибрации двигателя после запуска")
    void testCurrentVibrationLevel() {
        Spacecraft sc = TestUtils.createSpacecraft();

        sc.startEngine();

        assertEquals(50, sc.currentVibrationLevel());
    }

    @Test
    @DisplayName("Spacecraft может выбрасывать объекты в космос при работающем двигателе, открытом люке и разгерметизации")
    void testCanEjectTrue() {
        Spacecraft sc = TestUtils.createSpacecraft();

        sc.startEngine();
        sc.getCompartment().getHatch().open(1000);

        assertTrue(sc.canEjectToSpace());
    }

    @Test
    @DisplayName("Spacecraft не может выбрасывать объекты в космос при выключенном двигателе")
    void testCanEjectFalseEngineOff() {
        Spacecraft sc = TestUtils.createSpacecraft();

        sc.getCompartment().getHatch().open(1000);

        assertFalse(sc.canEjectToSpace());
    }

    @Test
    @DisplayName("Spacecraft не может выбрасывать объекты в космос при закрытом люке")
    void testCanEjectFalseHatchClosed() {
        Spacecraft sc = TestUtils.createSpacecraft();

        sc.startEngine();

        assertFalse(sc.canEjectToSpace());
    }

    @Test
    @DisplayName("Spacecraft не может выбрасывать объекты в космос без разгерметизации отсека")
    void testCanEjectFalseNoDepressurization() {
        Engine engine = new Engine(10, 2000, 4000);
        Atmosphere atmosphere = new Atmosphere(0, 300, 0.21);
        Hatch hatch = new Hatch(0, 10, 100);
        Compartment compartment = new Compartment("main", 100, atmosphere, hatch);
        Spacecraft sc = new Spacecraft("ship", engine, compartment);

        sc.startEngine();
        sc.getCompartment().getHatch().open(1000);

        assertFalse(sc.canEjectToSpace());
    }

    @Test
    @DisplayName("Метод getEngine возвращает двигатель корабля")
    void testGetEngine() {
        Spacecraft sc = TestUtils.createSpacecraft();

        assertNotNull(sc.getEngine());
    }

    @Test
    @DisplayName("Метод getCompartment возвращает отсек корабля")
    void testGetCompartment() {
        Spacecraft sc = TestUtils.createSpacecraft();

        assertNotNull(sc.getCompartment());
    }

    @Test
    @DisplayName("Метод getName возвращает отсек корабля")
    void testGetName() {
        Spacecraft sc = TestUtils.createSpacecraft();

        assertEquals("ship", sc.getName());
    }
}