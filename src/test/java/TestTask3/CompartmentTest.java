package TestTask3;

import Task3.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CompartmentTest {

    @Test
    @DisplayName("Метод pressureDifference возвращает разницу между внутренним и внешним давлением")
    void testPressureDifference() {
        Compartment compartment = TestUtils.createCompartment();

        assertEquals(10.0, compartment.pressureDifference(0.0));
    }

    @Test
    @DisplayName("Метод pressureDifference возвращает отрицательное значение, когда внешнее давление выше внутреннего")
    void testPressureDifferenceNegative() {
        Compartment compartment = TestUtils.createCompartment();

        assertEquals(-2.0, compartment.pressureDifference(12.0));
    }

    @Test
    @DisplayName("Метод isDepressurizing возвращает false, когда люк закрыт")
    void testIsDepressurizingFalseWhenHatchClosed() {
        Compartment compartment = TestUtils.createCompartment();

        assertFalse(compartment.isDepressurizing(0.0));
    }

    @Test
    @DisplayName("Метод isDepressurizing возвращает true, когда люк открыт и внутреннее давление больше внешнего")
    void testIsDepressurizingTrueWhenHatchOpenAndPressureDifferencePositive() {
        Compartment compartment = TestUtils.createCompartment();
        compartment.getHatch().open(100);

        assertTrue(compartment.isDepressurizing(0.0));
    }

    @Test
    @DisplayName("Метод isDepressurizing возвращает false, когда люк открыт, но внутреннее давление не больше внешнего")
    void testIsDepressurizingFalseWhenPressureDifferenceIsNotPositive() {
        Atmosphere atmosphere = new Atmosphere(10, 300, 0.21);
        Hatch hatch = new Hatch(2, 10, 100);
        Compartment compartment = new Compartment("main", 100, atmosphere, hatch);
        compartment.getHatch().open(100);

        assertFalse(compartment.isDepressurizing(10.0));
    }

    @Test
    @DisplayName("Метод airOutflowRate возвращает 0, когда разгерметизация не происходит")
    void testAirOutflowRateReturnsZeroWhenNotDepressurizing() {
        Compartment compartment = TestUtils.createCompartment();

        assertEquals(0.0, compartment.airOutflowRate(0.0));
    }

    @Test
    @DisplayName("Метод airOutflowRate корректно рассчитывает скорость выхода воздуха при разгерметизации")
    void testAirOutflowRateCalculatedCorrectlyWhenDepressurizing() {
        Compartment compartment = TestUtils.createCompartment();
        compartment.getHatch().open(100);

        assertEquals(200.0, compartment.airOutflowRate(0.0));
    }

    @Test
    @DisplayName("Метод canLaunchObjectsOut возвращает false, когда люк закрыт")
    void testCanLaunchObjectsOutFalseWhenHatchClosed() {
        Compartment compartment = TestUtils.createCompartment();

        assertFalse(compartment.canLaunchObjectsOut());
    }

    @Test
    @DisplayName("Метод canLaunchObjectsOut возвращает true, когда люк открыт")
    void testCanLaunchObjectsOutTrueWhenHatchOpen() {
        Compartment compartment = TestUtils.createCompartment();
        compartment.getHatch().open(100);

        assertTrue(compartment.canLaunchObjectsOut());
    }

    @Test
    @DisplayName("Метод getAtmosphere возвращает атмосферу отсека")
    void testGetAtmosphere() {
        Compartment compartment = TestUtils.createCompartment();

        assertNotNull(compartment.getAtmosphere());
    }

    @Test
    @DisplayName("Метод getHatch возвращает люк отсека")
    void testGetHatch() {
        Compartment compartment = TestUtils.createCompartment();

        assertNotNull(compartment.getHatch());
    }

    @Test
    @DisplayName("Метод getName возвращает имя отсека, переданное в конструктор")
    void testGetName() {
        Compartment compartment = TestUtils.createCompartment();

        assertEquals("main", compartment.getName());
    }

    @Test
    @DisplayName("Метод describeState возвращает корректное описание отсека без разгерметизации")
    void testDescribeStateWithoutDepressurization() {
        Compartment compartment = TestUtils.createCompartment();

        assertEquals(
                "Отсек \"main\": объем = 100.0 м³. Разгерметизации нет; перепад давления = 10,00 атм, скорость утечки воздуха = 0,00 усл. ед.",
                compartment.describeState(0.0)
        );
    }

    @Test
    @DisplayName("Метод describeState возвращает корректное описание отсека при разгерметизации")
    void testDescribeStateWithDepressurization() {
        Compartment compartment = TestUtils.createCompartment();
        compartment.getHatch().open(100);

        assertEquals(
                "Отсек \"main\": объем = 100.0 м³. Идет разгерметизация; перепад давления = 10,00 атм, скорость утечки воздуха = 200,00 усл. ед.",
                compartment.describeState(0.0)
        );
    }
}