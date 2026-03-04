import java.util.Scanner;
public class Century
{
public static void main(String[] args)
{
Scanner sc = new Scanner (System.in);
System.out.println("plaese enter a year!");
int year = sc.nextInt();
int cen = year/100;
cen++;
System.out.println(cen +" century");
}
}