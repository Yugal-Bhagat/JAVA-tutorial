import java.util.Scanner;
public class Pattern15
{
public static void main(String[] args)
{
Scanner sc = new Scanner (System.in);
int n = sc.nextInt();
for (int i=1; i<=n; i++){
for(int k=1; k<i; k++){
System.out.print(" ");
}
for(int j=1; j<=n+1-i; j++){
// System.out.print(n+2-(i+j));
// System.out.print(n+1-j);
System.out.print(j);

}
for(int l=1; l<n+1-i; l++){
// System.out.print(l+1);
// System.out.print(l+i);
System.out.print(n-i-l+1);

}
System.out.println();
}
}
}