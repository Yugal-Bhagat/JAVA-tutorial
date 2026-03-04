import java.util.Scanner;

public class evenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number between!");
        int n = sc.nextInt();
        System.out.println("the even number between from 1 to n");
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
        System.out.println("the odd number between from 1 to n");
        for (int j = 1; j <= n; j++) {
            if (j % 2 != 0) {
                System.out.println(j);
            }
        }
    }
}
