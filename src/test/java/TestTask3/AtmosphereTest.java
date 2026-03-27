package TestTask3;

import Task3.Atmosphere;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AtmosphereTest {

    @Test
    @DisplayName("Метод supportsBreathing возвращает true при доле кислорода внутри допустимого диапазона")
    void testSupportsBreathing() {
        Atmosphere a = new Atmosphere(1, 300, 0.21);
        assertTrue(a.supportsBreathing());
    }

    @Test
    @DisplayName("Метод supportsBreathing возвращает false при доле кислорода ниже допустимого диапазона")
    void testNoBreathingLowOxygen() {
        Atmosphere a = new Atmosphere(1, 300, 0.1);
        assertFalse(a.supportsBreathing());
    }

    @Test
    @DisplayName("Метод supportsBreathing возвращает false при доле кислорода на нижней границе диапазона")
    void testNoBreathingAtLowerBoundary() {
        Atmosphere a = new Atmosphere(1, 300, 0.15);
        assertFalse(a.supportsBreathing());
    }

    @Test
    @DisplayName("Метод supportsBreathing возвращает false при доле кислорода на верхней границе диапазона")
    void testNoBreathingAtUpperBoundary() {
        Atmosphere a = new Atmosphere(1, 300, 0.3);
        assertFalse(a.supportsBreathing());
    }

    @Test
    @DisplayName("Метод densityFactor возвращает отношение давления к температуре при температуре больше единицы")
    void testDensityFactorWithNormalTemperature() {
        Atmosphere a = new Atmosphere(10, 5, 0.21);
        assertEquals(2.0, a.densityFactor(), 1e-9);
    }

    @Test
    @DisplayName("Метод densityFactor использует единицу как минимальную температуру для расчета")
    void testDensityFactorWithTemperatureLessThanOne() {
        Atmosphere a = new Atmosphere(10, 0, 0.21);
        assertEquals(10.0, a.densityFactor(), 1e-9);
    }

    @Test
    @DisplayName("Метод expansionPotential возвращает разницу между внутренним и внешним давлением при большем внутреннем давлении")
    void testExpansionPotential() {
        Atmosphere a = new Atmosphere(10, 300, 0.2);
        assertEquals(7.0, a.expansionPotential(3), 1e-9);
    }

    @Test
    @DisplayName("Метод expansionPotential возвращает ноль при равном внутреннем и внешнем давлении")
    void testExpansionPotentialZeroAtEqualPressure() {
        Atmosphere a = new Atmosphere(10, 300, 0.2);
        assertEquals(0.0, a.expansionPotential(10), 1e-9);
    }

    @Test
    @DisplayName("Метод expansionPotential возвращает ноль когда внешнее давление больше внутреннего")
    void testExpansionPotentialZeroWhenExternalPressureIsHigher() {
        Atmosphere a = new Atmosphere(10, 300, 0.2);
        assertEquals(0.0, a.expansionPotential(15), 1e-9);
    }

    @Test
    @DisplayName("Метод describeEscapeSound возвращает описание едва слышного выхода воздуха при скорости потока меньше 1")
    void testDescribeEscapeSoundQuietHiss() {
        Atmosphere a = new Atmosphere(10, 300, 0.21);
        assertEquals("Едва слышный воздух уходил наружу ", a.describeEscapeSound(0.5));
    }

    @Test
    @DisplayName("Метод describeEscapeSound возвращает описание шипения воздуха при скорости потока от 1 до 5")
    void testDescribeEscapeSoundWhistle() {
        Atmosphere a = new Atmosphere(10, 300, 0.21);
        assertEquals("Тоненький свист перерос в шипение воздуха ", a.describeEscapeSound(3));
    }

    @Test
    @DisplayName("Метод describeEscapeSound возвращает описание рева воздуха при скорости потока не меньше 5")
    void testDescribeEscapeSoundRoar() {
        Atmosphere a = new Atmosphere(10, 300, 0.21);
        assertEquals("Тоненький свист перерос в рев воздуха, вырывающегося", a.describeEscapeSound(5));
    }

    @Test
    @DisplayName("Метод getPressure возвращает текущее давление атмосферы")
    void testGetPressure() {
        Atmosphere a = new Atmosphere(10, 300, 0.21);
        assertEquals(10.0, a.getPressure(), 1e-9);
    }

    @Test
    @DisplayName("Метод describe возвращает описание атмосферы с признаком пригодности для дыхания")
    void testDescribeForBreathableAtmosphere() {
        Atmosphere a = new Atmosphere(1.0, 300, 0.21);

        assertEquals(
                "Атмосфера отсека: давление = 1.0 атм, температура = 300.0 K, доля кислорода = 0.21. Для дыхания она пригодна.",
                a.describe()
        );
    }

    @Test
    @DisplayName("Метод describe возвращает описание атмосферы с признаком непригодности для дыхания")
    void testDescribeForNonBreathableAtmosphere() {
        Atmosphere a = new Atmosphere(1.0, 300, 0.1);

        assertEquals(
                "Атмосфера отсека: давление = 1.0 атм, температура = 300.0 K, доля кислорода = 0.1. Для дыхания она непригодна.",
                a.describe()
        );
    }
}