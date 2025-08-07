package org.amigo.repository;

import org.amigo.config.Database;
import org.amigo.model.Vaccine;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VaccineRepository {

    public List<Vaccine> findAll() throws SQLException {
        List<Vaccine> vaccines = new ArrayList<>();
        String sql = "SELECT * FROM vaccines";

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Vaccine vaccine = new Vaccine();
                vaccine.setIdVaccines(rs.getInt("idVaccines"));
                vaccine.setName(rs.getString("name"));
                vaccine.setDescription(rs.getString("description"));
                vaccines.add(vaccine);
            }
        }
        return vaccines;
    }

    public Vaccine findById(int id) throws SQLException {
        Vaccine vaccine = null;
        String sql = "SELECT * FROM vaccines WHERE idVaccines = ?";

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    vaccine = new Vaccine();
                    vaccine.setIdVaccines(rs.getInt("idVaccines"));
                    vaccine.setName(rs.getString("name"));
                    vaccine.setDescription(rs.getString("description"));
                }
            }
        }
        return vaccine;
    }

    public void save(Vaccine vaccine) throws SQLException {
        String sql = "INSERT INTO vaccines (name, description) VALUES (?, ?)";

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, vaccine.getName());
            stmt.setString(2, vaccine.getDescription());
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    vaccine.setIdVaccines(generatedKeys.getInt(1));
                }
            }
        }
    }

    public boolean update(Vaccine vaccine) throws SQLException {
        String sql = "UPDATE vaccines SET name = ?, description = ? WHERE idVaccines = ?";

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, vaccine.getName());
            stmt.setString(2, vaccine.getDescription());
            stmt.setInt(3, vaccine.getIdVaccines());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM vaccines WHERE idVaccines = ?";

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}