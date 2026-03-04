import java.util.Scanner;
public class Pattern22 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1; i<=n; i++){
            for(int k=1; k<=n-i; k++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                // System.out.print(j);
                System.out.print(i+1-j);
            }
            for(int l=1; l<i; l++){
                // System.out.print(i-l);
                System.out.print(l+1);

            }
            System.out.println();
        }
        for(int i=1; i<n; i++){
            for(int k=1; k<=i; k++){
System.out.print(" ");
            }
            for(int j=1; j<=n-i; j++){
                // System.out.print(j);
                System.out.print(n-i-j+1);

            }
            for(int l=1; l<n-i; l++){
                // System.out.print(n-i-l);
                System.out.print(l+1);

            }
            System.out.println();
        }
    }
}
