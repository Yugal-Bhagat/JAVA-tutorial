import java.util.Scanner;
public class Calculator
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("enter frist number:");
int a = sc.nextInt();
System.out.println("enter second number:");
int b = sc.nextInt();
System.out.println("enter a symbol you preform a calculator!");
char ch = sc.next().charAt(0);

switch(ch){
case '+':
int sum = a+b;
System.out.println("perform a addition:" + sum);
break;

case '-':
int sub = a-b;
System.out.println("perform a subtraction:" + sub);
break;

case '*':
int mul = a*b;
System.out.println("preform a multiflication:"+ mul);
break;

case '/':
float div = a/b;
System.out.println("perform a division:"+ div);
break;

case '%':
int mod = a%b;
System.out.println("perform a modular :"+ mod);
 break;
default:
System.out.println("you enter a wrong symbol!");
 }
  }
   }
