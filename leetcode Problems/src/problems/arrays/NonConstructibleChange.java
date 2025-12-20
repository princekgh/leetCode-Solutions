package problems.arrays;

import java.util.Arrays;

/**
 * Non-Constructible Change (AlgoExpert)
 *
 * Problem Statement:
 * Given an array of positive integers representing the values of coins in your possession,
 * write a function that returns the minimum amount of change (the minimum sum of money)
 * that you cannot create. The given coins can have any positive integer value and
 * aren't necessarily unique (i.e., you can have multiple coins of the same value).
 *
 * Example:
 * coins = [5, 7, 1, 1, 2, 3, 22]
 * Output: 20
 *
 * Logic Explanation:
 * 1. Sort the coins in ascending order.
 * 2. Keep track of the 'currentChange' we can create (initially 0).
 * 3. Iterate through each coin:
 *    - If the current coin value is greater than 'currentChange + 1', it means we cannot
 *      create 'currentChange + 1' amount of change, so we return it.
 *    - Otherwise, we can now create all change up to 'currentChange + coin'.
 * 4. If we finish the loop, the smallest non-constructible change is 'currentChange + 1'.
 *
 * Time Complexity: O(n log n) - due to sorting.
 * Space Complexity: O(1) - if sorted in place, or O(n) depending on the sorting implementation.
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
