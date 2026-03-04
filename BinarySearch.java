import java.util.Scanner;
public class BinarySearch
{
public static void main(String[] args)
{
  Scanner sc = new Scanner(System.in);
int[] arr = {12,15,16,19,30,35};
System.out.println("enter the number for searching in the array");
 int searchItem = sc.nextInt();
int start = 0;
int end = arr.length-1;
int index = -1;
while(start<=end){
int mid = (start + end)/2;
if(searchItem < arr[mid])
{
end = mid-1;
}
else if (searchItem > arr[mid])
{
start = mid+1;
}
else{
index = mid;
break;
}
}
if(index != -1){
System.out.println("the number " + searchItem + " is parsent at index " + index);
}
else {
System.out.println("the number " + searchItem + " is not parsent in this array");
}
}
}
 
