import java.util.Scanner;
public class Pattern2
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("enter the column number!");
 int col = sc.nextInt();
for (int i=1; i<=col; i++)
{
  System.out.print(col-i+1);
}
}
}