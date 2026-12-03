public class BalancedTreeTraces {
    private static final class Node {
        private final char key;
        private boolean red = true;
        private Node left;
        private Node right;

        private Node(char key) {
            this.key = key;
        }
    }

    public static void main(String[] args) {
        Node sharedTree = build("YLPMXHCRAES");

        System.out.println("3.3.2 - 2-3 tree for Y L P M X H C R A E S");
        printTwoThree(sharedTree, "");

        System.out.println("\n3.3.10 - Red-black tree for E A S Y Q U T I O N");
        printRedBlack("EASYQUTION");

        System.out.println("\n3.3.11 - Red-black tree for Y L P M X H C R A E S");
        printRedBlack(sharedTree, "", "");
    }

    static void printTwoThree(String keys) {
        printTwoThree(build(keys), "");
    }

    static void printRedBlack(String keys) {
        printRedBlack(build(keys), "", "");
    }

    static int redBlackHeight(String keys) {
        return height(build(keys));
    }

    private static int height(Node node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    private static Node build(String keys) {
        Node root = null;
        for (char key : keys.toCharArray()) {
            root = insert(root, key);
            root.red = false;
        }
        return root;
    }

    private static Node insert(Node root, char key) {
        if (root == null) {
            return new Node(key);
        }
        if (key < root.key) {
            root.left = insert(root.left, key);
        } else if (key > root.key) {
            root.right = insert(root.right, key);
        }

        if (isRed(root.right) && !isRed(root.left)) {
            root = rotateLeft(root);
        }
        if (isRed(root.left) && isRed(root.left.left)) {
            root = rotateRight(root);
        }
        if (isRed(root.left) && isRed(root.right)) {
            // Tách nút tứ phân tạm và đưa khóa giữa lên với liên kết đỏ.
            root.red = !root.red;
            root.left.red = !root.left.red;
            root.right.red = !root.right.red;
        }
        return root;
    }

    private static boolean isRed(Node node) {
        return node != null && node.red;
    }

    private static Node rotateLeft(Node root) {
        Node pivot = root.right;
        root.right = pivot.left;
        pivot.left = root;
        pivot.red = root.red;
        root.red = true;
        return pivot;
    }

    private static Node rotateRight(Node root) {
        Node pivot = root.left;
        root.left = pivot.right;
        pivot.right = root;
        pivot.red = root.red;
        root.red = true;
        return pivot;
    }

    private static void printTwoThree(Node node, String indent) {
        if (node == null) {
            return;
        }
        String childIndent = indent + "  ";
        if (isRed(node.left)) {
            // Gộp nút con đỏ với nút cha thành một nút chứa hai khóa.
            Node left = node.left;
            System.out.println(indent + "[" + left.key + " " + node.key + "]");
            printTwoThree(left.left, childIndent);
            printTwoThree(left.right, childIndent);
        } else {
            System.out.println(indent + "[" + node.key + "]");
            printTwoThree(node.left, childIndent);
        }
        printTwoThree(node.right, childIndent);
    }

    private static void printRedBlack(Node node, String indent, String edge) {
        if (node == null) {
            return;
        }
        String color = node.red ? " (red)" : " (black)";
        System.out.println(indent + edge + node.key + color);
        printRedBlack(node.left, indent + "  ", "L ");
        printRedBlack(node.right, indent + "  ", "R ");
    }
}
