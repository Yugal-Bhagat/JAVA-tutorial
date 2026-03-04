import java.util.*;
import java.lang.*;
public class Hacker5
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int num = sc.nextInt();
String str = String.valueOf(num);
 // String str = num + " ";

// if (str instanceof String){

 if (str.getClass() == String.class){
System.out.println("Good job");
}
else{
System.out.println("Wrong answer");
}
System.out.println(str.getClass());
System.out.println(String.class);

} 
}