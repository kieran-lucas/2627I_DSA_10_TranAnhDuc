public class SelfBalancingTree {
    static class Node {
        final int val;
        int ht;
        Node left;
        Node right;

        Node(int val) {
            this.val = val;
        }
    }

    /** Chèn một khóa vào cây AVL và trả về gốc mới trong O(log n). */
    public static Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }
        if (val < root.val) {
            root.left = insert(root.left, val);
        } else if (val > root.val) {
            root.right = insert(root.right, val);
        } else {
            return root;
        }
        return rebalance(root);
    }

    private static Node rebalance(Node root) {
        updateHeight(root);
        int balance = balanceFactor(root);

        if (balance > 1) {
            if (balanceFactor(root.left) < 0) {
                root.left = rotateLeft(root.left);
            }
            return rotateRight(root);
        }
        if (balance < -1) {
            if (balanceFactor(root.right) > 0) {
                root.right = rotateRight(root.right);
            }
            return rotateLeft(root);
        }
        return root;
    }

    private static Node rotateLeft(Node root) {
        Node pivot = root.right;
        root.right = pivot.left;
        pivot.left = root;
        updateHeight(root);
        updateHeight(pivot);
        return pivot;
    }

    private static Node rotateRight(Node root) {
        Node pivot = root.left;
        root.left = pivot.right;
        pivot.right = root;
        updateHeight(root);
        updateHeight(pivot);
        return pivot;
    }

    private static int balanceFactor(Node root) {
        return height(root.left) - height(root.right);
    }

    private static void updateHeight(Node root) {
        root.ht = 1 + Math.max(height(root.left), height(root.right));
    }

    private static int height(Node root) {
        return root == null ? -1 : root.ht;
    }
}
