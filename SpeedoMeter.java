import java.util.*;
public class SpeedoMeter {
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("enter the distance in meter:");
int meter =sc.nextInt();

System.out.println("enter the time like second, minutes, hours");
int Sec = sc.nextInt();
int Min = sc.nextInt();
int Hour = sc.nextInt();
int totalTimeInSec = Hour*3600 + Min*60 + Sec;

System.out.println("the total time in the second :"+ totalTimeInSec);
float speed1 = meter/totalTimeInSec;
float speed2 = (meter/1000.0f)/(totalTimeInSec/3600.0f);
float speed3 = (meter/1609.0f)/(totalTimeInSec/3600.0f);
System.out.println("the speed is "+speed1 +" meter pr second");
System.out.println("the speed is "+speed2+" kilometer pr hour");
System.out.println("the speed is "+speed3+" mile pr hour");

    }
}
