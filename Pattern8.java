import java.util.Scanner;
public class Pattern8
{
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
for(int i=1; i<=n; i++)
 {
for (int j=1; j<=n+1-i; j++)
 {
// System.out.print(n+1-i-j+1);
// System.out.print(n-(i+j)+2);
System.out.print(j+i-1);
}
System.out.println();
}
}

}