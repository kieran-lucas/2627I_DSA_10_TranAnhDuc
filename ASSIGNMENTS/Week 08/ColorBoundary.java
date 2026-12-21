public class ColorBoundary {
    public static int findBoundary(boolean[] orange) {
        int lo = 0;
        int hi = orange.length - 1;
        // Đầu trái màu cam và đầu phải màu đen, kể cả khi mảng không đơn điệu.
        while (hi > lo + 1) {
            int mid = lo + (hi - lo) / 2;
            if (orange[mid]) {
                lo = mid;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
