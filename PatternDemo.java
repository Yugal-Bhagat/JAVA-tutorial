import java.util.Scanner;

public class PatternDemo {
    static void pattern(int n){
for(int i=1; i<=n; i++){
    for(int j=0; j<n; j++){
        if(i==1 || j==0 || i==n || j==n-1){
            int value = i+j;
            if(value>n){
                value = 2*n-value;
            }
            System.out.print(value +" ");
        }
        else{
            System.out.print(n-i+j-1 +" ");
        }
    }
    System.out.println();
} 
    }
    public static void main(String[] args) {
        int n =5;
        pattern(n);
        // for (int i = 1; i <= 5; i++) {
        //     for (int j = 1; j <= 5; j++) {
        //         if (i == 1 || j == 1) {
        //             System.out.print(i + j - 1 + " ");
        //         } else if (i == 5 || j == 5) {
        //             System.out.print(Math.abs(i - j) + 1 + " ");
        //         } else {
        //             System.out.print(5 - i - 2 + j + " ");
        //         }
        //         }
        //     System.out.println();
        // }
    }
}
