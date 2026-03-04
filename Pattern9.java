import java.util.Scanner;
public class Pattern9
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
for(int i=1; i<=n; i++){
for(int k=1; k<=n-i; k++){
System.out.print(" ");
}
for(int j=1; j<=i; j++){
// System.out.print("*");
// System.out.print(j);
// System.out.print(i);
// System.out.print(n+1-j);
System.out.print(n-i+j);
}
System.out.println();
}
}
}
