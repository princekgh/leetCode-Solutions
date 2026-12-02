package problems.arrays.slidingWindow;

import java.util.HashMap;
import java.util.Map;

public class LargestSubstring {
    public static String largestSubstring(String s) {
        if(s==null || s.isEmpty()) return "";
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int bestLength = 0;
         int bestStart = 0;
         for(int right = 0;right <s.length();right++){
             char c = s.charAt(right);
             if(map.containsKey(c) && map.get(c)>=left){
                 left = map.get(c)+1;
             }
             map.put(c,right);
             if(right-left+1>bestLength){
                 bestLength = right-left+1;
                 bestStart = left;
             }
             }
         return s.substring(bestStart,bestStart+bestLength);
    }
}
