import java.util.Scanner;
public class Pattern3
{
 public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("enter the number of column !");
int col = sc.nextInt();
for(int i=1; i<=col; i++)
{
System.out.println(2*(col-i+1));
}
}
}