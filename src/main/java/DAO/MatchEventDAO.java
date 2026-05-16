package DAO;

import config.DbConfig;
import entities.Entities.MatchEvent;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MatchEventDAO implements Dao<MatchEvent> {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DbConfig.getUrl(), DbConfig.getUser(), DbConfig.getPassword());
    }

    @Override
    public Optional<MatchEvent> get(int id) {
        String sql = "SELECT * FROM match_events WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                MatchEvent me = new MatchEvent();
                me.id = rs.getInt("id");
                me.matchId = rs.getInt("match_id");
                me.teamId = rs.getInt("team_id");
                me.playerId = rs.getInt("player_id");
                me.eventType = rs.getString("event_type");
                me.minute = rs.getInt("minute");
                return Optional.of(me);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public List<MatchEvent> getAll() {
        List<MatchEvent> list = new ArrayList<>();
        try (Connection c = getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM match_events")) {

            while (rs.next()) {
                MatchEvent me = new MatchEvent();
                me.id = rs.getInt("id");
                me.matchId = rs.getInt("match_id");
                me.teamId = rs.getInt("team_id");
                me.playerId = rs.getInt("player_id");
                me.eventType = rs.getString("event_type");
                me.minute = rs.getInt("minute");
                list.add(me);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void save(MatchEvent me) {
        String sql = "INSERT INTO match_events (match_id, team_id, player_id, event_type, minute) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, me.matchId);
            ps.setInt(2, me.teamId);
            ps.setInt(3, me.playerId);
            ps.setString(4, me.eventType);
            ps.setInt(5, me.minute);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(MatchEvent me) {
        String sql = "UPDATE match_events SET match_id=?, team_id=?, player_id=?, event_type=?, minute=? WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, me.matchId);
            ps.setInt(2, me.teamId);
            ps.setInt(3, me.playerId);
            ps.setString(4, me.eventType);
            ps.setInt(5, me.minute);
            ps.setInt(6, me.id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(MatchEvent me) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM match_events WHERE id=?")) {

            ps.setInt(1, me.id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
