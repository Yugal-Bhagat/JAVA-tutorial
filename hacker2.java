import java.util.*;
import java.io.*;
// import java.lang.Math;

public class hacker2 {
    public static void main(String[] argh) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the number of queries");
        int t = in.nextInt();
        double pr;
        for (int i = 0; i < t; i++) {
            System.out.println("enter the input for the queries!");
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();

            for (int j = 0; j < n; j++) {
                double s = 0;

                for (int k = 0; k <= j; k++) {
                    pr = Math.pow(2, k);
                    s = s + pr * b;
                }
                System.out.print((int) (a + s) + " ");
            }
            System.out.println();
        }
        in.close();
    }
}
