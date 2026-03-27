package TestTask1;

import Task1.ArcsinFunction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class ArcsinFunctionTest {

    private static final double DELTA = 1e-12;

    @ParameterizedTest
    @DisplayName("Валидные значения из [-1; 1] совпадают с Math.asin")
    @ValueSource(doubles = {
            // Левая граница
            -1.0,
            // Близко к -1
            -0.9,
            -0.99,
            -0.999999,

            // Отрицательное близко к 0
            -1e-12,
            // Ноль (включая -0.0)
            -0.0,
            0.0,
            // Положительное близко к 0
            1e-12,

            // Нормисы
            0.1,
            0.5,
            -0.4,
            -0.8,

            // Нейротличные
            0.7071067811865476,
            0.418927489271264829,
            -0.2312491887482375,
            -0.74623784716371234,

            // Близко к 1
            0.9,
            0.99,
            0.999999,

            // Правая граница
            1.0,

            //
            Double.MIN_VALUE

    })
    void testValidInputsMatchMathAsin(double x) {
        double expected = Math.asin(x);
        double actual = ArcsinFunction.arcsinFunction(x);

        assertEquals(expected, actual, DELTA);

    }

    @ParameterizedTest
    @DisplayName("Невалидные значения вне [-1; 1] и бесконечности выкидывают некорректный аргумент")
    @ValueSource(doubles = {
            // За границей
            1.0000001,
            -1.0000001,

            //Очень сильно за границей
            2.0,
            -999.9,
            999.9,

            // Бесконечности
            Double.POSITIVE_INFINITY,
            Double.NEGATIVE_INFINITY
    })
    void testInvalidInputsThrowIllegalArgumentException(double x) {
        assertThrows(IllegalArgumentException.class, () -> ArcsinFunction.arcsinFunction(x));
    }

    @Test
    @DisplayName("Нот а нумбер момент")
    void testNaNReturnsNaN() {
        assertTrue(Double.isNaN(ArcsinFunction.arcsinFunction(Double.NaN)));
    }

    @ParameterizedTest
    @DisplayName("Свойство нечетности arcsin(-x) = -arcsin(x)")
    @ValueSource(doubles = {
            1.0,
            0.1,
            0.2,
            0.3,
            0.4,
            0.5434353,
            0.6453424,
            0.7241251351,
            0.81
    })
    void testOddFunctionProperty(double x) {
            double left = ArcsinFunction.arcsinFunction(-x);
            double right = -ArcsinFunction.arcsinFunction(x);

            assertEquals(left, right, 1e-12);
    }

    @Test
    @DisplayName("Много случайных значения из [-1, 1] совпадают с Math.asin")
    void fuzzyTestRandomInputsMatchMathAsin() {
        Random random = new Random(42);
        int iterations = 100_000;

        for (int i = 0; i < iterations; i++) {
            double x = -1.0 + 2.0 * random.nextDouble();
            double expected = Math.asin(x);
            double actual = ArcsinFunction.arcsinFunction(x);

            assertEquals(expected, actual, 1e-10);
        }
    }

    @Test
    @DisplayName("Много случайных значения вне [-1, 1] выбрасывают IllegalArgumentException")
    void fuzzyTestRandomInvalidInputsThrowException() {
        Random random = new Random(123);
        int iterations = 10_000;

        for (int i = 0; i < iterations; i++) {
            double x;

            if (random.nextBoolean()) {
                x = 1.0 + random.nextDouble() * 1000.0;
            } else {
                x = -1.0 - random.nextDouble() * 1000.0;
            }

            double finalX = x;
            assertThrows(IllegalArgumentException.class,
                    () -> ArcsinFunction.arcsinFunction(finalX));
        }
    }
}
