package org.rosterleague.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "PERSISTENCE_ROSTER_MATCH")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Team team1;

    @ManyToOne(optional = false)
    private Team team2;

    @Column(nullable = false)
    private int score1;

    @Column(nullable = false)
    private int score2;

    @ManyToOne(optional = false)
    private League league;

    public Match() {}

    public Match(Team team1, Team team2, int score1, int score2, League league) {
        this.team1 = team1;
        this.team2 = team2;
        this.score1 = score1;
        this.score2 = score2;
        this.league = league;
    }

    public Long getId() { return id; }
    public Team getTeam1() { return team1; }
    public Team getTeam2() { return team2; }
    public int getScore1() { return score1; }
    public int getScore2() { return score2; }
    public League getLeague() { return league; }

    public void setTeam1(Team team1) { this.team1 = team1; }
    public void setTeam2(Team team2) { this.team2 = team2; }
    public void setScore1(int score1) { this.score1 = score1; }
    public void setScore2(int score2) { this.score2 = score2; }
    public void setLeague(League league) { this.league = league; }
}
