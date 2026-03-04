import java.util.Scanner;

public class Hacker8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int k = sc.nextInt();
        String min = s.substring(0, k);
        String max = s.substring(0, k);
        for (int i = 0; i <= s.length() - k; i++) {
            String subStr = s.substring(i, k + i);
            if (subStr.compareTo(min) < 0) {
                min = subStr;
            }
            if (subStr.compareTo(max) > 0) {
                max = subStr;
            }
        }

        System.out.println(min);
        System.out.println(max);
    }
}
