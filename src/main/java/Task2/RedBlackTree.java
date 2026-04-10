package Task2;
import java.util.*;
import java.util.function.Consumer;

public class RedBlackTree<T extends Comparable<T>> {

    private enum Color { RED, BLACK }

    private final class Node {
        T key;
        Color color;
        Node left, right, parent;

        Node(T key, Color color) {
            this.key = key;
            this.color = color;
        }
    }

    private final Node NIL = new Node(null, Color.BLACK);

    private Node root = NIL;
    private int size = 0;

    public RedBlackTree() {
        NIL.left = NIL.right = NIL.parent = NIL;
    }

    public int size() { return size; }

    public boolean insert(T key) {
        Objects.requireNonNull(key, "key");

        Node z = new Node(key, Color.RED);
        z.left = z.right = z.parent = NIL;

        Node y = NIL;
        Node x = root;

        while (x != NIL) {
            y = x;
            int cmp = key.compareTo(x.key);
            if (cmp == 0) return false; // дубликат
            x = (cmp < 0) ? x.left : x.right;
        }

        z.parent = y;
        if (y == NIL) {
            root = z;
        } else if (key.compareTo(y.key) < 0) {
            y.left = z;
        } else {
            y.right = z;
        }

        insertFixup(z);
        size++;
        return true;
    }

    public boolean contains(T key) {
        return findNode(key) != NIL;
    }

    public T find(T key) {
        Node n = findNode(key);
        return (n == NIL) ? null : n.key;
    }

    public boolean delete(T key) {
        Objects.requireNonNull(key, "key");
        Node z = findNode(key);
        if (z == NIL) return false;

        Node y = z;
        Color yOriginalColor = y.color;
        Node x;

        if (z.left == NIL) {
            x = z.right;
            transplant(z, z.right);
        } else if (z.right == NIL) {
            x = z.left;
            transplant(z, z.left);
        } else {
            y = minimum(z.right);
            yOriginalColor = y.color;
            x = y.right;

            if (y.parent == z) {
                x.parent = y;
            } else {
                transplant(y, y.right);
                y.right = z.right;
                y.right.parent = y;
            }

            transplant(z, y);
            y.left = z.left;
            y.left.parent = y;
            y.color = z.color;
        }

        if (yOriginalColor == Color.BLACK) {
            deleteFixup(x);
        }

        size--;
        return true;
    }

    public String print() {
        if (root == NIL) return "<empty>";

        StringBuilder sb = new StringBuilder();
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);

