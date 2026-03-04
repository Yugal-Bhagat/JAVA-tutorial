import java.util.Scanner;

public class Pattern37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            int ascii = 65;
            int ascii2 = 65 + (i - 2);
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j <= i) {
                    System.out.print((char) (ascii + j - 1));

                } else {
                    System.out.print((char) (ascii2));
                    ascii2--;
                }
            }
            System.out.println();
        }
    }
}
