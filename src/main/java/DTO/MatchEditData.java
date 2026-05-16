package DTO;

import java.io.Serializable;
import java.time.LocalDate;

public class MatchEditData implements Serializable {
    private int matchId;
    private int seasonId;
    private LocalDate matchDate;
    private String stadium;
    private int homeTeamId;
    private int awayTeamId;
    private int homeScore;
    private int awayScore;
    private String homeTeamName;
    private String awayTeamName;
    private TeamMatchStatsDto homeStats;
    private TeamMatchStatsDto awayStats;

    public MatchEditData() {
    }

    public int getMatchId() {
        return matchId;
    }

    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }

    public int getSeasonId() {
        return seasonId;
    }

    public void setSeasonId(int seasonId) {
        this.seasonId = seasonId;
    }

    public LocalDate getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(LocalDate matchDate) {
        this.matchDate = matchDate;
    }

    public String getStadium() {
        return stadium;
    }

    public void setStadium(String stadium) {
        this.stadium = stadium;
    }

    public int getHomeTeamId() {
        return homeTeamId;
    }

    public void setHomeTeamId(int homeTeamId) {
        this.homeTeamId = homeTeamId;
    }

    public int getAwayTeamId() {
        return awayTeamId;
    }

    public void setAwayTeamId(int awayTeamId) {
        this.awayTeamId = awayTeamId;
    }

    public int getHomeScore() {
        return homeScore;
    }

    public void setHomeScore(int homeScore) {
        this.homeScore = homeScore;
    }

    public int getAwayScore() {
        return awayScore;
    }

    public void setAwayScore(int awayScore) {
        this.awayScore = awayScore;
    }

    public String getHomeTeamName() {
        return homeTeamName;
    }

    public void setHomeTeamName(String homeTeamName) {
        this.homeTeamName = homeTeamName;
    }

    public String getAwayTeamName() {
        return awayTeamName;
    }

    public void setAwayTeamName(String awayTeamName) {
        this.awayTeamName = awayTeamName;
    }

    public TeamMatchStatsDto getHomeStats() {
        return homeStats;
    }

    public void setHomeStats(TeamMatchStatsDto homeStats) {
        this.homeStats = homeStats;
    }

    public TeamMatchStatsDto getAwayStats() {
        return awayStats;
    }

    public void setAwayStats(TeamMatchStatsDto awayStats) {
        this.awayStats = awayStats;
    }
}
