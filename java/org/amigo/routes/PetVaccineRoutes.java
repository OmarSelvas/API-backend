package org.amigo.routes;

import io.javalin.Javalin;
import org.amigo.controller.PetVaccineController;

public class PetVaccineRoutes {
    private final PetVaccineController petVaccineController;

    public PetVaccineRoutes(PetVaccineController petVaccineController) {
        this.petVaccineController = petVaccineController;
    }

    public void register(Javalin app) {
        // Obtener todos los registros de vacunas aplicadas
        app.get("/pet-vaccines", petVaccineController::getAllPetVaccines);

        // Obtener registros de vacunas de una mascota específica
        app.get("/pets/{petId}/vaccines", petVaccineController::getPetVaccinesByPetId);

        // Obtener solo las vacunas (sin fechas) de una mascota específica
        app.get("/pets/{petId}/vaccine-list", petVaccineController::getVaccinesByPetId);

        // Aplicar una vacuna a una mascota
        app.post("/pet-vaccines", petVaccineController::applyVaccineToPet);

        // Eliminar registro de vacuna aplicada
        app.delete("/pet-vaccines/{id}", petVaccineController::deletePetVaccine);
    }
}