package DAO;

import config.DbConfig;
import entities.Entities.PlayerMatchStats;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PlayerMatchStatsDAO implements Dao<PlayerMatchStats> {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DbConfig.getUrl(), DbConfig.getUser(), DbConfig.getPassword());
    }

    @Override
    public Optional<PlayerMatchStats> get(int id) {
        throw new UnsupportedOperationException("Use get(matchId, playerId)");
    }

    @Override
    public Optional<PlayerMatchStats> get(int matchId, int playerId) {
        String sql = "SELECT * FROM player_match_stats WHERE match_id=? AND player_id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, matchId);
            ps.setInt(2, playerId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                PlayerMatchStats pms = new PlayerMatchStats();
                pms.matchId = rs.getInt("match_id");
                pms.playerId = rs.getInt("player_id");
                pms.minutesPlayed = rs.getInt("minutes_played");
                pms.goals = rs.getInt("goals");
                pms.assists = rs.getInt("assists");
                pms.yellowCards = rs.getInt("yellow_cards");
                pms.redCards = rs.getInt("red_cards");
                return Optional.of(pms);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public List<PlayerMatchStats> getAll() {
        List<PlayerMatchStats> list = new ArrayList<>();
        try (Connection c = getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM player_match_stats")) {

            while (rs.next()) {
                PlayerMatchStats pms = new PlayerMatchStats();
                pms.matchId = rs.getInt("match_id");
                pms.playerId = rs.getInt("player_id");
                pms.minutesPlayed = rs.getInt("minutes_played");
                pms.goals = rs.getInt("goals");
                pms.assists = rs.getInt("assists");
                pms.yellowCards = rs.getInt("yellow_cards");
                pms.redCards = rs.getInt("red_cards");
                list.add(pms);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void save(PlayerMatchStats pms) {
        String sql = "INSERT INTO player_match_stats (match_id, player_id, minutes_played, goals, assists, yellow_cards, red_cards) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, pms.matchId);
            ps.setInt(2, pms.playerId);
            ps.setInt(3, pms.minutesPlayed);
            ps.setInt(4, pms.goals);
            ps.setInt(5, pms.assists);
            ps.setInt(6, pms.yellowCards);
            ps.setInt(7, pms.redCards);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(PlayerMatchStats pms) {
        String sql = "UPDATE player_match_stats SET minutes_played=?, goals=?, assists=?, yellow_cards=?, red_cards=? WHERE match_id=? AND player_id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, pms.minutesPlayed);
            ps.setInt(2, pms.goals);
            ps.setInt(3, pms.assists);
            ps.setInt(4, pms.yellowCards);
            ps.setInt(5, pms.redCards);
            ps.setInt(6, pms.matchId);
            ps.setInt(7, pms.playerId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(PlayerMatchStats pms) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM player_match_stats WHERE match_id=? AND player_id=?")) {

            ps.setInt(1, pms.matchId);
            ps.setInt(2, pms.playerId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
