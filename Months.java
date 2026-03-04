import java.util.Scanner;
public class Months
{
public static void main (String[] args )
{
Scanner sc = new Scanner(System.in);
System.out.println("enter the charecter !");
char ch = sc.next().charAt(0);
switch(ch){
case 'J':
System.out.println("january");
break;
case 'F':
System.out.println("february");
break;
case 'M':
System.out.println("March");
break;
case 'A':
System.out.println("April");
break;
case 'm':
System.out.println("may");
break;
case 'j':
System.out.println("june");
break;
case 'y':
System.out.println("july");
break;
case 'a':
System.out.println("august");
break;
case 'S':
System.out.println("september");
break;
case 'N':
System.out.println("november");
break;
case 'D':
System.out.println("december");
break;
default :
System.out.println("you enter wrong charecter !");
}
}
}
