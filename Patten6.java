import java.util.Scanner;
public class Patten6
{
public static void main(String[] args)
{
Scanner sc = new Scanner (System.in);
int n= sc.nextInt();
for (int i=1; i<=n; i++)
{
for(int j=1; j<=i; j++)
{
// System.out.print("*");
// System.out.print(i);
//System.out.print(j);
System.out.print(n+j-i);
// System.out.print(n+1-j);
}
System.out.println();
}
}
}

