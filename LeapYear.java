import java.util.Scanner;
public class LeapYear
{
public static void main (String[] args )
{
Scanner sc = new Scanner(System.in);
System.out.println("enter a number :");
int year = sc.nextInt();
if(year % 100 == 0)
{
  if(year % 400 ==0)
 {
System.out.println("this is Leap year ! " + year);
  }
else
 {
  System.out.println("this is NOT Leap year ! " + year);
 }
  }
else
 {
if (year%4 == 0)
{
System.out.println("this is Leap year ! " +year);
}
else
{
System.out.println("this is NOT Leap year ! " + year);
 }
  }
}
}



   
 

