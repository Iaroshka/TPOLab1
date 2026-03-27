package TestTask3;

import Task3.CharacterOfScene;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CharacterOfSceneTest {

    private CharacterOfScene createCharacter(String name, double mass, double gripStrength, double panicLevel) {
        return new CharacterOfScene(name, mass, gripStrength, panicLevel) {};
    }

    @Test
    @DisplayName("Метод getName возвращает имя персонажа, переданное в конструктор")
    void testGetName() {
        CharacterOfScene c = createCharacter("Тест", 70, 10, 5);
        assertEquals("Тест", c.getName());
    }

    @Test
    @DisplayName("Метод isInSpace возвращает false для персонажа до выброса")
    void testIsInSpaceInitiallyFalse() {
        CharacterOfScene c = createCharacter("Тест", 70, 10, 5);
        assertFalse(c.isInSpace());
    }

    @Test
    @DisplayName("Метод resistanceToEjection базового персонажа учитывает массу, силу хвата и уровень паники")
    void testResistanceToEjection() {
        CharacterOfScene c = createCharacter("Тест", 70, 10, 5);
        assertEquals(30.0, c.resistanceToEjection(), 1e-9);
    }

    @Test
    @DisplayName("Метод willBeEjected возвращает true когда сила больше сопротивления выбросу")
    void testWillBeEjectedWhenForceIsGreaterThanResistance() {
        CharacterOfScene c = createCharacter("Тест", 70, 10, 5);
        assertTrue(c.willBeEjected(31));
    }

    @Test
    @DisplayName("Метод willBeEjected возвращает false когда сила равна сопротивлению выбросу")
    void testWillNotBeEjectedWhenForceEqualsResistance() {
        CharacterOfScene c = createCharacter("Тест", 70, 10, 5);
        assertFalse(c.willBeEjected(30));
    }

    @Test
    @DisplayName("Метод willBeEjected возвращает false когда сила меньше сопротивления выбросу")
    void testWillNotBeEjectedWhenForceIsLessThanResistance() {
        CharacterOfScene c = createCharacter("Тест", 70, 10, 5);
        assertFalse(c.willBeEjected(29.9));
    }

    @Test
    @DisplayName("Метод eject переводит персонажа в состояние нахождения в космосе при достаточной силе")
    void testEjectSetsInSpaceTrue() {
        CharacterOfScene c = createCharacter("Тест", 50, 10, 1);
        c.eject(100);
        assertTrue(c.isInSpace());
    }

    @Test
    @DisplayName("Метод eject не переводит персонажа в космос при недостаточной силе")
    void testEjectDoesNotSetInSpaceWhenForceIsInsufficient() {
        CharacterOfScene c = createCharacter("Тест", 70, 1000, 1);
        c.eject(10);
        assertFalse(c.isInSpace());
    }

    @Test
    @DisplayName("Метод describeMotion после выброса возвращает строку с именем и скоростью в формате с двумя знаками после запятой")
    void testDescribeMotionAfterEjection() {
        CharacterOfScene c = createCharacter("Тест", 50, 10, 1);
        c.eject(100);
        assertEquals("Тест летит со скоростью 2,00 м/с", c.describeMotion());
    }

    @Test
    @DisplayName("Метод describeMotion до выброса возвращает сообщение о том что персонаж удержался внутри отсека")
    void testDescribeMotionBeforeEjection() {
        CharacterOfScene c = createCharacter("Тест", 70, 10, 1);
        assertEquals("Тест удержался внутри отсека.", c.describeMotion());
    }

    @Test
    @DisplayName("Метод describeState возвращает полное описание состояния персонажа включая рассчитанное сопротивление")
    void testDescribeState() {
        CharacterOfScene c = createCharacter("Тест", 70, 10, 5);
        assertEquals(
                "Тест: масса = 70.0 кг, сила хвата = 10.0, уровень паники = 5.0, сопротивление выбросу = 30,00 усл. ед",
                c.describeState()
        );
    }
}