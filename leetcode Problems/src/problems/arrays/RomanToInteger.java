package problems.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * Roman to Integer
 *
 * Problem Statement:
 * Roman numerals are represented by seven different symbols: I, V, X, L, C, D and M.
 * Given a roman numeral, convert it to an integer.
 *
 * LeetCode Link: https://leetcode.com/problems/roman-to-integer/
 *
 * Example:
 * Input: s = "MCMXCIV"
 * Output: 1994
 * Explanation: M = 1000, CM = 900, XC = 90 and IV = 4.
 *
 * Logic Explanation:
 * 1. Create a map to store the values of Roman symbols.
 * 2. Iterate through the string from left to right.
 * 3. Compare the current symbol's value with the next symbol's value:
 *    - If the current value is less than the next value, it's a subtraction case (e.g., IV = 4).
 *      Add (next - current) to the result and skip the next symbol.
 *    - Otherwise, add the current symbol's value to the result.
 * 4. Return the total result.
 *
 * Time Complexity: O(n) - where n is the length of the string.
 * Space Complexity: O(1) - as the map size is constant (7 symbols).
 */
public class RomanToInteger {
    public int romanToInt(String s) {
        Map<Character, Integer> romanToInt = new HashMap<>();
        romanToInt.put('I', 1);
        romanToInt.put('V', 5);
        romanToInt.put('X', 10);
        romanToInt.put('L', 50);
        romanToInt.put('C', 100);
        romanToInt.put('D', 500);
        romanToInt.put('M', 1000);
        int resultToInteger = 0;
        int len = s.length();
        int i = 0;
        while (i < len) {
            if (i < len - 1 && romanToInt.get(s.charAt(i)) < romanToInt.get(s.charAt(i + 1))) {
                resultToInteger += romanToInt.get(s.charAt(i + 1)) - romanToInt.get(s.charAt(i));
                i += 2;
            } else {
                resultToInteger += romanToInt.get(s.charAt(i));
                i++;
            }
        }
        return resultToInteger;
    }
}
