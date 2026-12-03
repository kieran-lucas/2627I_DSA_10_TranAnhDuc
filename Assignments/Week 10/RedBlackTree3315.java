public class RedBlackTree3315 {
    public static void main(String[] args) {
        System.out.println("3.3.15 - Insert K through A in descending order");
        BalancedTreeTraces.printRedBlack("KJIHGFEDCBA");

        System.out.println("Each new minimum is inserted at the leftmost position.");
        System.out.println("Two consecutive left red links trigger a right rotation.");
        System.out.println("The resulting node has two red children, so its colors are flipped.");
    }
}