        while (!q.isEmpty()) {
            int levelSize = q.size();
            for (int i = 0; i < levelSize; i++) {
                Node n = q.remove();
                sb.append(n.key).append(n.color == Color.RED ? "(R)" : "(B)").append("  ");

                if (n.left != NIL) q.add(n.left);
                if (n.right != NIL) q.add(n.right);
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public List<T> inOrder() {
        List<T> out = new ArrayList<>();
        inOrder(root, out::add);
        return out;
    }

    public List<T> preOrder() {
        List<T> out = new ArrayList<>();
        preOrder(root, out::add);
        return out;
    }

    public List<T> levelOrder() {
        List<T> out = new ArrayList<>();
        if (root == NIL) return out;
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node n = q.remove();
            out.add(n.key);
            if (n.left != NIL) q.add(n.left);
            if (n.right != NIL) q.add(n.right);
        }
        return out;
    }

    public void validate() {
        if (NIL.color != Color.BLACK) throw new IllegalStateException("NIL должен быть BLACK");

        if (root != NIL && root.color != Color.BLACK) throw new IllegalStateException("Корень должен быть BLACK");

        validateRec(root, null, null);

        if (root != NIL && root.parent != NIL) throw new IllegalStateException("У корня родитель - NIL");
    }

    private int validateRec(Node n, T min, T max) {
        if (n == NIL) return 1;

        if (min != null && n.key.compareTo(min) <= 0) {
            throw new IllegalStateException("Нарушение BST: ключ <= минимальной границы. key=" + n.key);
        }
        if (max != null && n.key.compareTo(max) >= 0) {
            throw new IllegalStateException("Нарушение BST: ключ >= максимальной границы. key=" + n.key);
        }

        if (n.left != NIL && n.left.parent != n) throw new IllegalStateException("Неверная ссылка на левого родителя у узла " + n.key);
        if (n.right != NIL && n.right.parent != n) throw new IllegalStateException("Неверная ссылка на правого родителя у узла " + n.key);

        if (n.color == Color.RED) {
            if (n.left.color == Color.RED || n.right.color == Color.RED) {
                throw new IllegalStateException("У красного узла красный потомок: " + n.key);
            }
        }

        int leftBh = validateRec(n.left, min, n.key);
        int rightBh = validateRec(n.right, n.key, max);

        if (leftBh != rightBh) {
            throw new IllegalStateException("Несовпадение чёрной высоты у узла " + n.key + ": L=" + leftBh + " R=" + rightBh);
        }

        return leftBh + (n.color == Color.BLACK ? 1 : 0);
    }

    private Node findNode(T key) {
        Objects.requireNonNull(key, "key");
        Node x = root;
        while (x != NIL) {
            int cmp = key.compareTo(x.key);
            if (cmp == 0) return x;
            x = (cmp < 0) ? x.left : x.right;
        }
        return NIL;
    }

    private Node minimum(Node x) {
        while (x.left != NIL) x = x.left;
        return x;
    }

    private void transplant(Node u, Node v) {
        if (u.parent == NIL) {
            root = v;
        } else if (u == u.parent.left) {
            u.parent.left = v;
        } else {
            u.parent.right = v;
        }
        v.parent = u.parent;
    }

    private void rotateLeft(Node x) {
        Node y = x.right;
        x.right = y.left;
        if (y.left != NIL) y.left.parent = x;

        y.parent = x.parent;
        if (x.parent == NIL) {
            root = y;
        } else if (x == x.parent.left) {
            x.parent.left = y;
        } else {
            x.parent.right = y;
        }

        y.left = x;
        x.parent = y;
    }

    private void rotateRight(Node x) {
        Node y = x.left;
        x.left = y.right;
        if (y.right != NIL) y.right.parent = x;

        y.parent = x.parent;
        if (x.parent == NIL) {
            root = y;
        } else if (x == x.parent.right) {
            x.parent.right = y;
        } else {
            x.parent.left = y;
        }

        y.right = x;
        x.parent = y;
    }

    private void insertFixup(Node z) {
        while (z.parent.color == Color.RED) {
            if (z.parent == z.parent.parent.left) {
                Node y = z.parent.parent.right;
                //дядя карсный
                if (y.color == Color.RED) {
                    z.parent.color = Color.BLACK;
                    y.color = Color.BLACK;
                    z.parent.parent.color = Color.RED;
                    z = z.parent.parent;
                //дядя черный
                } else {
                    if (z == z.parent.right) {
                        z = z.parent;
                        rotateLeft(z);
                    }
                    z.parent.color = Color.BLACK;
                    z.parent.parent.color = Color.RED;
                    rotateRight(z.parent.parent);
                }
            } else {
                Node y = z.parent.parent.left;
                //дядя карсный
                if (y.color == Color.RED) {
                    z.parent.color = Color.BLACK;
                    y.color = Color.BLACK;
                    z.parent.parent.color = Color.RED;
                    z = z.parent.parent;
                // дядя черный
                } else {
                    if (z == z.parent.left) {
                        z = z.parent;
                        rotateRight(z);
                    }
                    z.parent.color = Color.BLACK;
                    z.parent.parent.color = Color.RED;
                    rotateLeft(z.parent.parent);
                }
            }
        }
        root.color = Color.BLACK;
        root.parent = NIL;
    }

    private void deleteFixup(Node x) {
        while (x != root && x.color == Color.BLACK) {
            if (x == x.parent.left) {
                Node w = x.parent.right;
                //брат красный
                if (w.color == Color.RED) {
                    w.color = Color.BLACK;
                    x.parent.color = Color.RED;
                    rotateLeft(x.parent);
                    w = x.parent.right;
                }
                //брат и 2 его ребенка черные
                if (w.left.color == Color.BLACK && w.right.color == Color.BLACK) {
                    w.color = Color.RED;
                    x = x.parent;
                //брат черный и дальний ребенок черный
                } else {
                    if (w.right.color == Color.BLACK) {
                        w.left.color = Color.BLACK;
                        w.color = Color.RED;
                        rotateRight(w);
                        w = x.parent.right;
                    }
                    w.color = x.parent.color;
                    x.parent.color = Color.BLACK;
                    w.right.color = Color.BLACK;
                    rotateLeft(x.parent);
                    x = root;
                }
            } else {
                Node w = x.parent.left;
                if (w.color == Color.RED) {
                    w.color = Color.BLACK;
                    x.parent.color = Color.RED;
                    rotateRight(x.parent);
                    w = x.parent.left;
                }
                if (w.right.color == Color.BLACK && w.left.color == Color.BLACK) {
                    w.color = Color.RED;
                    x = x.parent;
                } else {
                    if (w.left.color == Color.BLACK) {
                        w.right.color = Color.BLACK;
                        w.color = Color.RED;
                        rotateLeft(w);
                        w = x.parent.left;
                    }
                    w.color = x.parent.color;
                    x.parent.color = Color.BLACK;
                    w.left.color = Color.BLACK;
                    rotateRight(x.parent);
                    x = root;
                }
            }
        }
        x.color = Color.BLACK;
        root.parent = NIL;
    }

    private void inOrder(Node n, Consumer<T> visit) {
        if (n == NIL) return;
        inOrder(n.left, visit);
        visit.accept(n.key);
        inOrder(n.right, visit);
    }

    private void preOrder(Node n, Consumer<T> visit) {
        if (n == NIL) return;
        visit.accept(n.key);
        preOrder(n.left, visit);
        preOrder(n.right, visit);
    }
}