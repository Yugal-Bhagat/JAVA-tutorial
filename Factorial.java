import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number for factorial");
        int n = sc.nextInt();
        int fact = 1;
        if (n == 0 || n == 1) {
            fact = 1;
        } else {
            for (int i = n; i >= 1; i--) {
                fact = fact * i;
            }
        }
        System.out.println("Factorial of " + n + " is " + fact);
    }
}
