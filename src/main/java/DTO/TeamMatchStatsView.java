package DTO;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TeamMatchStatsView implements Serializable {
    private int matchId;
    private int seasonId;
    private LocalDate matchDate;
    private String stadium;
    private int homeTeamId;
    private int awayTeamId;
    private int homeScore;
    private int awayScore;
    private boolean win;

    private int teamId;
    private String teamName;
    private String opponentName;
    private String competitionName;
    private int seasonYearStart;
    private int seasonYearEnd;
    private BigDecimal possessionPercent;
    private int shots;
    private int shotsOnTarget;
    private int corners;
    private int fouls;
    private int yellowCards;
    private int redCards;

    public TeamMatchStatsView() {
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

    public boolean isWin() {
        return win;
    }

    public void setWin(boolean win) {
        this.win = win;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getOpponentName() {
        return opponentName;
    }

    public void setOpponentName(String opponentName) {
        this.opponentName = opponentName;
    }

    public String getCompetitionName() {
        return competitionName;
    }

    public void setCompetitionName(String competitionName) {
        this.competitionName = competitionName;
    }

    public int getSeasonYearStart() {
        return seasonYearStart;
    }

    public void setSeasonYearStart(int seasonYearStart) {
        this.seasonYearStart = seasonYearStart;
    }

    public int getSeasonYearEnd() {
        return seasonYearEnd;
    }

    public void setSeasonYearEnd(int seasonYearEnd) {
        this.seasonYearEnd = seasonYearEnd;
    }

    public BigDecimal getPossessionPercent() {
        return possessionPercent;
    }

    public void setPossessionPercent(BigDecimal possessionPercent) {
        this.possessionPercent = possessionPercent;
    }

    public int getShots() {
        return shots;
    }

    public void setShots(int shots) {
        this.shots = shots;
    }

    public int getShotsOnTarget() {
        return shotsOnTarget;
    }

    public void setShotsOnTarget(int shotsOnTarget) {
        this.shotsOnTarget = shotsOnTarget;
    }

    public int getCorners() {
        return corners;
    }

    public void setCorners(int corners) {
        this.corners = corners;
    }

    public int getFouls() {
        return fouls;
    }

    public void setFouls(int fouls) {
        this.fouls = fouls;
    }

    public int getYellowCards() {
        return yellowCards;
    }

    public void setYellowCards(int yellowCards) {
        this.yellowCards = yellowCards;
    }

    public int getRedCards() {
        return redCards;
    }

    public void setRedCards(int redCards) {
        this.redCards = redCards;
    }
}
