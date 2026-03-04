import java.util.Scanner;
public class Pattern4
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("eneter the number of row! ");
int row = sc.nextInt();
for(int i=1; i<=row; i++)
{
System.out.println(2*(row-i)+1);
}
}
}
