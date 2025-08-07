package org.amigo.controller;

import com.google.gson.Gson;
import io.javalin.http.Context;
import org.amigo.model.Vaccine;
import org.amigo.service.VaccineService;

import java.sql.SQLException;

public class VaccineController {
    private static final Gson gson = new Gson();
    private final VaccineService service;

    public VaccineController() {
        this.service = new VaccineService();
    }

    public VaccineController(VaccineService service) {
        this.service = service;
    }

    public void getAllVaccines(Context ctx) {
        try {
            ctx.json(service.getAllVaccines());
        } catch (SQLException e) {
            ctx.status(500).result("Error recuperando vacunas: " + e.getMessage());
        }
    }

    public void getVaccineById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Vaccine vaccine = service.getVaccineById(id);
            if (vaccine != null) {
                ctx.json(vaccine);
            } else {
                ctx.status(404).result("Vacuna no encontrada");
            }
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID de vacuna inválido");
        } catch (SQLException e) {
            ctx.status(500).result("Error recuperando vacuna: " + e.getMessage());
        }
    }

    public void createVaccine(Context ctx) {
        try {
            Vaccine vaccine = gson.fromJson(ctx.body(), Vaccine.class);
            service.createVaccine(vaccine);
            ctx.status(201).result("Vacuna creada correctamente");
        } catch (IllegalArgumentException e) {
            ctx.status(400).result("Error de validación: " + e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error en la base de datos: " + e.getMessage());
        }
    }

    public void updateVaccine(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Vaccine vaccine = gson.fromJson(ctx.body(), Vaccine.class);
            vaccine.setIdVaccines(id);

            boolean updated = service.updateVaccine(vaccine);
            if (updated) {
                ctx.status(200).result("Vacuna actualizada correctamente");
            } else {
                ctx.status(404).result("Vacuna no encontrada");
            }
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID de vacuna inválido");
        } catch (IllegalArgumentException e) {
            ctx.status(400).result("Error de validación: " + e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error en la base de datos: " + e.getMessage());
        }
    }

    public void deleteVaccine(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean deleted = service.deleteVaccine(id);
            if (deleted) {
                ctx.status(200).result("Vacuna eliminada exitosamente");
            } else {
                ctx.status(404).result("Vacuna no encontrada");
            }
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID de vacuna inválido");
        } catch (SQLException e) {
            ctx.status(500).result("Error en la base de datos: " + e.getMessage());
        }
    }
}