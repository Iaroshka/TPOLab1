package Task2;

public class Main {
    public static void main(String[] args) {
        RedBlackTree<Integer> tree = new RedBlackTree<>();

        tree.insert(10);
        tree.validate();

        tree.insert(20);
        tree.validate();

        tree.insert(5);
        tree.validate();

        tree.insert(7);
        tree.validate();

        System.out.println("Дерево:");
        System.out.println(tree.print());

        System.out.println("inOrder = " + tree.inOrder());
        System.out.println("preOrder = " + tree.preOrder());
        System.out.println("levelOrder = " + tree.levelOrder());

        System.out.println("contains(7) = " + tree.contains(7));
        System.out.println("find(20) = " + tree.find(20));
        System.out.println("find(999) = " + tree.find(999));

        tree.delete(10);
        tree.validate();

        System.out.println("После delete(10):");
        System.out.println(tree.print());
    }
}

