package DAO;

import config.DbConfig;
import entities.Entities.Match;

import java.sql.*;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MatchDAO implements Dao<Match> {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DbConfig.getUrl(), DbConfig.getUser(), DbConfig.getPassword());
    }

    @Override
    public Optional<Match> get(int id) {
        String sql = "SELECT * FROM matches WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Match m = new Match();
                m.id = rs.getInt("id");
                m.seasonId = rs.getInt("season_id");
                m.matchDate = rs.getDate("match_date") != null ?
                        rs.getDate("match_date").toLocalDate() : null;
                m.stadium = rs.getString("stadium");
                m.homeTeamId = rs.getInt("home_team_id");
                m.awayTeamId = rs.getInt("away_team_id");
                m.homeScore = rs.getInt("home_score");
                m.awayScore = rs.getInt("away_score");
                return Optional.of(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public List<Match> getAll() {
        List<Match> list = new ArrayList<>();
        try (Connection c = getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM matches")) {

            while (rs.next()) {
                Match m = new Match();
                m.id = rs.getInt("id");
                m.seasonId = rs.getInt("season_id");
                m.matchDate = rs.getDate("match_date") != null ?
                        rs.getDate("match_date").toLocalDate() : null;
                m.stadium = rs.getString("stadium");
                m.homeTeamId = rs.getInt("home_team_id");
                m.awayTeamId = rs.getInt("away_team_id");
                m.homeScore = rs.getInt("home_score");
                m.awayScore = rs.getInt("away_score");
                list.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void save(Match m) {
        String sql = "INSERT INTO matches (season_id, match_date, stadium, home_team_id, away_team_id, home_score, away_score) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, m.seasonId);
            ps.setDate(2, m.matchDate != null ? Date.valueOf(m.matchDate) : null);
            ps.setString(3, m.stadium);
            ps.setInt(4, m.homeTeamId);
            ps.setInt(5, m.awayTeamId);
            ps.setInt(6, m.homeScore);
            ps.setInt(7, m.awayScore);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(Match m) {
        String sql = "UPDATE matches SET season_id=?, match_date=?, stadium=?, home_team_id=?, away_team_id=?, home_score=?, away_score=? WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, m.seasonId);
            ps.setDate(2, m.matchDate != null ? Date.valueOf(m.matchDate) : null);
            ps.setString(3, m.stadium);
            ps.setInt(4, m.homeTeamId);
            ps.setInt(5, m.awayTeamId);
            ps.setInt(6, m.homeScore);
            ps.setInt(7, m.awayScore);
            ps.setInt(8, m.id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Match m) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM matches WHERE id=?")) {

            ps.setInt(1, m.id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
