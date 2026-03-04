import java.util.*;
public class Prectice6{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        // String str = sc.nextLine();
        // System.out.println("Hello "+ str); 

        int a = sc.nextInt();
        int b = sc.nextInt();

        // int sum = a + b;
        // System.out.println("sum of two number:"+sum);

        // int div = a / b;
        // System.out.println("division of two number:"+ div);

        // int exp = -5 + 8 *6;
        // int exp = (55+9) % 9;
    //  int exp = 20 + -3*5/8;
    // int exp = 5+15/3*2-8%3;
    // double exp = (25.5*3.5-3.5*3.5)/(40.5-4.5);
    //     System.out.println(exp);

        // float r = 7.5f;
        // float area = 3.14f * r*r;
        // float peri = 2*3.14f*r;
        // System.out.println(area);
        // System.out.println(peri);

        // int a=36;
        // int b=34;
        // int c=20;
        // float avg =(a+b+c)/3.0f;
        // System.out.println(avg);

        // int a = 2;
        // int b = 3;
        // int area = a*b;
        // int peri = 2*(a+b);
        // System.out.println(area);
        // System.out.println(peri);

        // int a = 3;
        // int b = 4;
        // int c =5;
        // float s = (a+b+c)/2.0f;
        // float peri = 2*s;
        // double area = Math.sqrt((s*(s-a)*(s-b)*(s-c)));
        // System.out.println(peri);
        // System.out.println(area);

        // int minute =sc.nextInt();
        // int year = minute/(60*24*365);
        // int remainMinute = minute%(60*24*365);
        // int day = remainMinute/(60*24);
        // System.out.println("year: "+ year +" and day: "+day);

        // int second  = sc.nextInt();
        // int hour = second/(60*60);
        // int remainSecond = second%(60*60);
        // int minute = remainSecond/60;
        // int Rsecond = remainSecond %60;
        // System.out.println(second+"second in which "+hour+" hours, "+minute+" minutes and "+Rsecond+" second"); 
// int sum = 0;
//         for (int i=1; i<=5; i++){
//             System.out.println("enter the number "+i);
//             int num = sc.nextInt();
// sum = sum + num;
//         }
//         System.out.println("the sum of 5 number is "+sum);
//         double avg = sum/5;
//         System.out.println("the avarage of number is "+avg);

int diff = a-b;
System.out.println(diff);
int distance = Math.abs(a-b);
System.out.println("distance :"+distance);
int max = Math.max(a, b);
int min = Math.min(a,b);
System.out.println(max);
System.out.println(min);

   }
}