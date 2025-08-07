package org.amigo.controller;

import com.google.gson.Gson;
import io.javalin.http.Context;
import org.amigo.model.PetVaccine;
import org.amigo.service.PetVaccineService;

import java.sql.SQLException;

public class PetVaccineController {
    private static final Gson gson = new Gson();
    private final PetVaccineService service;

    public PetVaccineController() {
        this.service = new PetVaccineService();
    }

    public PetVaccineController(PetVaccineService service) {
        this.service = service;
    }

    public void getAllPetVaccines(Context ctx) {
        try {
            ctx.json(service.getAllPetVaccines());
        } catch (SQLException e) {
            ctx.status(500).result("Error recuperando registros de vacunas: " + e.getMessage());
        }
    }

    public void getPetVaccinesByPetId(Context ctx) {
        try {
            int petId = Integer.parseInt(ctx.pathParam("petId"));
            ctx.json(service.getPetVaccinesByPetId(petId));
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID de mascota inválido");
        } catch (SQLException e) {
            ctx.status(500).result("Error recuperando vacunas de la mascota: " + e.getMessage());
        }
    }

    public void getVaccinesByPetId(Context ctx) {
        try {
            int petId = Integer.parseInt(ctx.pathParam("petId"));
            ctx.json(service.getVaccinesByPetId(petId));
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID de mascota inválido");
        } catch (SQLException e) {
            ctx.status(500).result("Error recuperando vacunas de la mascota: " + e.getMessage());
        }
    }

    public void applyVaccineToPet(Context ctx) {
        try {
            PetVaccine petVaccine = gson.fromJson(ctx.body(), PetVaccine.class);
            service.applyVaccineToPet(petVaccine);
            ctx.status(201).result("Vacuna aplicada correctamente");
        } catch (IllegalArgumentException e) {
            ctx.status(400).result("Error de validación: " + e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error en la base de datos: " + e.getMessage());
        }
    }

    public void deletePetVaccine(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean deleted = service.deletePetVaccine(id);
            if (deleted) {
                ctx.status(200).result("Registro de vacuna eliminado exitosamente");
            } else {
                ctx.status(404).result("Registro de vacuna no encontrado");
            }
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID inválido");
        } catch (SQLException e) {
            ctx.status(500).result("Error en la base de datos: " + e.getMessage());
        }
    }
}