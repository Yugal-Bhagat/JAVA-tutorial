import java.util.Scanner;
public class Pattern1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows !");
        int row = sc.nextInt();
        for(int i=1; i<=row; i++){
            System.out.println(2*i);
        }
System.out.println("print the another pattern");
for(int j=1; j<=row; j++){
            System.out.println(2*j-1);
        }

    }
}
