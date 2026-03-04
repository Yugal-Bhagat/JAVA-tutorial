import java.util.Scanner;

public class Hacker9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("please input A string From keyboard : ");
        String str = sc.next();
        String revs = "";
        for(int i=str.length()-1; i>=0; i--){
            revs = revs + str.charAt(i);
        }
        System.out.println(" the revrse string is : "+revs);
        if(revs.equals(str)){
            System.out.println("palinadrome String !");
        }
        else {
            System.out.println(" not a palindrome String !");
        }
    }
}
