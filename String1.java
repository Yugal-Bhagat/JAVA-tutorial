import java.util.Scanner;
public class String1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // String str = new String("yugal bhagat");
        // String str = "yugal bhagat";
//strings are immutable does not change
        // System.out.println(str);
        // System.out.print("Meehir");


        // int a = 5;
        // float b = 3.56f;
        // System.out.printf("this is a value = %d and b value = %f \n",a,b);
        // System.out.format("this is a value = %d and b value = %f",a,b);


        System.out.println("enter the name of the user");
        String st = sc.nextLine();
        System.out.println(st);
    }
}
