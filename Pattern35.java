import java.util.Scanner;
public class Pattern35
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
for(int i=0; i<n; i++){
int pwr = (int)Math.pow(11,i);
System.out.println(pwr);
}
}
}