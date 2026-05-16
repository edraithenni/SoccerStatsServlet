package DAO;

import config.DbConfig;
import entities.Entities.Season;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SeasonDAO implements Dao<Season> {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DbConfig.getUrl(), DbConfig.getUser(), DbConfig.getPassword());
    }

    @Override
    public Optional<Season> get(int id) {
        String sql = "SELECT * FROM seasons WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Season s = new Season();
                s.id = rs.getInt("id");
                s.competitionId = rs.getInt("competition_id");
                s.yearStart = rs.getInt("year_start");
                s.yearEnd = rs.getInt("year_end");
                return Optional.of(s);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public List<Season> getAll() {
        List<Season> list = new ArrayList<>();
        try (Connection c = getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM seasons")) {

            while (rs.next()) {
                Season s = new Season();
                s.id = rs.getInt("id");
                s.competitionId = rs.getInt("competition_id");
                s.yearStart = rs.getInt("year_start");
                s.yearEnd = rs.getInt("year_end");
                list.add(s);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void save(Season s) {
        String sql = "INSERT INTO seasons (competition_id, year_start, year_end) VALUES (?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, s.competitionId);
            ps.setInt(2, s.yearStart);
            ps.setInt(3, s.yearEnd);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(Season s) {
        String sql = "UPDATE seasons SET competition_id=?, year_start=?, year_end=? WHERE id=?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, s.competitionId);
            ps.setInt(2, s.yearStart);
            ps.setInt(3, s.yearEnd);
            ps.setInt(4, s.id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Season s) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM seasons WHERE id=?")) {

            ps.setInt(1, s.id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
