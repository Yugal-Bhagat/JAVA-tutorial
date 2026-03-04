import java.util.Random;
import java.util.Scanner;

public class Game {

    public static void main(String[] args) {
        // Create a Random object
        Random random = new Random();
        // Generate a random integer between 0 (inclusive) and 100 (exclusive)2
        int randomNumber = random.nextInt(5);
        // create a Scanner object for user input
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter the user value!:");
        int userNumber = sc.nextInt();

        System.out.println("Random number: " + randomNumber);
        System.out.println("user number:" + userNumber);

        // initialize the number for rock paper sejar
        int rock = 0;
        int sejar = 1;
        int paper = 2;

        // for condition game is started
        if (randomNumber == userNumber) {
            System.out.println("Tie !");
        } else {
            if (randomNumber == rock && userNumber == sejar || randomNumber == sejar && userNumber == paper
                    || randomNumber == paper && userNumber == rock) {
                System.out.println("computer is win");
            } else {
                System.out.println("user is win");
            }

        }

    }
}
