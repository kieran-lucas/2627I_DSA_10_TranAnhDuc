import java.util.Scanner;

public class IntroToTutorialChallenges {
    static int indexOf(int[] values, int target) {
        int low = 0;
        int high = values.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (values[mid] == target) {
                return mid;
            }
            if (values[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int target = input.nextInt();
        int[] values = new int[input.nextInt()];
        for (int i = 0; i < values.length; i++) {
            values[i] = input.nextInt();
        }
        System.out.println(indexOf(values, target));
    }
}
