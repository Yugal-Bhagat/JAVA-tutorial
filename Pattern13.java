import java.util.Scanner;
public class Pattern13 {
    
public static void main(String[] args)
{
Scanner sc = new Scanner (System.in);
int n = sc.nextInt();
 int num = 1;
 int i =1;
 while (num != 10) {
  // for(int i=1; i<=n; i++)
  while (i<=n) 
  {
    for(int j=1; j<=n; j++){
      if(i==1 &&j<=n || j==2 && i<=n){
        System.out.print(num);
      }
      
    }
    num++;
    i++;
    if(j==n){

System.out.println();
    }
  }
  
 }

}
}
