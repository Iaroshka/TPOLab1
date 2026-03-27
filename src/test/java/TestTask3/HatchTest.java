package TestTask3;

import Task3.Hatch;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HatchTest {

    @Test
    @DisplayName("Новый люк изначально закрыт")
    void testHatchInitiallyClosed() {
        Hatch h = new Hatch(1, 10, 100);

        assertFalse(h.isOpen());
    }

    @Test
    @DisplayName("Hatch не открывается при силе, меньше требуемой")
    void testOpenFail() {
        Hatch h = new Hatch(1, 10, 100);

        h.open(50);

        assertFalse(h.isOpen());
    }

    @Test
    @DisplayName("Hatch открывается при силе, больше требуемой")
    void testOpenSuccess() {
        Hatch h = new Hatch(1, 10, 100);

        h.open(150);

        assertTrue(h.isOpen());
    }

    @Test
    @DisplayName("Hatch открывается при силе, равной требуемой")
    void testOpenAtBoundary() {
        Hatch h = new Hatch(1, 10, 100);

        h.open(100);

        assertTrue(h.isOpen());
    }

    @Test
    @DisplayName("Hatch корректно закрывается после открытия")
    void testClose() {
        Hatch h = new Hatch(1, 10, 100);

        h.open(150);
        h.close();

        assertFalse(h.isOpen());
    }

    @Test
    @DisplayName("Метод canBeOpened возвращает false при силе ниже требуемой")
    void testCanBeOpenedFalse() {
        Hatch h = new Hatch(1, 10, 100);

        assertFalse(h.canBeOpened(99));
    }

    @Test
    @DisplayName("Метод canBeOpened возвращает true при силе, равной или превышающей требуемую")
    void testCanBeOpenedTrue() {
        Hatch h = new Hatch(1, 10, 100);

        assertTrue(h.canBeOpened(100));
        assertTrue(h.canBeOpened(150));
    }

    @Test
    @DisplayName("Hatch правильно вычисляет сопротивление открытию")
    void testOpeningResistance() {
        Hatch h = new Hatch(2, 10, 100);

        assertEquals(105, h.openingResistance());
    }

    @Test
    @DisplayName("Hatch возвращает площадь открытия, заданную в конструкторе")
    void testGetOpenArea() {
        Hatch h = new Hatch(2, 10, 100);

        assertEquals(2, h.getOpenArea());
    }

    @Test
    @DisplayName("Метод describeState возвращает корректное описание закрытого люка")
    void testDescribeStateClosed() {
        Hatch h = new Hatch(2, 10, 100);

        assertEquals(
                "Люк закрыт; площадь проема = 2.0 м², прочность = 10.0 усл. ед., минимальная сила для открытия = 100.0 Н",
                h.describeState()
        );
    }

    @Test
    @DisplayName("Метод describeState возвращает корректное описание открытого люка")
    void testDescribeStateOpen() {
        Hatch h = new Hatch(2, 10, 100);
        h.open(100);

        assertEquals(
                "Люк открыт; площадь проема = 2.0 м², прочность = 10.0 усл. ед., минимальная сила для открытия = 100.0 Н",
                h.describeState()
        );
    }
}