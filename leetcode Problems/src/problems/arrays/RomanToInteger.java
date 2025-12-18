package problems.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * Roman to Integer
 * Ref: https://leetcode.com/problems/roman-to-integer/
 * Time: O(n), Space: O(1) extra.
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
