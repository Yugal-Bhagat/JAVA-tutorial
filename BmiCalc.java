import java.util.Scanner;
public class BmiCalc {
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("enter the weight in kg");
double weight = sc.nextInt();
System.out.println("enter the height in meter");
double height = sc.nextInt();
double calBmi = weight / height;
System.out.println("the BMI is "+ calBmi);
if(calBmi<18){
    System.out.println("this is the underweight");
}
else if(calBmi>=18 && calBmi<25){
System.out.println("this the normal weight");
}
else if(calBmi>=25 && calBmi<40){
    System.out.println("this is over weight");
}
else{
    System.out.println("this is obese");
}
    }
   
}
