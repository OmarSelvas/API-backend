package org.amigo.repository;

import org.amigo.config.Database;
import org.amigo.model.PetVaccine;
import org.amigo.model.Vaccine;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PetVaccineRepository {

    public List<PetVaccine> findAll() throws SQLException {
        List<PetVaccine> petVaccines = new ArrayList<>();
        String sql = "SELECT * FROM pet_vaccines";

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                PetVaccine petVaccine = new PetVaccine();
                petVaccine.setIdPetVaccines(rs.getInt("idPetVaccines"));
                petVaccine.setIdPet(rs.getInt("idPet"));
                petVaccine.setIdVaccines(rs.getInt("idVaccines"));
                petVaccine.setDateApplied(rs.getDate("dateApplied"));
                petVaccines.add(petVaccine);
            }
        }
        return petVaccines;
    }

    public List<PetVaccine> findByPetId(int petId) throws SQLException {
        List<PetVaccine> petVaccines = new ArrayList<>();
        String sql = "SELECT * FROM pet_vaccines WHERE idPet = ?";

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, petId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    PetVaccine petVaccine = new PetVaccine();
                    petVaccine.setIdPetVaccines(rs.getInt("idPetVaccines"));
                    petVaccine.setIdPet(rs.getInt("idPet"));
                    petVaccine.setIdVaccines(rs.getInt("idVaccines"));
                    petVaccine.setDateApplied(rs.getDate("dateApplied"));
                    petVaccines.add(petVaccine);
                }
            }
        }
        return petVaccines;
    }

    public List<Vaccine> getVaccinesByPetId(int petId) throws SQLException {
        List<Vaccine> vaccines = new ArrayList<>();
        String sql = """
            SELECT v.idVaccines, v.name, v.description, pv.dateApplied
            FROM vaccines v 
            JOIN pet_vaccines pv ON v.idVaccines = pv.idVaccines 
            WHERE pv.idPet = ?
            ORDER BY pv.dateApplied DESC
            """;

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, petId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Vaccine vaccine = new Vaccine();
                    vaccine.setIdVaccines(rs.getInt("idVaccines"));
                    vaccine.setName(rs.getString("name"));
                    vaccine.setDescription(rs.getString("description"));
                    vaccines.add(vaccine);
                }
            }
        }
        return vaccines;
    }

    public void save(PetVaccine petVaccine) throws SQLException {
        String sql = "INSERT INTO pet_vaccines (idPet, idVaccines, dateApplied) VALUES (?, ?, ?)";

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, petVaccine.getIdPet());
            stmt.setInt(2, petVaccine.getIdVaccines());
            stmt.setDate(3, petVaccine.getDateApplied());
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    petVaccine.setIdPetVaccines(generatedKeys.getInt(1));
                }
            }
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM pet_vaccines WHERE idPetVaccines = ?";

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean exists(int petId, int vaccineId, Date dateApplied) throws SQLException {
        String sql = "SELECT COUNT(*) FROM pet_vaccines WHERE idPet = ? AND idVaccines = ? AND dateApplied = ?";

        try (Connection conn = Database.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, petId);
            stmt.setInt(2, vaccineId);
            stmt.setDate(3, dateApplied);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
}