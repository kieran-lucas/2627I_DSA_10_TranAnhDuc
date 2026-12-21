public class FirstOne {
    public static int indexOfFirstOne(int[] a) {
        int lo = 0;
        int hi = a.length - 1;
        // Bất biến: a[lo] = 0, a[hi] = 1.
        while (hi > lo + 1) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == 0) {
                lo = mid;
            } else {
                hi = mid;
            }
        }
        return hi;
    }
}
