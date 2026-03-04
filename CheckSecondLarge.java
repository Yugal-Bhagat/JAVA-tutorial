import java.util.Scanner;
public class CheckSecondLarge
{
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("pleace enter three number!");
int a = sc.nextInt();
int b = sc.nextInt();
int c = sc.nextInt();
int secLarge;
if(a>b && a>c)
 {
  if(b>c){
secLarge = b;
  } 
else{
secLarge = c;
 }
  }


else if(b>a && b>c)
 {
  if(a>c){
secLarge = a;
  } 
else{
secLarge = c;
 }
  }


else
 {
  if(a>b){
secLarge = a;
  } 
else{
secLarge = b;
 }
  }

System.out.println( "the large number is :" + secLarge);
}
}

