LeetCode Solutions (Java)

Welcome! 👋 This repo collects clean, well‑documented Java solutions to common interview problems. Each solution includes concise comments on the approach and time/space complexity, plus runnable examples.

Project layout
- Source (original versions): `leetcode Problems\src`
- Packaged library (recommended import path): `leetcode Problems\src\problems`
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

Included solutions and examples
1) #1 — Two Sum (values version)
   - Class: `problems.TwoNumberSum`
   - Method: `twoNumbers(int[] nums, int target)` → returns a pair of values or empty array
   - Complexity: Time O(n), Space O(n)
   - Example:
     ```java
     var solver = new problems.TwoNumberSum();
     int[] pair = solver.twoNumbers(new int[]{2,7,11,15}, 9); // [2,7]
     ```

2) #977 — Squares of a Sorted Array
   - Class: `problems.SortedSquaredArray`
   - Method: `sortedSquaredArray(int[] array)`
   - Complexity: Time O(n), Space O(n)
   - Example:
     ```java
     var ssa = new problems.SortedSquaredArray();
     int[] out = ssa.sortedSquaredArray(new int[]{-4,-1,0,3,10}); // [0,1,9,16,100]
     ```

3) #392 — Is Subsequence (plus array/list variant)
   - Class: `problems.ValidateSequence`
   - Methods: `isValidSubsequence(List<Integer> a, List<Integer> s)`, `isSubsequence(String s, String t)`
   - Complexity: Time O(n), Space O(1)
   - Example:
     ```java
     boolean ok = problems.ValidateSequence.isValidSubsequence(
         java.util.Arrays.asList(5,1,22,25,6,-1,8,10),
         java.util.Arrays.asList(1,6,-1,10)
     ); // true
     ```

4) #13 — Roman to Integer
   - Class: `problems.RomanToInteger`
   - Method: `romanToInt(String s)`
   - Complexity: Time O(n), Space O(1)
   - Example:
     ```java
     var r = new problems.RomanToInteger();
     int v = r.romanToInt("MCMXCIV"); // 1994
     ```

5) Non‑Constructible Change (AlgoExpert)
   - Class: `problems.NonConstructibleChange`
   - Method: `nonConstructibleChange(int[] coins)`
   - Complexity: Time O(n log n), Space O(1)
   - Example:
     ```java
     var ncc = new problems.NonConstructibleChange();
     int m = ncc.nonConstructibleChange(new int[]{5,7,1,1,2,3,22}); // 20
     ```

6) Tournament Winner (AlgoExpert)
   - Class: `problems.TournamentWinner`
   - Method: `tournamentWinner(List<List<String>> competitions, List<Integer> results)`
   - Complexity: Time O(n), Space O(t)
   - Example:
     ```java
     var tw = new problems.TournamentWinner();
     var comps = new java.util.ArrayList<java.util.ArrayList<String>>();
     comps.add(new java.util.ArrayList<>(java.util.Arrays.asList("HTML","C#")));
     comps.add(new java.util.ArrayList<>(java.util.Arrays.asList("C#","Python")));
     comps.add(new java.util.ArrayList<>(java.util.Arrays.asList("Python","HTML")));
     var res = new java.util.ArrayList<>(java.util.Arrays.asList(0,0,1));
     String winner = tw.tournamentWinner(comps, res); // "Python"
     ```

Conventions
- Keep solutions minimal and focused with clear comments for approach and complexity.
- Prefer linear‑time and O(1) extra‑space solutions when feasible; call out trade‑offs if not.

Last updated: 2025‑12‑18
