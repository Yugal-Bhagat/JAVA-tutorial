import java.util.*;
public class Fibonacci
{
public static void main(String[] args)
{
 Scanner sc = new Scanner(System.in);
System.out.println("enter the Number for fibonacci Series");
int n = sc.nextInt();
int[] fib = new int[n];
 fib[0] = 1;
 fib[1] = 1;
System.out.print("Fibonacci series : ");
for(int i=0; i<n; i++)
{
if(i==0 || i==1){
fib[i] = 1;
}
else{
fib[i] = fib[i-1] + fib[i-2];
}
System.out.print(fib[i]+" ");
}
}
}