import java.util.*;

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int n = s.length();
        String t = s + s; // circular

        Set<Character> set = new HashSet<>();
        int left = 0, sum = 0, maxSum = 0;

        for (int right = 0; right < t.length(); right++) {

            while (set.contains(t.charAt(right)) || (right - left + 1) > n) {
                char ch = t.charAt(left);
                set.remove(ch);
                sum -= (ch - 'a' + 1);
                left++;
            }

            char ch = t.charAt(right);
            set.add(ch);
            sum += (ch - 'a' + 1);

            maxSum = Math.max(maxSum, sum);
        }

        System.out.println(maxSum);
    }
}
