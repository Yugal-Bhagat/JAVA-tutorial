import java.util.Scanner;
public class Pattern10
{
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
for(int i=1; i<=n; i++){
for(int k=1; k<=i-1; k++){
System.out.print(" ");
}
for(int j=1; j<=n+1-i; j++){
// System.out.print("*");
// System.out.print(j);
// System.out.print(n+1-j);
System.out.print(n+1-i-j+1);
}
System.out.println();
}
}
}

