public class RedBlackTree3314 {
    public static void main(String[] args) {
        System.out.println("3.3.14 - Insert A through K in ascending order");
        BalancedTreeTraces.printRedBlack("ABCDEFGHIJK");

        System.out.println("Each new maximum is inserted at the rightmost position.");
        System.out.println("On the way back up, a left rotation fixes a lone right red link.");
        System.out.println("A color flip splits a temporary node with two red links.");
    }
}
