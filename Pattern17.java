import java.util.Scanner;
public class Pattern17
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
int n = sc.nextInt();
for(int i=1; i<=2*n-1; i++)
{
if(i<=n){
for(int k=1; k<=n-i; k++){
System.out.print(" ");
}
for(int j=1; j<=i; j++){
// System.out.print("*");
// System.out.print(j);
System.out.print(n+1-j);
}
System.out.println();
}
else{
for(int k=1; k<=i-n; k++){
System.out.print(" ");
}
for(int j=1; j<=2*n-i; j++){
// System.out.print("*");
// System.out.print(j);
System.out.print(n+1-j);
}
System.out.println();
 }
}
}
}