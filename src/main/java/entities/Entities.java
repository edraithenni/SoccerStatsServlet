package entities;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;

public class Entities {

    public static class Competition {
        public int id;
        public String name;
        public String country;
    }

    public static class Season {
        public int id;
        public int competitionId;
        public int yearStart;
        public int yearEnd;
    }

    public static class Team {
        public int id;
        public String name;
        public String city;
        public int foundedYear;
    }

    public static class Player {
        public int id;
        public String firstName;
        public String lastName;
        public LocalDate birthDate;
        public String nationality;
        public String position;
    }

    public static class Match {
        public int id;
        public int seasonId;
        public LocalDate matchDate;
        public String stadium;
        public int homeTeamId;
        public int awayTeamId;
        public int homeScore;
        public int awayScore;
    }

    public static class TeamMatchStats {
        public int matchId;
        public int teamId;
        public BigDecimal possessionPercent; // NUMERIC(5,2)
        public int shots;
        public int shotsOnTarget;
        public int corners;
        public int fouls;
        public int yellowCards;
        public int redCards;
    }

    public static class PlayerMatchStats {
        public int matchId;
        public int playerId;
        public int minutesPlayed;
        public int goals;
        public int assists;
        public int yellowCards;
        public int redCards;
    }

    public static class MatchEvent {
        public int id;
        public int matchId;
        public int teamId;
        public int playerId;
        public String eventType; // goal, yellow_card, red_card, substitution
        public int minute;
    }
}
