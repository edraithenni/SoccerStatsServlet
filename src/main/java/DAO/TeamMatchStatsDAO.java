package DAO;

import DTO.TeamMatchStatsView;
import config.DbConfig;
import entities.Entities.TeamMatchStats;

import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TeamMatchStatsDAO implements Dao<TeamMatchStats> {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DbConfig.getUrl(), DbConfig.getUser(), DbConfig.getPassword());
    }

    @Override
    public Optional<TeamMatchStats> get(int id) {
        throw new UnsupportedOperationException("Use get(matchId, teamId)");
    }

    @Override
    public Optional<TeamMatchStats> get(int matchId, int teamId) {
        String sql = "SELECT * FROM team_match_stats WHERE match_id=? AND team_id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, matchId);
            ps.setInt(2, teamId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                TeamMatchStats tms = new TeamMatchStats();
                tms.matchId = rs.getInt("match_id");
                tms.teamId = rs.getInt("team_id");
                tms.possessionPercent = rs.getBigDecimal("possession_percent");
                tms.shots = rs.getInt("shots");
                tms.shotsOnTarget = rs.getInt("shots_on_target");
                tms.corners = rs.getInt("corners");
                tms.fouls = rs.getInt("fouls");
                tms.yellowCards = rs.getInt("yellow_cards");
                tms.redCards = rs.getInt("red_cards");
                return Optional.of(tms);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public List<TeamMatchStats> getAll() {
        List<TeamMatchStats> list = new ArrayList<>();
        try (Connection c = getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM team_match_stats")) {

            while (rs.next()) {
                TeamMatchStats tms = new TeamMatchStats();
                tms.matchId = rs.getInt("match_id");
                tms.teamId = rs.getInt("team_id");
                tms.possessionPercent = rs.getBigDecimal("possession_percent");
                tms.shots = rs.getInt("shots");
                tms.shotsOnTarget = rs.getInt("shots_on_target");
                tms.corners = rs.getInt("corners");
                tms.fouls = rs.getInt("fouls");
                tms.yellowCards = rs.getInt("yellow_cards");
                tms.redCards = rs.getInt("red_cards");
                list.add(tms);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    //util for lab1
    public List<TeamMatchStatsView> getByTeamAndPeriod(int teamId, LocalDate start, LocalDate end) {
        List<TeamMatchStatsView> list = new ArrayList<>();
        String sql = "SELECT tms.*, " +
                "m.season_id, m.match_date, m.stadium, m.home_team_id, m.away_team_id, m.home_score, m.away_score, " +
                "s.year_start, s.year_end, c.name AS competition_name, " +
                "th.name AS home_team_name, ta.name AS away_team_name " +
                "FROM team_match_stats tms " +
                "JOIN matches m ON m.id = tms.match_id " +
                "JOIN seasons s ON s.id = m.season_id " +
                "JOIN competitions c ON c.id = s.competition_id " +
                "JOIN teams th ON th.id = m.home_team_id " +
                "JOIN teams ta ON ta.id = m.away_team_id " +
                "WHERE tms.team_id=? AND m.match_date BETWEEN ? AND ? " +
                "ORDER BY m.match_date";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, teamId);
            ps.setDate(2, Date.valueOf(start));
            ps.setDate(3, Date.valueOf(end));
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                TeamMatchStatsView view = new TeamMatchStatsView();
                view.setMatchId(rs.getInt("match_id"));
                view.setSeasonId(rs.getInt("season_id"));
                view.setMatchDate(rs.getDate("match_date") != null ?
                        rs.getDate("match_date").toLocalDate() : null);
                view.setStadium(rs.getString("stadium"));
                view.setHomeTeamId(rs.getInt("home_team_id"));
                view.setAwayTeamId(rs.getInt("away_team_id"));
                view.setHomeScore(rs.getInt("home_score"));
                view.setAwayScore(rs.getInt("away_score"));

                view.setTeamId(rs.getInt("team_id"));
                view.setCompetitionName(rs.getString("competition_name"));
                view.setSeasonYearStart(rs.getInt("year_start"));
                view.setSeasonYearEnd(rs.getInt("year_end"));
                view.setPossessionPercent(rs.getBigDecimal("possession_percent"));
                view.setShots(rs.getInt("shots"));
                view.setShotsOnTarget(rs.getInt("shots_on_target"));
                view.setCorners(rs.getInt("corners"));
                view.setFouls(rs.getInt("fouls"));
                view.setYellowCards(rs.getInt("yellow_cards"));
                view.setRedCards(rs.getInt("red_cards"));

                if (view.getTeamId() == view.getHomeTeamId()) {
                    view.setTeamName(rs.getString("home_team_name"));
                    view.setOpponentName(rs.getString("away_team_name"));
                    view.setWin(view.getHomeScore() > view.getAwayScore());
                } else if (view.getTeamId() == view.getAwayTeamId()) {
                    view.setTeamName(rs.getString("away_team_name"));
                    view.setOpponentName(rs.getString("home_team_name"));
                    view.setWin(view.getAwayScore() > view.getHomeScore());
                } else {
                    view.setTeamName(null);
                    view.setOpponentName(null);
                    view.setWin(false);
                }

                list.add(view);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void save(TeamMatchStats tms) {
        String sql = "INSERT INTO team_match_stats (match_id, team_id, possession_percent, shots, shots_on_target, corners, fouls, yellow_cards, red_cards) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, tms.matchId);
            ps.setInt(2, tms.teamId);
            ps.setBigDecimal(3, tms.possessionPercent);
            ps.setInt(4, tms.shots);
            ps.setInt(5, tms.shotsOnTarget);
            ps.setInt(6, tms.corners);
            ps.setInt(7, tms.fouls);
            ps.setInt(8, tms.yellowCards);
            ps.setInt(9, tms.redCards);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(TeamMatchStats tms) {
        String sql = "UPDATE team_match_stats SET possession_percent=?, shots=?, shots_on_target=?, corners=?, fouls=?, yellow_cards=?, red_cards=? WHERE match_id=? AND team_id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBigDecimal(1, tms.possessionPercent);
            ps.setInt(2, tms.shots);
            ps.setInt(3, tms.shotsOnTarget);
            ps.setInt(4, tms.corners);
            ps.setInt(5, tms.fouls);
            ps.setInt(6, tms.yellowCards);
            ps.setInt(7, tms.redCards);
            ps.setInt(8, tms.matchId);
            ps.setInt(9, tms.teamId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(TeamMatchStats tms) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM team_match_stats WHERE match_id=? AND team_id=?")) {

            ps.setInt(1, tms.matchId);
            ps.setInt(2, tms.teamId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
