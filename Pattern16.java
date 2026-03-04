import java.util.Scanner;
public class Pattern16
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
for(int i=1; i<=n; i++)
{
  if(i<=n/2+1){
for(int j=1; j<=i; j++){
// System.out.print("*");
// System.out.print(j);
// System.out.print(n/2+1-j+1);
System.out.print(n/2+2-i+j-1);
}
System.out.println();
}
else
{
for(int k=1; k<=n-i+1; k++){
// System.out.print("*");
// System.out.print(k);
// System.out.print(n/2+1-k+1);
System.out.print(i-n/2+k-1);
}
System.out.println();
}
}
}
}