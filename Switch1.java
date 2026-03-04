import java.util.Scanner;
public class Switch1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        switch(age) {
            case 18:
            System.out.println("adoult");
            break;
            case 25:
            System.out.println("you are big adoult");
            break;
            case 50:
            System.out.println("Expriance");
            break;
            default :
            System.out.println("not anything");
        }
    }
}
