import java.util.*;
public class Hacker6{

   static boolean flag =true;
   static int B;
   static int H;
   
   static {
       Scanner scanner = new Scanner(System.in);
       B = scanner.nextInt();
       H = scanner.nextInt();
       scanner.close();
       
       try {
           if (B <= 0 || H <= 0) {
        flag = false;
               throw new Exception("java.lang.Exception: Breadth and height must be positive");
           }
       } catch (Exception e) {
           System.out.println(e.getMessage());
       }
   }



public static void main(String[] args){
       if(flag){
           int area=B*H;
           System.out.print(area);
       }
       
   }

}