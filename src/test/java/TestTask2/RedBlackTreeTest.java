package TestTask2;

import Task2.RedBlackTree;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class RedBlackTreeTest {

    @Test
    @DisplayName("Новое дерево должно быть пустым, обходы должны вернуть пустые списки, print должен вернуть <empty>, а validate не должен выбрасывать исключение")
    void testEmptyTreeBasics() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        assertEquals(0, t.size());
        assertEquals(List.of(), t.inOrder());
        assertEquals(List.of(), t.preOrder());
        assertEquals(List.of(), t.levelOrder());
        assertEquals("<empty>", t.print());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("При вставке нескольких уникальных ключей размер дерева должен увеличиться на количество ключей, inOrder должен вернуть отсортированную последовательность, а validate не должен выбрасывать исключение")
    void testInsertInOrderSortedValidate() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        assertTrue(t.insert(10));
        assertTrue(t.insert(20));
        assertTrue(t.insert(30));
        assertTrue(t.insert(15));

        assertEquals(4, t.size());
        assertEquals(List.of(10, 15, 20, 30), t.inOrder());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("При вставке дубликата ключа insert должен вернуть false, размер и структура дерева не должны измениться")
    void testInsertDuplicateReturnsFalse() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        assertTrue(t.insert(10));
        assertFalse(t.insert(10));
        assertEquals(1, t.size());
        assertEquals(List.of(10), t.inOrder());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Null в insert, contains, find или delete, приводит к выбросу NullPointerException")
    void testNullKeysThrowNPE() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        assertThrows(NullPointerException.class, () -> t.insert(null));
        assertThrows(NullPointerException.class, () -> t.contains(null));
        assertThrows(NullPointerException.class, () -> t.find(null));
        assertThrows(NullPointerException.class, () -> t.delete(null));
    }

    @Test
    @DisplayName("Если ключ существует в дереве, то contains должен вернуть true, а find должен вернуть сам ключ; если ключ отсутствует, то contains должен вернуть false, а find null")
    void testContainsAndFind() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        t.insert(10);
        t.insert(5);
        t.insert(20);

        assertTrue(t.contains(10));
        assertTrue(t.contains(5));
        assertTrue(t.contains(20));
        assertFalse(t.contains(999));

        assertEquals(10, t.find(10));
        assertEquals(5, t.find(5));
        assertEquals(20, t.find(20));
        assertNull(t.find(999));

        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("При удалении отсутствующего ключа delete должен вернуть false, размер и структура дерева не должны измениться")
    void testDeleteNotFoundReturnsFalse() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        t.insert(10);
        t.insert(20);

        assertFalse(t.delete(999));
        assertEquals(2, t.size());
        assertEquals(List.of(10, 20), t.inOrder());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("При удалении листа ключ должен исчезнуть из дерева, размер должен уменьшиться, а дерево должно остаться валидным")
    void testDeleteLeaf() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int v : new int[]{10, 5, 20, 3, 7}) t.insert(v);

        assertTrue(t.delete(3));
        assertEquals(List.of(5, 7, 10, 20), t.inOrder());
        assertEquals(4, t.size());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("При удалении узла с одним ребёнком узел должен быть корректно заменён своим ребёнком, а дерево должно остаться валидным")
    void testDeleteNodeWithOneChild() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        t.insert(10);
        t.insert(5);
        t.insert(7);

        assertTrue(t.delete(5));
        assertEquals(List.of(7, 10), t.inOrder());
        assertEquals(2, t.size());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("При удалении узла с двумя детьми узел должен быть корректно заменён следующим по порядку узлом, а дерево должно остаться валидным")
    void testDeleteNodeWithTwoChildren() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int v : new int[]{10, 5, 15, 12, 18}) t.insert(v);

        assertTrue(t.delete(15));
        assertEquals(List.of(5, 10, 12, 18), t.inOrder());
        assertEquals(4, t.size());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("При удалении элемента, который является корнем, в дереве из одно элемента дерево должно стать пустым, а validate не должен выбрасывать исключение")
    void testDeleteRoot() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        t.insert(10);

        assertTrue(t.delete(10));
        assertEquals(0, t.size());
        assertEquals(List.of(), t.inOrder());
        assertEquals("<empty>", t.print());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("При удалении элемента, который является корнем, в непустом дереве новый корень должен быть установлен корректно, а дерево должно остаться валидным")
    void testDeleteRootInNonSingleElementTree() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int v : new int[]{10, 5, 15, 3, 7, 12, 18}) t.insert(v);

        assertTrue(t.delete(10));
        assertEquals(6, t.size());
        assertFalse(t.contains(10));
        assertNull(t.find(10));
        assertEquals(List.of(3, 5, 7, 12, 15, 18), t.inOrder());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если вставки приводят к сценариям RR, LL, LR, RL и recolor, то балансировка должна отработать корректно и дерево должно остаться валидным")
    void testInsertFixupScenarios() {
        RedBlackTree<Integer> rr = new RedBlackTree<>();
        for (int v : new int[]{1, 2, 3}) assertTrue(rr.insert(v));
        assertEquals(List.of(1, 2, 3), rr.inOrder());
        assertDoesNotThrow(rr::validate);

        RedBlackTree<Integer> ll = new RedBlackTree<>();
        for (int v : new int[]{3, 2, 1}) assertTrue(ll.insert(v));
        assertEquals(List.of(1, 2, 3), ll.inOrder());
        assertDoesNotThrow(ll::validate);

        RedBlackTree<Integer> lr = new RedBlackTree<>();
        for (int v : new int[]{10, 5, 7}) assertTrue(lr.insert(v));
        assertEquals(List.of(5, 7, 10), lr.inOrder());
        assertDoesNotThrow(lr::validate);

        RedBlackTree<Integer> rl = new RedBlackTree<>();
        for (int v : new int[]{10, 15, 13}) assertTrue(rl.insert(v));
        assertEquals(List.of(10, 13, 15), rl.inOrder());
        assertDoesNotThrow(rl::validate);

        RedBlackTree<Integer> rc = new RedBlackTree<>();
        for (int v : new int[]{10, 5, 15, 1}) assertTrue(rc.insert(v));
        assertEquals(List.of(1, 5, 10, 15), rc.inOrder());
        assertDoesNotThrow(rc::validate);
    }

    @Test
    @DisplayName("Если вставлять ключи по возрастанию, то дерево не должно вырождаться в некорректную структуру и должно оставаться валидным")
    void testIncreasingInsertMany() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int i = 1; i <= 300; i++) assertTrue(t.insert(i));

        assertEquals(300, t.size());
        List<Integer> in = t.inOrder();
        assertEquals(300, in.size());
        for (int i = 1; i <= 300; i++) assertEquals(i, in.get(i - 1));

        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если вставлять ключи по убыванию, то дерево не должно вырождаться в некорректную структуру и должно оставаться валидным")
    void testDecreasingInsertMany() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int i = 300; i >= 1; i--) assertTrue(t.insert(i));

        assertEquals(300, t.size());
        List<Integer> in = t.inOrder();
        for (int i = 1; i <= 300; i++) assertEquals(i, in.get(i - 1));

        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если получить levelOrder и inOrder для одного и того же дерева, то они должны содержать один и тот же набор элементов без потерь и дубликатов")
    void testLevelOrderSameElementsAsInOrder() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        int[] vals = {10, 5, 15, 3, 7, 13, 17, 1, 4, 6, 8};
        for (int v : vals) t.insert(v);

        List<Integer> in = new ArrayList<>(t.inOrder());
        List<Integer> lvl = new ArrayList<>(t.levelOrder());
        Collections.sort(lvl);

        assertEquals(in, lvl);
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если получить levelOrder для известной структуры дерева, то обход должен вернуть элементы в порядке по уровням слева направо")
    void testLevelOrderReturnsBreadthFirstOrder() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int v : new int[]{10, 5, 15, 3, 7, 12, 18}) t.insert(v);

        List<Integer> levelOrder = t.levelOrder();

        assertEquals(7, levelOrder.size());
        assertEquals(10, levelOrder.get(0));
        assertEquals(new HashSet<>(List.of(5, 15)), new HashSet<>(levelOrder.subList(1, 3)));
        assertEquals(new HashSet<>(List.of(3, 7, 12, 18)), new HashSet<>(levelOrder.subList(3, 7)));
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если получить preOrder для дерева, то обход должен содержать все элементы дерева без потерь и дубликатов")
    void testPreOrderContainsAllElements() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        int[] vals = {8, 3, 10, 1, 6, 14, 4, 7, 13, 4};
        for (int v : vals) t.insert(v);

        List<Integer> pre = t.preOrder();
        List<Integer> in = t.inOrder();

        assertEquals(in.size(), pre.size());
        List<Integer> sortedPre = new ArrayList<>(pre);
        Collections.sort(sortedPre);
        assertEquals(in, sortedPre);

        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если получить preOrder для дерева с одним элементом, то обход должен вернуть список только из корня")
    void testPreOrderSingleNode() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        t.insert(42);

        assertEquals(List.of(42), t.preOrder());
        assertEquals(List.of(42), t.inOrder());
        assertEquals(List.of(42), t.levelOrder());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если последовательно удалить все узлы, то дерево должно стать пустым и после каждого шага оставаться валидным")
    void testDeleteAllNodes() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        int[] vals = {10, 20, 30, 15, 5, 25, 1, 7};
        for (int v : vals) t.insert(v);

        for (int v : vals) {
            assertTrue(t.delete(v));
            assertDoesNotThrow(t::validate);
        }

        assertEquals(0, t.size());
        assertEquals(List.of(), t.inOrder());
        assertEquals("<empty>", t.print());
    }

    @Test
    @DisplayName("Если удалить узел с двумя детьми, а следующий по порядку узел не является прямым правым ребёнком, то должна отработать ветка с промежуточным transplant и дерево должно остаться валидным")
    void testDeleteTwoChildrenWithSuccessorDeepInRightSubtree() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int v : new int[]{20, 10, 30, 25, 40, 22, 27}) t.insert(v);

        assertTrue(t.delete(20));
        assertEquals(List.of(10, 22, 25, 27, 30, 40), t.inOrder());
        assertEquals(6, t.size());
        assertFalse(t.contains(20));
        assertNull(t.find(20));
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если удаление запускает балансировку через левую ветку deleteFixup, то дерево после удаления должно остаться валидным")
    void testDeleteFixupLeftBranchScenario() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int v : new int[]{11, 2, 14, 1, 7, 15, 5, 8, 4}) t.insert(v);

        assertTrue(t.delete(1));
        assertFalse(t.contains(1));
        assertEquals(List.of(2, 4, 5, 7, 8, 11, 14, 15), t.inOrder());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если удаление запускает балансировку через правую ветку deleteFixup, то дерево после удаления должно остаться валидным")
    void testDeleteFixupRightBranchScenario() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int v : new int[]{11, 2, 14, 1, 7, 15, 5, 8, 4}) t.insert(v);

        assertTrue(t.delete(15));
        assertFalse(t.contains(15));
        assertEquals(List.of(1, 2, 4, 5, 7, 8, 11, 14), t.inOrder());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если после серии вставок и удалений снова вставить ранее удалённый ключ, то вставка должна пройти успешно, а дерево должно остаться валидным")
    void testReinsertPreviouslyDeletedKey() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int v : new int[]{10, 5, 15, 3, 7, 12, 18}) t.insert(v);

        assertTrue(t.delete(7));
        assertFalse(t.contains(7));
        assertTrue(t.insert(7));
        assertTrue(t.contains(7));
        assertEquals(List.of(3, 5, 7, 10, 12, 15, 18), t.inOrder());
        assertEquals(7, t.size());
        assertDoesNotThrow(t::validate);
    }

    @Test
    @DisplayName("Если после удаления всех элементов снова вызвать print, levelOrder и preOrder, то они должны вернуть пустое дерева")
    void testTraversalsAndPrintAfterCompleteClear() {
        RedBlackTree<Integer> t = new RedBlackTree<>();
        for (int v : new int[]{4, 2, 6, 1, 3, 5, 7}) t.insert(v);
        for (int v : new int[]{4, 2, 6, 1, 3, 5, 7}) assertTrue(t.delete(v));

        assertEquals(0, t.size());
        assertEquals("<empty>", t.print());
        assertEquals(List.of(), t.levelOrder());
        assertEquals(List.of(), t.preOrder());
        assertEquals(List.of(), t.inOrder());
        assertDoesNotThrow(t::validate);
    }
}