import java.util.Scanner;
public class prectice3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("please entar the number:");
int num = sc.nextInt();
// if(num>50){
//     System.out.println("the number is grater than 50");
// }
// else if (num<50){
//     System.out.println("the nuber is less than 50");
// }
// else{
//     System.out.println("the number is equal to 50");
// }
   
if(num>=1 && num<=10){
    System.out.println("the number is between 1 and 10");
}
else{
    System.out.println("the nuber is not between them");
}
}
}
