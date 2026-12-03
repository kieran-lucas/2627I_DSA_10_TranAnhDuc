public class TwoThreeTree333 {
    public static void main(String[] args) {
        // Năm khóa đầu tạo gốc [E R] và ba lá [C], [H], [X].
        // Ba khóa còn lại đi vào ba lá, mỗi lá nhận thêm một khóa.
        String keys = "CEHRXAMS";
        System.out.println("3.3.3 - Insert C E H R X A M S");
        BalancedTreeTraces.printTwoThree(keys);
        System.out.println("All leaves are one edge from the root.");
    }
}
