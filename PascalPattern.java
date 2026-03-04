import java.util.Scanner;
public class PascalPattern
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int value = 1;
for(int i=1; i<=n; i++){
for(int j=1; j<=i; j++){
 value = pascal(i,j);
System.out.print(value +" ");
}
System.out.println();
}
}
 public static int pascal(int line, int col){

if(col==1 || col==line){
return 1;
}
else{
return (pascal(line-1, col-1) + pascal(line-1, col));
}
}
}