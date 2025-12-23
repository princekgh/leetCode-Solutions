LeetCode Solutions (Java)

Welcome! 👋 This repo collects clean, well‑documented Java solutions to common interview problems. Each solution includes concise comments on the approach and time/space complexity, plus runnable examples.

Project layout
- Source (original versions): `leetcode Problems\src`
- Packaged library (recommended import path): `leetcode Problems\src\problems\arrays`
- Simple runnable tests: `leetcode Problems\src\tests`

Quick start: compile and run tests (PowerShell on Windows)
1) Compile everything into `out`:
   - PowerShell:
     ```powershell
     javac -d out (Get-ChildItem -Recurse -Filter *.java -Path "leetcode Problems\src").FullName
     ```
2) Run tests:
   - `java -cp out tests.TestTwoNumberSum`
   - `java -cp out tests.TestSortedSquaredArray`
   - `java -cp out tests.TestValidateSequence`
   - `java -cp out tests.TestRomanToInteger`
   - `java -cp out tests.TestNonConstructibleChange`
   - `java -cp out tests.TestTournamentWinner`
   - `java -cp out tests.TestTransposeMatrix`
   - `java -cp out tests.TestSmallestDifference`
   - `java -cp out tests.TestLongestOnes`
   - `java -cp out tests.TestLengthOfLongestSubstring`
   - `java -cp out tests.TestLongestRepeatingCharacterReplacement`

Included solutions and examples
1) #1 — Two Sum (values version)
   - Class: `problems.arrays.TwoNumberSum`
   - Method: `twoNumbers(int[] nums, int target)` → returns a pair of values or empty array
   - Complexity: Time O(n), Space O(n)
   - LeetCode: https://leetcode.com/problems/two-sum/
   - Example:
     ```java
     var solver = new problems.arrays.TwoNumberSum();
     int[] pair = solver.twoNumbers(new int[]{2,7,11,15}, 9); // [2,7]
     ```

2) #977 — Squares of a Sorted Array
   - Class: `problems.arrays.SortedSquaredArray`
   - Method: `sortedSquaredArray(int[] array)`
   - Complexity: Time O(n), Space O(n)
   - LeetCode: https://leetcode.com/problems/squares-of-a-sorted-array/
   - Example:
     ```java
     var ssa = new problems.arrays.SortedSquaredArray();
     int[] out = ssa.sortedSquaredArray(new int[]{-4,-1,0,3,10}); // [0,1,9,16,100]
     ```

3) #392 — Is Subsequence (plus array/list variant)
   - Class: `problems.arrays.ValidateSequence`
   - Methods: `isValidSubsequence(List<Integer> a, List<Integer> s)`, `isSubsequence(String s, String t)`
   - Complexity: Time O(n), Space O(1)
   - LeetCode: https://leetcode.com/problems/is-subsequence/
   - Example:
     ```java
     boolean ok = problems.arrays.ValidateSequence.isValidSubsequence(
         java.util.Arrays.asList(5,1,22,25,6,-1,8,10),
         java.util.Arrays.asList(1,6,-1,10)
     ); // true
     ```

4) #13 — Roman to Integer
   - Class: `problems.arrays.RomanToInteger`
   - Method: `romanToInt(String s)`
   - Complexity: Time O(n), Space O(1)
   - LeetCode: https://leetcode.com/problems/roman-to-integer/
   - Example:
     ```java
     var r = new problems.arrays.RomanToInteger();
     int v = r.romanToInt("MCMXCIV"); // 1994
     ```

5) Non‑Constructible Change (AlgoExpert)
   - Class: `problems.arrays.NonConstructibleChange`
   - Method: `nonConstructibleChange(int[] coins)`
   - Complexity: Time O(n log n), Space O(1)
   - Example:
     ```java
     var ncc = new problems.arrays.NonConstructibleChange();
     int m = ncc.nonConstructibleChange(new int[]{5,7,1,1,2,3,22}); // 20
     ```

