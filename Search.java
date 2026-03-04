import java.util.Scanner;

public class Search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {35, 24, 20, 39, 34};
        
        System.out.print("Enter a number to search: ");
        int searchNumber = sc.nextInt();
        
        boolean found = false;
        int index = -1; // Initialize to -1 to indicate not found
        
        for (int i = 0; i < arr.length; i++) {
            if (searchNumber == arr[i]) {
                found = true;
                index = i;
                break;        
     }
        }
        
        if (found) {
            System.out.println("The number " + searchNumber + " is found at index " + index);
        } else {
            System.out.println("The number " + searchNumber + " is not found in the array.");
        }
    }
}
