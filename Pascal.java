import java.util.Scanner;

public class Pascal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int value = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                value = pascal(i, j);
                System.out.print(value);
            }
            System.out.println();
        }
    }

    static int pascal(int i, int j) {

        if (j == 1 || j == i) {
            return 1;
        } else {
            return (pascal(i - 1, j - 1) + pascal(i - 1, j));
        }
    }
}