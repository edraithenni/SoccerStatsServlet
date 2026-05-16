package DAO;

import config.DbConfig;
import entities.Entities.Player;

import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.*;

public class PlayerDAO implements Dao<Player> {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DbConfig.getUrl(), DbConfig.getUser(), DbConfig.getPassword());
    }

    @Override
    public Optional<Player> get(int id) {
        String sql = "SELECT * FROM players WHERE id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Player p = new Player();
                p.id = rs.getInt("id");
                p.firstName = rs.getString("first_name");
                p.lastName = rs.getString("last_name");
                p.birthDate = rs.getDate("birth_date") != null ?
                        rs.getDate("birth_date").toLocalDate() : null;
                p.nationality = rs.getString("nationality");
                p.position = rs.getString("position");
                return Optional.of(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public List<Player> getAll() {
        List<Player> list = new ArrayList<>();
        String sql = "SELECT * FROM players";

        try (Connection c = getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Player p = new Player();
                p.id = rs.getInt("id");
                p.firstName = rs.getString("first_name");
                p.lastName = rs.getString("last_name");
                p.birthDate = rs.getDate("birth_date") != null ?
                        rs.getDate("birth_date").toLocalDate() : null;
                p.nationality = rs.getString("nationality");
                p.position = rs.getString("position");
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void save(Player p) {
        String sql = "INSERT INTO players (first_name, last_name, birth_date, nationality, position) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.firstName);
            ps.setString(2, p.lastName);
            ps.setDate(3, p.birthDate != null ? Date.valueOf(p.birthDate) : null);
            ps.setString(4, p.nationality);
            ps.setString(5, p.position);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Player p) {
        String sql = "UPDATE players SET first_name=?, last_name=?, birth_date=?, nationality=?, position=? WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.firstName);
            ps.setString(2, p.lastName);
            ps.setDate(3, p.birthDate != null ? Date.valueOf(p.birthDate) : null);
            ps.setString(4, p.nationality);
            ps.setString(5, p.position);
            ps.setInt(6, p.id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Player p) {
        String sql = "DELETE FROM players WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, p.id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
