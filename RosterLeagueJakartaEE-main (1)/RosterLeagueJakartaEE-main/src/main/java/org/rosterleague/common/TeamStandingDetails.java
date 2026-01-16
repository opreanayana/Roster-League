package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public class TeamStandingDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String teamId;
    private final String teamName;
    private final int points;
    private final List<PlayerDetails> playersOrderedByPointsDesc;

    public TeamStandingDetails(String teamId, String teamName, int points, List<PlayerDetails> playersOrderedByPointsDesc) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.points = points;
        this.playersOrderedByPointsDesc = playersOrderedByPointsDesc;
    }

    public String getTeamId() { return teamId; }
    public String getTeamName() { return teamName; }
    public int getPoints() { return points; }
    public List<PlayerDetails> getPlayersOrderedByPointsDesc() { return playersOrderedByPointsDesc; }

    @Override
    public String toString() {
        return teamName + " | points=" + points;
    }
}
