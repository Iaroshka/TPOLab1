package TestTask3;

import Task3.Space;
import Task3.StarField;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SpaceTest {

    @Test
    @DisplayName("Метод isVacuum возвращает true, когда давление меньше 0.01")
    void testIsVacuumTrueWhenPressureBelowThreshold() {
        Space space = new Space(0.009, 0, TestUtils.createStarField());
        assertTrue(space.isVacuum());
    }

    @Test
    @DisplayName("Метод isVacuum возвращает false, когда давление равно 0.01")
    void testIsVacuumFalseWhenPressureEqualsThreshold() {
        Space space = new Space(0.01, 0, TestUtils.createStarField());
        assertFalse(space.isVacuum());
    }

    @Test
    @DisplayName("Метод describe возвращает описание, полученное от звездного поля")
    void testDescribe() {
        StarField starField = new StarField(100, 1.0, 1.0);
        Space space = new Space(0, 0, starField);

        assertEquals("черную пустоту, усеянную невероятно яркими светящимися точками", space.describe());
    }

    @Test
    @DisplayName("Метод visualContrast возвращает индекс мерцания звездного поля")
    void testVisualContrast() {
        StarField starField = new StarField(100, 0.5, 1);
        Space space = new Space(0, 0, starField);

        assertEquals(50.0, space.visualContrast(), 1e-9);
    }

    @Test
    @DisplayName("Метод getPressure возвращает текущее давление в космосе")
    void testGetPressure() {
        Space space = new Space(0.005, 0, TestUtils.createStarField());

        assertEquals(0.005, space.getPressure(), 1e-9);
    }

    @Test
    @DisplayName("Метод describeState возвращает описание состояния космоса как вакуума при давлении ниже порога")
    void testDescribeStateForVacuum() {
        Space space = new Space(0.005, 120, TestUtils.createStarField());

        assertEquals("Снаружи: давление = 0.005 атм, температура = 120.0 K. Это вакуум", space.describeState());
    }

    @Test
    @DisplayName("Метод describeState возвращает описание состояния космоса как не вакуума при давлении не ниже порога")
    void testDescribeStateForNonVacuum() {
        Space space = new Space(0.02, 150, TestUtils.createStarField());

        assertEquals("Снаружи: давление = 0.02 атм, температура = 150.0 K. Это не вакуум.", space.describeState());
    }
}