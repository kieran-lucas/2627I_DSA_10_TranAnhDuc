import edu.princeton.cs.algs4.BST;

public class RedBlackVsBst3317 {
    public static void main(String[] args) {
        compare("ABCDEFGHIJKLMNOP");
        System.out.println();
        compare("HDLBFJNACEGIKMOP");
    }

    private static void compare(String keys) {
        BST<Character, Integer> ordinary = new BST<>();
        for (int i = 0; i < keys.length(); i++) {
            ordinary.put(keys.charAt(i), i);
        }

        System.out.println("3.3.17 - Insertion order " + keys);
        System.out.println("BST level order " + ordinary.levelOrder());
        System.out.println("Red-black tree");
        BalancedTreeTraces.printRedBlack(keys);
        System.out.printf("Height in edges - BST %d, red-black BST %d%n",
                ordinary.height(), BalancedTreeTraces.redBlackHeight(keys));
    }
}
