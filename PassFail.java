import java.util.Scanner;
public class PassFail {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the marks of the Student!");
    int mark1 = sc.nextInt();
    int mark2 = sc.nextInt();
    int mark3 = sc.nextInt();
    float par = (mark1 + mark2 + mark3)/3.0f;
    System.out.println(par);
    if(par>=50){
        System.out.println("pass!");
    }
    else{
        System.out.println("fail!");
    }
  }  
}
