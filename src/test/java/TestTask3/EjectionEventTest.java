package TestTask3;

import Task3.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EjectionEventTest {

    @Test
    @DisplayName("Метод canOccur возвращает true, когда люк открыт и в отсеке идет разгерметизация")
    void testCanOccurWhenHatchIsOpenAndPressureDifferenceExists() {
        EjectionEvent e = TestUtils.createEvent();
        e.getCompartment().getHatch().open(1000);

        assertTrue(e.canOccur());
    }

    @Test
    @DisplayName("Метод canOccur возвращает false, когда люк закрыт даже при наличии перепада давления")
    void testCanOccurReturnsFalseWhenHatchIsClosed() {
        EjectionEvent e = TestUtils.createEvent();

        assertFalse(e.canOccur());
    }

    @Test
    @DisplayName("Метод canOccur возвращает false, когда перепада давления нет даже при открытом люке")
    void testCanOccurReturnsFalseWhenNoPressureDifference() {
        Compartment compartment = TestUtils.createCompartment();
        compartment.getHatch().open(1000);

        Space space = new Space(10, 0, TestUtils.createStarField());
        List<CharacterOfScene> chars = List.of(
                new Ford(70, 10, 1),
                new Arthur(70, 10, 5)
        );
        EjectionEvent event = new EjectionEvent(compartment, space, chars, 10);

        assertFalse(event.canOccur());
    }

    @Test
    @DisplayName("Метод calculateEjectionForce рассчитывает силу выброса как произведение скорости утечки воздуха на impulseFactor")
    void testCalculateEjectionForce() {
        EjectionEvent e = TestUtils.createEvent();
        e.getCompartment().getHatch().open(1000);

        double expected = e.getCompartment().airOutflowRate(0) * 10;

        assertEquals(expected, e.calculateEjectionForce(), 1e-9);
    }

    @Test
    @DisplayName("Метод resolve возвращает список персонажей, которые были выброшены в космос")
    void testResolveReturnsEjectedCharacters() {
        EjectionEvent e = TestUtils.createEvent();
        e.getCompartment().getHatch().open(1000);

        List<CharacterOfScene> result = e.resolve();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertTrue(result.stream().allMatch(CharacterOfScene::isInSpace));
    }

    @Test
    @DisplayName("Метод resolve не выбрасывает персонажей, если сила выброса недостаточна")
    void testResolveReturnsEmptyListWhenForceIsTooSmall() {
        Compartment compartment = TestUtils.createCompartment();
        compartment.getHatch().open(1);

        Space space = new Space(9.9, 0, TestUtils.createStarField());
        List<CharacterOfScene> chars = List.of(
                new Ford(70, 1000, 1000),
                new Arthur(70, 1000, 1000)
        );
        EjectionEvent event = new EjectionEvent(compartment, space, chars, 0.0001);

        List<CharacterOfScene> result = event.resolve();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertTrue(chars.stream().noneMatch(CharacterOfScene::isInSpace));
    }

    @Test
    @DisplayName("Метод describeAirEscape возвращает описание утечки воздуха в космос")
    void testDescribeAirEscapeReturnsMeaningfulDescription() {
        EjectionEvent e = TestUtils.createEvent();
        e.getCompartment().getHatch().open(1000);

        String desc = e.describeAirEscape();

        assertNotNull(desc);
        assertFalse(desc.isBlank());
        assertTrue(desc.contains("в"));
    }

    @Test
    @DisplayName("Метод describeCharacterEjection возвращает сообщение, что никто не был выброшен, если персонажи остались в отсеке")
    void testDescribeCharacterEjectionWhenNobodyWasEjected() {
        EjectionEvent e = TestUtils.createEvent();

        String desc = e.describeCharacterEjection();

        assertEquals("Никто не был выброшен наружу.", desc);
    }

    @Test
    @DisplayName("Метод describeCharacterEjection возвращает сообщение об одном выброшенном персонаже")
    void testDescribeCharacterEjectionWhenOneCharacterWasEjected() {
        CharacterOfScene ford = new Ford(70, 10, 1);

        Compartment compartment = TestUtils.createCompartment();
        compartment.getHatch().open(1000);

        Space space = new Space(0, 0, TestUtils.createStarField());
        EjectionEvent event = new EjectionEvent(compartment, space, List.of(ford), 10);

        event.resolve();

        String desc = event.describeCharacterEjection();

        assertEquals("Форд вылетел в открытый космос.", desc);
    }

    @Test
    @DisplayName("Метод describeCharacterEjection возвращает сообщение о нескольких выброшенных персонажах")
    void testDescribeCharacterEjectionWhenSeveralCharactersWereEjected() {
        EjectionEvent e = TestUtils.createEvent();
        e.getCompartment().getHatch().open(1000);

        e.resolve();

        String desc = e.describeCharacterEjection();

        assertTrue(desc.contains("вылетели в открытый космос"));
        assertTrue(desc.contains("Форд"));
        assertTrue(desc.contains("Артур"));
    }

    @Test
    @DisplayName("Метод describeForce возвращает строку с силой выброса в ньютонах")
    void testDescribeForceReturnsFormattedDescription() {
        EjectionEvent e = TestUtils.createEvent();
        e.getCompartment().getHatch().open(1000);

        String desc = e.describeForce();

        assertNotNull(desc);
        assertTrue(desc.startsWith("Сила выброса составила "));
        assertTrue(desc.endsWith(" Н."));
    }
}