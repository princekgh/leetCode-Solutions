package problems.arrays;

import java.util.Arrays;

/**
 * Non-Constructible Change
 * Greedy over sorted coins to extend constructible range.
 * Time: O(n log n), Space: O(1) extra.
 */
public class NonConstructibleChange {
    public int nonConstructibleChange(int[] coins) {
        Arrays.sort(coins);
        int currentChange = 0;
        for (int coin : coins) {
            if (coin > currentChange + 1) return currentChange + 1;
            currentChange += coin;
        }
        return currentChange + 1;
    }
}
