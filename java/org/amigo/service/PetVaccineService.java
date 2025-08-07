package org.amigo.service;

import org.amigo.model.PetVaccine;
import org.amigo.model.Vaccine;
import org.amigo.repository.PetVaccineRepository;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class PetVaccineService {
    private final PetVaccineRepository repository;

    public PetVaccineService() {
        this.repository = new PetVaccineRepository();
    }

    public PetVaccineService(PetVaccineRepository repository) {
        this.repository = repository;
    }

    public List<PetVaccine> getAllPetVaccines() throws SQLException {
        return repository.findAll();
    }

    public List<PetVaccine> getPetVaccinesByPetId(int petId) throws SQLException {
        return repository.findByPetId(petId);
    }

    public List<Vaccine> getVaccinesByPetId(int petId) throws SQLException {
        return repository.getVaccinesByPetId(petId);
    }

    public void applyVaccineToPet(PetVaccine petVaccine) throws SQLException {
        if (petVaccine.getIdPet() == null) {
            throw new IllegalArgumentException("ID de mascota es obligatorio");
        }
        if (petVaccine.getIdVaccines() == null) {
            throw new IllegalArgumentException("ID de vacuna es obligatorio");
        }
        if (petVaccine.getDateApplied() == null) {
            throw new IllegalArgumentException("Fecha de aplicación es obligatoria");
        }

        // Verificar si ya existe la misma vacuna aplicada en la misma fecha
        if (repository.exists(petVaccine.getIdPet(), petVaccine.getIdVaccines(), petVaccine.getDateApplied())) {
            throw new IllegalArgumentException("Esta vacuna ya fue aplicada a esta mascota en la fecha especificada");
        }

        repository.save(petVaccine);
    }

    public boolean deletePetVaccine(int id) throws SQLException {
        return repository.delete(id);
    }
}