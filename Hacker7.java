import java.util.Scanner;

public class Hacker7 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int k = sc.nextInt();
        String[] arr = new String[s.length()-k+1];
        for(int i=0; i<=s.length()-k; i++){
          arr[i] = s.substring(i,k+i);
        }
        for(String ele: arr){
                    System.out.print(ele +"\t");
                }
    }
}
