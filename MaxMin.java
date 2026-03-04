public class MaxMin
{
public static void main(String[] args)
{
int[] arr = {22,36,57,25,18,70,40};
int max = arr[0];
int min = arr[0];
for(int i=0; i<arr.length; i++){
if(max < arr[i]){
max = arr[i];
}
else if(min > arr[i]){
min = arr[i];
}
}
System.out.println("in this array maximum number is : "+max);
System.out.println("in this array minimum number is : "+min);
}
}