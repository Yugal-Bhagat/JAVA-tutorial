import java.util.Scanner;
public class precticeSwitch {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("enter three subject marks!");
         int sub1 = sc.nextInt();
         int sub2 = sc.nextInt();
         int sub3 = sc.nextInt();
        int  total = sub1+sub2+sub3;
        float avg = total/3.0f;
        System.out.println("the student all subject total marks:" + avg);
        if(avg>=40 && sub1>=33 && sub2>=33 && sub3>=33){
            System.out.println("the student is finaly Pass");
        }
        else{
            System.out.println("Sorry you should FAIL try batter next time");
        }

    }
}
