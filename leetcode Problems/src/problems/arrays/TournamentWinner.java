package problems.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Tournament Winner (AlgoExpert)
 *
 * Given matches and results (1 = home wins, 0 = away wins), award 3 points per win
 * and return the overall winner.
 * Time: O(n), Space: O(t) where t is number of teams.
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
