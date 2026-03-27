package TestTask3;

import Task3.Engine;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EngineTest {

    @Test
    @DisplayName("Новый двигатель изначально выключен")
    void testEngineInitiallyInactive() {
        Engine e = new Engine(10, 2000, 4000);

        assertFalse(e.isActive());
    }

    @Test
    @DisplayName("Engine запускается и после остановки становится неактивным")
    void testStartStop() {
        Engine e = new Engine(10, 2000, 4000);

        e.start(3000);
        assertTrue(e.isActive());

        e.stop();
        assertFalse(e.isActive());
    }

    @Test
    @DisplayName("Engine после запуска с нулевыми оборотами считается активным")
    void testStartWithZeroRpmStillActive() {
        Engine e = new Engine(10, 2000, 4000);

        e.start(0);

        assertTrue(e.isActive());
    }

    @Test
    @DisplayName("Engine возвращает 'тишина' при нулевых оборотах")
    void testSoundProfileSilence() {
        Engine e = new Engine(10, 2000, 4000);

        e.start(0);

        assertEquals("тишина", e.soundProfile());
    }

    @Test
    @DisplayName("Engine возвращает 'жужжание' при оборотах ниже порога свиста")
    void testSoundProfileBuzzing() {
        Engine e = new Engine(10, 2000, 4000);

        e.start(1000);

        assertEquals("жужжание", e.soundProfile());
    }

    @Test
    @DisplayName("Engine возвращает 'тоненький свист' при оборотах на пороге свиста и ниже порога рева")
    void testSoundProfileWhistle() {
        Engine e = new Engine(10, 2000, 4000);

        e.start(2000);
        assertEquals("тоненький свист", e.soundProfile());

        e.start(3000);
        assertEquals("тоненький свист", e.soundProfile());
    }

    @Test
    @DisplayName("Engine возвращает 'рев воздуха' при оборотах на пороге рева и выше")
    void testSoundProfileRoar() {
        Engine e = new Engine(10, 2000, 4000);

        e.start(4000);
        assertEquals("рев воздуха", e.soundProfile());

        e.start(5000);
        assertEquals("рев воздуха", e.soundProfile());
    }

    @Test
    @DisplayName("Engine правильно вычисляет уровень вибрации для ненулевых оборотов")
    void testVibrationLevel() {
        Engine e = new Engine(10, 2000, 4000);

        e.start(1000);
        assertEquals(10, e.vibrationLevel());

        e.start(2500);
        assertEquals(25, e.vibrationLevel());
    }

    @Test
    @DisplayName("Engine после остановки имеет нулевую вибрацию")
    void testVibrationLevelAfterStop() {
        Engine e = new Engine(10, 2000, 4000);

        e.start(3000);
        e.stop();

        assertEquals(0, e.vibrationLevel());
    }

    @Test
    @DisplayName("Метод describeState возвращает корректное описание выключенного двигателя")
    void testDescribeStateWhenInactive() {
        Engine e = new Engine(10, 2000, 4000);

        assertEquals(
                "Двигатель выключен: мощность = 10.0 кВт, обороты = 0.0 об/мин, уровень вибрации = 0,00 усл. ед",
                e.describeState()
        );
    }

    @Test
    @DisplayName("Метод describeState возвращает корректное описание запущенного двигателя")
    void testDescribeStateWhenActive() {
        Engine e = new Engine(10, 2000, 4000);
        e.start(3000);

        assertEquals(
                "Двигатель запущен: мощность = 10.0 кВт, обороты = 3000.0 об/мин, уровень вибрации = 30,00 усл. ед",
                e.describeState()
        );
    }
}