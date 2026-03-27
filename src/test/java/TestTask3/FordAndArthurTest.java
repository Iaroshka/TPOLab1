package TestTask3;

import Task3.Arthur;
import Task3.Ford;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FordAndArthurTest {

    @Test
    @DisplayName("Конструктор Ford задает персонажу имя Форд")
    void testFordName() {
        Ford f = new Ford(70, 10, 1);
        assertEquals("Форд", f.getName());
    }

    @Test
    @DisplayName("Конструктор Arthur задает персонажу имя Артур")
    void testArthurName() {
        Arthur a = new Arthur(70, 10, 1);
        assertEquals("Артур", a.getName());
    }

    @Test
    @DisplayName("Метод adaptiveResistanceBonus у Форда возвращает фиксированный бонус к сопротивлению")
    void testFordAdaptiveResistanceBonus() {
        Ford f = new Ford(70, 10, 1);
        assertEquals(5.0, f.adaptiveResistanceBonus(), 1e-9);
    }

    @Test
    @DisplayName("Сопротивление выбросу Форда включает базовое сопротивление и адаптивный бонус")
    void testFordResistanceCalculation() {
        Ford f = new Ford(70, 10, 1);
        assertEquals(35.8, f.resistanceToEjection(), 1e-9);
    }

    @Test
    @DisplayName("Метод panicPenalty у Артура возвращает штраф пропорционально уровню паники")
    void testArthurPanicPenalty() {
        Arthur a = new Arthur(70, 10, 5);
        assertEquals(2.5, a.panicPenalty(), 1e-9);
    }

    @Test
    @DisplayName("Сопротивление выбросу Артура уменьшается на штраф от паники")
    void testArthurResistanceCalculation() {
        Arthur a = new Arthur(70, 10, 5);
        assertEquals(27.5, a.resistanceToEjection(), 1e-9);
    }

    @Test
    @DisplayName("Форд имеет большее сопротивление выбросу чем Артур при одинаковых физических параметрах")
    void testFordResistanceHigher() {
        Ford f = new Ford(70, 10, 1);
        Arthur a = new Arthur(70, 10, 1);

        assertTrue(f.resistanceToEjection() > a.resistanceToEjection());
    }

    @Test
    @DisplayName("Форд не выбрасывается при силе равной его сопротивлению выбросу")
    void testFordNotEjectedAtEqualResistance() {
        Ford f = new Ford(70, 10, 1);
        f.eject(f.resistanceToEjection());

        assertFalse(f.isInSpace());
        assertEquals("Форд удержался внутри отсека.", f.describeMotion());
    }

    @Test
    @DisplayName("Артур выбрасывается при силе большей его сопротивления выбросу")
    void testArthurEjectedWhenForceGreaterThanResistance() {
        Arthur a = new Arthur(70, 10, 5);
        a.eject(28);

        assertTrue(a.isInSpace());
        assertEquals("Артур летит со скоростью 0,40 м/с", a.describeMotion());
    }

    @Test
    @DisplayName("Метод describeState для Форда использует переопределенное сопротивление выбросу")
    void testFordDescribeStateUsesOverriddenResistance() {
        Ford f = new Ford(70, 10, 1);
        assertEquals(
                "Форд: масса = 70.0 кг, сила хвата = 10.0, уровень паники = 1.0, сопротивление выбросу = 35,80 усл. ед",
                f.describeState()
        );
    }

    @Test
    @DisplayName("Метод describeState для Артура использует переопределенное сопротивление выбросу")
    void testArthurDescribeStateUsesOverriddenResistance() {
        Arthur a = new Arthur(70, 10, 5);
        assertEquals(
                "Артур: масса = 70.0 кг, сила хвата = 10.0, уровень паники = 5.0, сопротивление выбросу = 27,50 усл. ед",
                a.describeState()
        );
    }
}