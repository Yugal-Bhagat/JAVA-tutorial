import java.util.Scanner;

public class input 
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("please enter a String :");
String str = sc.nextLine();
System.out.println(str);

System.out.println("please enter a number :");
byte a =  sc.nextByte();
System.out.println(a);
//sc.nextLine();
}
}