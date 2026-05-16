package service;

import entities.Entities.Match;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public final class MatchIdResolver {

    private MatchIdResolver() {}

    public static Optional<Integer> resolveId(List<Match> matches, Match match) {
        return matches.stream()
                .filter(m -> m.seasonId == match.seasonId)
                .filter(m -> m.homeTeamId == match.homeTeamId)
                .filter(m -> m.awayTeamId == match.awayTeamId)
                .filter(m -> m.homeScore == match.homeScore)
                .filter(m -> m.awayScore == match.awayScore)
                .filter(m -> datesEqual(m.matchDate, match.matchDate))
                .filter(m -> stringsEqual(normalizeStadium(m.stadium), normalizeStadium(match.stadium)))
                .map(m -> m.id)
                .max(Integer::compareTo);
    }

    //utils for lab2
    private static boolean datesEqual(LocalDate a, LocalDate b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        return a.equals(b);
    }

    private static boolean stringsEqual(String a, String b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        return a.equals(b);
    }

    public static String normalizeStadium(String stadium) {
        if (stadium == null) {
            return null;
        }
        String trimmed = stadium.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
