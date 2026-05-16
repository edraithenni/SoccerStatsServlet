package service;

import DAO.CompetitionDAO;
import DAO.MatchDAO;
import DAO.SeasonDAO;
import DAO.TeamDAO;
import DAO.TeamMatchStatsDAO;
import DTO.AddMatchInput;
import DTO.MatchEditData;
import DTO.SeasonOption;
import DTO.TeamMatchStatsView;
import DTO.TeamMatchStatsDto;
import entities.Entities.Match;
import entities.Entities.TeamMatchStats;
import entities.Entities.Season;
import entities.Entities.Team;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StatsService {

    private final TeamDAO teamDAO = new TeamDAO();
    private final TeamMatchStatsDAO teamMatchStatsDAO = new TeamMatchStatsDAO();
    private final MatchDAO matchDAO = new MatchDAO();
    private final SeasonDAO seasonDAO = new SeasonDAO();
    private final CompetitionDAO competitionDAO = new CompetitionDAO();

    public List<TeamMatchStatsView> getTeamStatsByPeriod(String teamName, LocalDate start, LocalDate end) {
        Optional<Integer> teamId = teamDAO.getIdByName(teamName);
        if (teamId.isEmpty()) {
            return Collections.emptyList();
        }
        return teamMatchStatsDAO.getByTeamAndPeriod(teamId.get(), start, end);
    }

    public List<String> getAllTeamNames() {
        return teamDAO.getAll().stream()
                .map(t -> t.name)
                .sorted()
                .collect(Collectors.toList());
    }

    public Optional<Integer> getTeamIdByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return Optional.empty();
        }
        return teamDAO.getIdByName(name.trim());
    }

    public List<SeasonOption> getSeasonOptions() {
        List<Season> seasons = seasonDAO.getAll();
        Map<Integer, String> competitionNames = competitionDAO.getAll().stream()
                .collect(Collectors.toMap(c -> c.id, c -> c.name));
        return seasons.stream()
                .sorted(Comparator.comparingInt(s -> s.yearStart))
                .map(s -> {
                    SeasonOption opt = new SeasonOption();
                    String compName = competitionNames.getOrDefault(s.competitionId, "Competition");
                    opt.setId(s.id);
                    opt.setLabel(compName + " " + s.yearStart + "/" + s.yearEnd + " (ID " + s.id + ")");
                    return opt;
                })
                .collect(Collectors.toList());
    }

    public boolean addMatchWithStats(AddMatchInput input) {
        if (input == null) {
            return false;
        }
        if (input.getHomeTeamId() == input.getAwayTeamId()) {
            return false;
        }
        Match match = new Match();
        match.seasonId = input.getSeasonId();
        match.matchDate = input.getMatchDate();
        match.stadium = MatchIdResolver.normalizeStadium(input.getStadium());
        match.homeTeamId = input.getHomeTeamId();
        match.awayTeamId = input.getAwayTeamId();
        match.homeScore = input.getHomeScore();
        match.awayScore = input.getAwayScore();
        matchDAO.save(match);

        Optional<Integer> matchId = MatchIdResolver.resolveId(matchDAO.getAll(), match);
        if (matchId.isEmpty()) {
            return false;
        }

        input.getHomeStats().setMatchId(matchId.get());
        input.getAwayStats().setMatchId(matchId.get());
        teamMatchStatsDAO.save(toEntity(input.getHomeStats()));
        teamMatchStatsDAO.save(toEntity(input.getAwayStats()));
        return true;
    }

    public Optional<MatchEditData> getMatchEditData(int matchId) {
        Optional<Match> matchOpt = matchDAO.get(matchId);
        if (matchOpt.isEmpty()) {
            return Optional.empty();
        }
        Match match = matchOpt.get();
        Optional<TeamMatchStats> homeStats = teamMatchStatsDAO.get(match.id, match.homeTeamId);
        Optional<TeamMatchStats> awayStats = teamMatchStatsDAO.get(match.id, match.awayTeamId);
        if (homeStats.isEmpty() || awayStats.isEmpty()) {
            return Optional.empty();
        }
        Optional<Team> homeTeam = teamDAO.get(match.homeTeamId);
        Optional<Team> awayTeam = teamDAO.get(match.awayTeamId);
        if (homeTeam.isEmpty() || awayTeam.isEmpty()) {
            return Optional.empty();
        }
        MatchEditData data = new MatchEditData();
        data.setMatchId(match.id);
        data.setSeasonId(match.seasonId);
        data.setMatchDate(match.matchDate);
        data.setStadium(match.stadium);
        data.setHomeTeamId(match.homeTeamId);
        data.setAwayTeamId(match.awayTeamId);
        data.setHomeScore(match.homeScore);
        data.setAwayScore(match.awayScore);
        data.setHomeTeamName(homeTeam.get().name);
        data.setAwayTeamName(awayTeam.get().name);
        data.setHomeStats(toDto(homeStats.get()));
        data.setAwayStats(toDto(awayStats.get()));
        return Optional.of(data);
    }

    public boolean updateMatchStats(int matchId, int homeScore, int awayScore, TeamMatchStatsDto homeStats, TeamMatchStatsDto awayStats) {
        if (homeStats == null || awayStats == null) {
            return false;
        }
        Optional<Match> matchOpt = matchDAO.get(matchId);
        if (matchOpt.isEmpty()) {
            return false;
        }
        Match match = matchOpt.get();
        match.homeScore = homeScore;
        match.awayScore = awayScore;
        matchDAO.update(match);
        homeStats.setMatchId(matchId);
        awayStats.setMatchId(matchId);
        teamMatchStatsDAO.update(toEntity(homeStats));
        teamMatchStatsDAO.update(toEntity(awayStats));
        return true;
    }

    public boolean deleteMatchWithStats(int matchId) {
        Optional<Match> matchOpt = matchDAO.get(matchId);
        if (matchOpt.isEmpty()) {
            return false;
        }
        Match match = matchOpt.get();
        TeamMatchStats homeStats = new TeamMatchStats();
        homeStats.matchId = matchId;
        homeStats.teamId = match.homeTeamId;
        TeamMatchStats awayStats = new TeamMatchStats();
        awayStats.matchId = matchId;
        awayStats.teamId = match.awayTeamId;
        teamMatchStatsDAO.delete(homeStats);
        teamMatchStatsDAO.delete(awayStats);
        matchDAO.delete(match);
        return true;
    }

    private TeamMatchStats toEntity(TeamMatchStatsDto dto) {
        TeamMatchStats entity = new TeamMatchStats();
        entity.matchId = dto.getMatchId();
        entity.teamId = dto.getTeamId();
        entity.possessionPercent = dto.getPossessionPercent();
        entity.shots = dto.getShots();
        entity.shotsOnTarget = dto.getShotsOnTarget();
        entity.corners = dto.getCorners();
        entity.fouls = dto.getFouls();
        entity.yellowCards = dto.getYellowCards();
        entity.redCards = dto.getRedCards();
        return entity;
    }

    private TeamMatchStatsDto toDto(TeamMatchStats entity) {
        TeamMatchStatsDto dto = new TeamMatchStatsDto();
        dto.setMatchId(entity.matchId);
        dto.setTeamId(entity.teamId);
        dto.setPossessionPercent(entity.possessionPercent);
        dto.setShots(entity.shots);
        dto.setShotsOnTarget(entity.shotsOnTarget);
        dto.setCorners(entity.corners);
        dto.setFouls(entity.fouls);
        dto.setYellowCards(entity.yellowCards);
        dto.setRedCards(entity.redCards);
        return dto;
    }
}
