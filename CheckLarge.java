import java.util.*; 
public class CheckLarge
{
 public static void main (String[] args )
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter a three number !");
 int a = sc.nextInt();
 int b = sc.nextInt();
//  int c = sc.nextInt();

int large ;
large = Math.max(a,b);
/* if (a>b && a>c)
{
large = a;
}
else if (b>c)
{
large = b;
}
else
{
large = c;
} */
System.out.println(" the LARGE number is : " + large);
}

}