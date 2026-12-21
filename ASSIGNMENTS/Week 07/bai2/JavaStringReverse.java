import java.util.*;
public class JavaStringReverse {
    public static boolean isPalindrome(String str) {
        int n = str.length();
        for (int i = 0; i < n/2; i++) {
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                return false;
            }
        }
        return true;

    }
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();

    if (isPalindrome(str)) {
        System.out.println("Yes");
    }
    else {
        System.out.println("No");
    }
    }
}