 import java.util.Arrays;
public class GreedyCoinChange {
    public static void main(String[] args) {
        int[] coins = {1, 5, 10, 25}; // Coin denominations
        int amount = 63; // Amount for which to make change
        
        int[] change = greedyCoinChange(coins, amount);
        System.out.println("Coins used for change: " + Arrays.toString(change));
        System.out.println("Minimum number of coins required: " + change.length);
    }

    public static int[] greedyCoinChange(int[] coins, int amount) {
        Arrays.sort(coins); // Sort coins in ascending order
        int[] result = new int[amount];
        int index = 0;

        // Iterate through coins in descending order
        for (int i = coins.length - 1; i >= 0; i--) {
            while (amount >= coins[i]) {
                amount -= coins[i];
                result[index++] = coins[i];
            }
        }

        // Trim the result array to remove unused slots
        return Arrays.copyOf(result, index);
    }
}
 
