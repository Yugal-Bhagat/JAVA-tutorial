import java.util.Scanner;
 public class CheckString
{
 public static void main(String[] args )
{
 Scanner sc = new Scanner(System.in);
System.out.println("pleace enter a String!");
 String Str = sc.nextLine();

//if (Str != null){

if (Str.length() != 0)
{
System.out.println("String is NOT Empty!");
}
else{
System.out.println("String is Empty!");
}

  }
    }