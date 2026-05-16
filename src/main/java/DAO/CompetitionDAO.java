package DAO;

import config.DbConfig;
import entities.Entities.Competition;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CompetitionDAO implements Dao<Competition> {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DbConfig.getUrl(), DbConfig.getUser(), DbConfig.getPassword());
    }

    @Override
    public Optional<Competition> get(int id) {
        String sql = "SELECT * FROM competitions WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Competition comp = new Competition();
                comp.id = rs.getInt("id");
                comp.name = rs.getString("name");
                comp.country = rs.getString("country");
                return Optional.of(comp);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public List<Competition> getAll() {
        List<Competition> list = new ArrayList<>();
        try (Connection c = getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM competitions")) {

            while (rs.next()) {
                Competition comp = new Competition();
                comp.id = rs.getInt("id");
                comp.name = rs.getString("name");
                comp.country = rs.getString("country");
                list.add(comp);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void save(Competition comp) {
        String sql = "INSERT INTO competitions (name, country) VALUES (?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, comp.name);
            ps.setString(2, comp.country);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(Competition comp) {
        String sql = "UPDATE competitions SET name=?, country=? WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, comp.name);
            ps.setString(2, comp.country);
            ps.setInt(3, comp.id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Competition comp) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM competitions WHERE id=?")) {

            ps.setInt(1, comp.id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
