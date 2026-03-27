package TestTask3;

import Task3.StarField;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StarFieldTest {

    @Test
    @DisplayName("Метод isIncrediblyBright возвращает true, когда индекс мерцания больше 0.9")
    void testIsIncrediblyBrightTrue() {
        StarField starField = new StarField(1, 1.0, 1.0);

        assertTrue(starField.isIncrediblyBright());
    }

    @Test
    @DisplayName("Метод isIncrediblyBright возвращает false, когда индекс мерцания равен 0.9")
    void testIsIncrediblyBrightFalseAtBoundary() {
        StarField starField = new StarField(1, 0.9, 1.0);

        assertFalse(starField.isIncrediblyBright());
    }

    @Test
    @DisplayName("Метод describe возвращает описание невероятно яркого звездного поля")
    void testDescribeForBrightStarField() {
        StarField starField = new StarField(1, 1.0, 1.0);

        assertEquals("черную пустоту, усеянную невероятно яркими светящимися точками", starField.describe());
    }

    @Test
    @DisplayName("Метод describe возвращает описание обычного звездного поля")
    void testDescribeForRegularStarField() {
        StarField starField = new StarField(1, 0.5, 1.0);

        assertEquals("темное пространство со звездами", starField.describe());
    }

    @Test
    @DisplayName("Метод sparkleIndex корректно вычисляет индекс мерцания при darknessLevel больше 0.1")
    void testSparkleIndexNormalCase() {
        StarField starField = new StarField(100, 1.0, 1.0);

        assertEquals(100.0, starField.sparkleIndex(), 1e-9);
    }

    @Test
    @DisplayName("Метод sparkleIndex использует минимальное значение 0.1 для darknessLevel меньше 0.1")
    void testSparkleIndexUsesMinimumDarknessLevel() {
        StarField starField = new StarField(100, 0.5, 0.0);

        assertEquals(500.0, starField.sparkleIndex(), 1e-9);
    }

    @Test
    @DisplayName("Метод sparkleIndex использует фактическое значение darknessLevel, когда оно равно 0.1")
    void testSparkleIndexAtMinimumBoundary() {
        StarField starField = new StarField(10, 0.5, 0.1);

        assertEquals(50.0, starField.sparkleIndex(), 1e-9);
    }
}