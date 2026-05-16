package DTO;

import java.io.Serializable;
import java.math.BigDecimal;

public class TeamMatchStatsDto implements Serializable {
    private int matchId;
    private int teamId;
    private BigDecimal possessionPercent;
    private int shots;
    private int shotsOnTarget;
    private int corners;
    private int fouls;
    private int yellowCards;
    private int redCards;

    public TeamMatchStatsDto() {
    }

    public int getMatchId() {
        return matchId;
    }

    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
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
