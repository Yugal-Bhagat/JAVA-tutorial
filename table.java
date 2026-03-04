import java.util.Scanner;

public class table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number!");
        int n = sc.nextInt();
        int mul;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                mul = 2 * i;
                System.out.println("2 x " + i + " = " + mul);
            } else {
                mul = 3 * i;
                System.out.println("3 x " + i + " = " + mul);

            }
        }
    }
}
// import java.util.Scanner;

// public class table {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the number:");
//         int n = sc.nextInt();
//         int mul;
//         StringBuilder evenNumbers = new StringBuilder();
//         StringBuilder oddNumbers = new StringBuilder();
        
//         for (int i = 1; i <= n; i++) {
//             if (i % 2 == 0) {
//                 mul = 2 * i;
//                 evenNumbers.append("2 x " + i + " = " + mul).append("\n");
//             } else {
//                 mul = 3 * i;
//                 oddNumbers.append("3 x " + i + " = " + mul).append("\n");
//             }
//         }
        
//         System.out.println("Even numbers: " + evenNumbers.toString());
//         System.out.println("Odd numbers: " + oddNumbers.toString());
//     }
// }
