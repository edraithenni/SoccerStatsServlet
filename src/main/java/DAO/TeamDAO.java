package DAO;

import config.DbConfig;
import entities.Entities.Team;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TeamDAO implements Dao<Team> {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DbConfig.getUrl(), DbConfig.getUser(), DbConfig.getPassword());
    }

    //util for lab1
    public Optional<Integer> getIdByName(String name) {
        String sql = "SELECT id FROM teams WHERE name=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(rs.getInt("id"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public Optional<Team> get(int id) {
        String sql = "SELECT * FROM teams WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Team t = new Team();
                t.id = rs.getInt("id");
                t.name = rs.getString("name");
                t.city = rs.getString("city");
                t.foundedYear = rs.getInt("founded_year");
                return Optional.of(t);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public List<Team> getAll() {
        List<Team> list = new ArrayList<>();
        try (Connection c = getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM teams")) {

            while (rs.next()) {
                Team t = new Team();
                t.id = rs.getInt("id");
                t.name = rs.getString("name");
                t.city = rs.getString("city");
                t.foundedYear = rs.getInt("founded_year");
                list.add(t);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void save(Team t) {
        String sql = "INSERT INTO teams (name, city, founded_year) VALUES (?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, t.name);
            ps.setString(2, t.city);
            ps.setInt(3, t.foundedYear);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(Team t) {
        String sql = "UPDATE teams SET name=?, city=?, founded_year=? WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, t.name);
            ps.setString(2, t.city);
            ps.setInt(3, t.foundedYear);
            ps.setInt(4, t.id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Team t) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM teams WHERE id=?")) {

            ps.setInt(1, t.id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
