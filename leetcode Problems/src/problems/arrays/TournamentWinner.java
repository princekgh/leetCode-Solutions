package problems.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Tournament Winner (AlgoExpert)
 *
 * Problem Statement:
 * There's an algorithms tournament taking place in which teams of programmers compete
 * against each other to solve problems as quickly as possible. Teams compete in a
 * round-robin, where each team faces off against all other teams. Only two teams
 * compete against each other at a time, and for each competition, one team is
 * designated the home team, while the other is the away team. There's always one
 * winner and one loser; there are no ties. A team receives 3 points if it wins and
 * 0 points if it loses. The winner of the tournament is the team that receives
 * the most amount of points.
 *
 * Given an array of pairs representing the teams that have competed against each
 * other and an array containing the results of each competition, write a function
 * that returns the winner of the tournament. The results array contains 1s and 0s:
 * 1 means the home team won, and 0 means the away team won.
 *
 * Example:
 * competitions = [["HTML", "C#"], ["C#", "Python"], ["Python", "HTML"]]
 * results = [0, 0, 1]
 * Output: "Python"
 * // C# beats HTML, Python beats C#, Python beats HTML.
 * // HTML - 0 points, C# - 3 points, Python - 6 points.
 *
 * Logic Explanation:
 * 1. Use a hash map to keep track of each team's points.
 * 2. Keep track of the current team with the most points (currentWinner).
 * 3. Iterate through all competitions:
 *    - Determine the winning team based on the result (1 = home, 0 = away).
 *    - Update the winning team's score in the map (+3 points).
 *    - Compare the winning team's updated score with the score of the currentWinner.
 *    - If it's greater, update currentWinner.
 * 4. Return currentWinner.
 *
 * Time Complexity: O(n) - where n is the number of competitions.
 * Space Complexity: O(k) - where k is the number of teams.
 */
public class TournamentWinner {
    public String tournamentWinner(ArrayList<ArrayList<String>> competitions, ArrayList<Integer> results) {
        Map<String, Integer> scoreMap = new HashMap<>();
        String currentWinner = "";
        int maxScore = 0;

        for (int i = 0; i < competitions.size(); i++) {
            ArrayList<String> match = competitions.get(i);
            String homeTeam = match.get(0);
            String awayTeam = match.get(1);
            int result = results.get(i);

            String winningTeam = (result == 1) ? homeTeam : awayTeam;
            scoreMap.put(winningTeam, scoreMap.getOrDefault(winningTeam, 0) + 3);
            int teamScore = scoreMap.get(winningTeam);
            if (teamScore > maxScore) {
                maxScore = teamScore;
                currentWinner = winningTeam;
            }
        }
        return currentWinner;
    }
}
