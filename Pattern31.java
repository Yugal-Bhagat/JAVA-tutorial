import java.util.Scanner;
public class Pattern31
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
char ch ='A';
for(int i=1; i<=n; i++){
for(int j=1; j<=i; j++){
System.out.print((char)(ch-1+j));
}
for(int k=1; k<i; k++){
System.out.print((char)(ch+i-1-k));
}
System.out.println();
}
}
}