6) Tournament Winner (AlgoExpert)
   - Class: `problems.arrays.TournamentWinner`
   - Method: `tournamentWinner(List<List<String>> competitions, List<Integer> results)`
   - Complexity: Time O(n), Space O(t)
   - Example:
     ```java
     var tw = new problems.arrays.TournamentWinner();
     var comps = new java.util.ArrayList<java.util.ArrayList<String>>();
     comps.add(new java.util.ArrayList<>(java.util.Arrays.asList("HTML","C#")));
     comps.add(new java.util.ArrayList<>(java.util.Arrays.asList("C#","Python")));
     comps.add(new java.util.ArrayList<>(java.util.Arrays.asList("Python","HTML")));
     var res = new java.util.ArrayList<>(java.util.Arrays.asList(0,0,1));
     String winner = tw.tournamentWinner(comps, res); // "Python"
     ```

7) #867 — Transpose Matrix
   - Class: `problems.arrays.TransposeMatrix`
   - Method: `transposeMatrix(int[][] matrix)`
   - Complexity: Time O(m*n), Space O(m*n)
   - LeetCode: https://leetcode.com/problems/transpose-matrix/
   - Example:
     ```java
     var tm = new problems.arrays.TransposeMatrix();
     int[][] out = tm.transposeMatrix(new int[][]{{1,2,3},{4,5,6}});
     // out = {{1,4},{2,5},{3,6}}
     ```

 8) Smallest Difference (AlgoExpert / LeetCode LCCI 16.06)
    - Class: `problems.arrays.SmallestDifference`
    - Method: `smallestDifference(int[] arrayOne, int[] arrayTwo)`
    - Complexity: Time O(n log n + m log m), Space O(1)
    - LeetCode: https://leetcode.cn/problems/smallest-difference-lcci/
    - Example:
      ```java
      int[] out = problems.arrays.SmallestDifference.smallestDifference(
          new int[]{-1, 5, 10, 20, 28, 3},
          new int[]{26, 134, 135, 15, 17}
      ); // [28, 26]
      ```

9) #1200 — Minimum Absolute Difference
   - Class: `problems.arrays.MinimumAbsDifference`
   - Method: `minimumAbsDifference(int[] arr)`
   - Complexity: Time O(n log n), Space O(n)
   - LeetCode: https://leetcode.com/problems/minimum-absolute-difference/
   - Example:
     ```java
     var solver = new problems.arrays.MinimumAbsDifference();
     List<List<Integer>> out = solver.minimumAbsDifference(new int[]{4,2,1,3});
    // out = [[1,2],[2,3],[3,4]]
    ```

10) #1004 — Max Consecutive Ones III
    - Class: `problems.arrays.slidingWindow.LongestOnes`
    - Method: `longestOnes(int[] nums, int k)`
    - Complexity: Time O(n), Space O(1)
    - LeetCode: https://leetcode.com/problems/max-consecutive-ones-iii/
    - Example:
      ```java
      var solver = new problems.arrays.slidingWindow.LongestOnes();
      int out = solver.longestOnes(new int[]{1,1,1,0,0,0,1,1,1,1,0}, 2); // 6
      ```

11) #3 — Longest Substring Without Repeating Characters
    - Class: `problems.arrays.slidingWindow.LengthOfLongestSubstring`
    - Method: `lengthOfLongestSubstring(String s)`
    - Complexity: Time O(n), Space O(min(m, n))
    - LeetCode: https://leetcode.com/problems/longest-substring-without-repeating-characters/
    - Example:
      ```java
      var solver = new problems.arrays.slidingWindow.LengthOfLongestSubstring();
      int out = solver.lengthOfLongestSubstring("abcabcbb"); // 3
      ```

12) #424 — Longest Repeating Character Replacement
    - Class: `problems.arrays.slidingWindow.LongestRepeatingCharacterReplacement`
    - Method: `characterReplacement(String s, int k)`
    - Complexity: Time O(n), Space O(1)
    - LeetCode: https://leetcode.com/problems/longest-repeating-character-replacement/
    - Example:
      ```java
      var solver = new problems.arrays.slidingWindow.LongestRepeatingCharacterReplacement();
      int out = solver.characterReplacement("ABAB", 2); // 4
      ```

Conventions
- Keep solutions minimal and focused with clear comments for approach and complexity.
- Prefer linear‑time and O(1) extra‑space solutions when feasible; call out trade‑offs if not.

Last updated: 2025‑12‑23
