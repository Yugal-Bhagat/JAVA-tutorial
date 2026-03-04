import java.util.Scanner;
public class PerfectSquare
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("plaese enter the number");
int num = sc.nextInt();
boolean perSqrt =false ;
for (int i=1; i<=num; i++)
 {
if (num == i*i)
  {
 perSqrt = true;
   break;
  } 
   if (num<i*i) 
   {
  break;
    }
}
if (perSqrt){
 System.out.println("number is perfect square");
}
else{
 System.out.println("number is not perfect square");
}
}
}

