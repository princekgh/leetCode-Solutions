package tests;

import problems.arrays.TournamentWinner;

import java.util.ArrayList;
import java.util.Arrays;

public class TestTournamentWinner {
    public static void main(String[] args) {
        TournamentWinner tw = new TournamentWinner();

        ArrayList<ArrayList<String>> competitions = new ArrayList<>();
        competitions.add(new ArrayList<>(Arrays.asList("HTML", "C#")));
        competitions.add(new ArrayList<>(Arrays.asList("C#", "Python")));
        competitions.add(new ArrayList<>(Arrays.asList("Python", "HTML")));
        ArrayList<Integer> results = new ArrayList<>(Arrays.asList(0, 0, 1));

        String winner = tw.tournamentWinner(competitions, results);
        TestUtils.assertEquals("Python", winner, "tournamentWinner sample");

        // Another simple case
        ArrayList<ArrayList<String>> comps2 = new ArrayList<>();
        comps2.add(new ArrayList<>(Arrays.asList("A", "B")));
        comps2.add(new ArrayList<>(Arrays.asList("A", "C")));
        comps2.add(new ArrayList<>(Arrays.asList("B", "C")));
        ArrayList<Integer> res2 = new ArrayList<>(Arrays.asList(1, 1, 0)); // A beats B, A beats C, B beats C
        String winner2 = tw.tournamentWinner(comps2, res2);
        TestUtils.assertEquals("A", winner2, "tournamentWinner A dominates");

        System.out.println("TestTournamentWinner: OK");
    }
}
