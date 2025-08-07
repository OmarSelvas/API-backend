package org.amigo.service;

import org.amigo.model.Vaccine;
import org.amigo.repository.VaccineRepository;

import java.sql.SQLException;
import java.util.List;

public class VaccineService {
    private final VaccineRepository repository;

    public VaccineService() {
        this.repository = new VaccineRepository();
    }

    public VaccineService(VaccineRepository repository) {
        this.repository = repository;
    }

    public List<Vaccine> getAllVaccines() throws SQLException {
        return repository.findAll();
    }

    public Vaccine getVaccineById(int id) throws SQLException {
        return repository.findById(id);
    }

    public void createVaccine(Vaccine vaccine) throws SQLException {
        if (vaccine.getName() == null || vaccine.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la vacuna es obligatorio");
        }
        if (vaccine.getDescription() == null || vaccine.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción de la vacuna es obligatoria");
        }
        repository.save(vaccine);
    }

    public boolean updateVaccine(Vaccine vaccine) throws SQLException {
        if (vaccine.getIdVaccines() == null) {
            throw new IllegalArgumentException("ID de vacuna es obligatorio para actualizar");
        }
        if (vaccine.getName() == null || vaccine.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la vacuna es obligatorio");
        }
        if (vaccine.getDescription() == null || vaccine.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción de la vacuna es obligatoria");
        }
        return repository.update(vaccine);
    }

    public boolean deleteVaccine(int id) throws SQLException {
        return repository.delete(id);
    }
}