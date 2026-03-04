import java.util.Scanner;
public class Pattern12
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
// System.out.print(j);
System.out.print(i+1-j);
}
for(int l=1; l<i; l++){
// System.out.print(i-l);
System.out.print(l+1);
}
System.out.println();
}
}
}

