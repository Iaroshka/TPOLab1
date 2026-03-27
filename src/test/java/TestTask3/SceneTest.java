package TestTask3;

import Task3.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SceneTest {

    @Test
    @DisplayName("Метод isReady возвращает true, когда заданы космический корабль, космос, персонажи и событие")
    void testIsReadyTrue() {
        Scene scene = TestUtils.createValidScene();
        assertTrue(scene.isReady());
    }

    @Test
    @DisplayName("Метод isReady возвращает false, когда все зависимости отсутствуют")
    void testIsReadyFalseWhenAllDependenciesAreNull() {
        Scene scene = new Scene(1, "test", null, null, null, null);
        assertFalse(scene.isReady());
    }

    @Test
    @DisplayName("Метод isReady возвращает false, когда список персонажей пуст")
    void testIsReadyFalseWhenCharactersListIsEmpty() {
        Spacecraft spacecraft = TestUtils.createSpacecraft();
        Space space = new Space(0, 0, TestUtils.createStarField());
        EjectionEvent event = TestUtils.createEvent();

        Scene scene = new Scene(1, "test", spacecraft, space, List.of(), event);

        assertFalse(scene.isReady());
    }

    @Test
    @DisplayName("Метод buildNarration возвращает сообщение о неготовой сцене, если обязательные данные отсутствуют")
    void testBuildNarrationReturnsNotReadyMessage() {
        Scene scene = new Scene(1, "test", null, null, null, null);

        String narration = scene.buildNarration();

        assertEquals("Сцена \"test\" не готова.", narration);
    }

    @Test
    @DisplayName("Метод buildNarration формирует повествование с описанием выброса, когда событие может произойти")
    void testBuildNarrationWhenEjectionCanOccur() {
        Spacecraft spacecraft = TestUtils.createSpacecraft();
        Space space = new Space(0, 0, TestUtils.createStarField());
        List<CharacterOfScene> characters = List.of(
                new Ford(70, 10, 1),
                new Arthur(70, 10, 5)
        );

        EjectionEvent event = new EjectionEvent(spacecraft.getCompartment(), space, characters, 10);
        spacecraft.getCompartment().getHatch().open(1000);

        Scene scene = new Scene(8, "test", spacecraft, space, characters, event);

        String narration = scene.buildNarration();

        assertNotNull(narration);
        assertTrue(narration.contains("Зажужжал мотор корабля "), spacecraft.getName());
        assertTrue(narration.contains("Сила выброса составила"));
        assertTrue(narration.contains("вылетел") || narration.contains("вылетели"));
        assertTrue(narration.contains("Глава 8."));
        assertTrue(narration.contains("\"test\"."));
    }

    @Test
    @DisplayName("Метод buildNarration формирует повествование без выброса, когда событие не может произойти")
    void testBuildNarrationWhenEjectionCannotOccur() {
        Scene scene = TestUtils.createValidScene();

        String narration = scene.buildNarration();

        assertNotNull(narration);
        assertTrue(narration.contains("Зажужжал мотор корабля "));
        assertTrue(narration.contains("Воздух оставался внутри отсека."));
        assertTrue(narration.contains("Выброса в космос не произошло."));
        assertTrue(narration.contains("Глава 8."));
        assertTrue(narration.contains("\"test\"."));
    }

    @Test
    @DisplayName("Метод buildNarration включает в повествование состояния двигателя, люка, атмосферы, космоса и персонажей")
    void testBuildNarrationContainsCoreSceneDescriptions() {
        Scene scene = TestUtils.createValidScene();

        String narration = scene.buildNarration();

        assertNotNull(narration);
        assertTrue(narration.contains("Зажужжал мотор корабля"));
        assertTrue(narration.contains("Глава 8."));
        assertTrue(narration.contains("\"test\"."));
        assertFalse(narration.isBlank());
    }
}