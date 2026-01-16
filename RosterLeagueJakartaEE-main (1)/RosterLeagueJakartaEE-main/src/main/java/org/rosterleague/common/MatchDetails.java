package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;

public class MatchDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String team1Name;
    private final String team2Name;
    private final int score1;
    private final int score2;

    public MatchDetails(String team1Name, String team2Name, int score1, int score2) {
        this.team1Name = team1Name;
        this.team2Name = team2Name;
        this.score1 = score1;
        this.score2 = score2;
    }

    public String getTeam1Name() { return team1Name; }
    public String getTeam2Name() { return team2Name; }
    public int getScore1() { return score1; }
    public int getScore2() { return score2; }

    @Override
    public String toString() {
        return team1Name + " " + score1 + " - " + score2 + " " + team2Name;
    }
}
