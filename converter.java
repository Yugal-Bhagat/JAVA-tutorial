import java.util.*;
public class converter
{
public static void main(String[] args)
{
Scanner  sc = new Scanner(System.in);
System.out.println("enter your KM : " );
float km = sc.nextFloat();
float mile = 0.621f * km;
System.out.println("in miles : " + mile);
}
}

