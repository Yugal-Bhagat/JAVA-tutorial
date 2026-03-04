
import java.util.Scanner;
public class Mutliples {
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the number :");
    int num = sc.nextInt();
    if (num%2 ==0 && num%3 ==0){
        System.out.println("the number is multiple of both 2 And 3");

    }
    else{
        System.out.println("the number is not multiple !");
    }
   } 
}
