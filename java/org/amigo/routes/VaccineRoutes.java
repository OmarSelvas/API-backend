package org.amigo.routes;

import io.javalin.Javalin;
import org.amigo.controller.VaccineController;

public class VaccineRoutes {
    private final VaccineController vaccineController;

    public VaccineRoutes(VaccineController vaccineController) {
        this.vaccineController = vaccineController;
    }

    public void register(Javalin app) {
        // Obtener todas las vacunas del catálogo
        app.get("/vaccines", vaccineController::getAllVaccines);

        // Obtener una vacuna específica por ID
        app.get("/vaccines/{id}", vaccineController::getVaccineById);

        // Crear nueva vacuna en el catálogo
        app.post("/vaccines", vaccineController::createVaccine);

        // Actualizar vacuna existente
        app.put("/vaccines/{id}", vaccineController::updateVaccine);

        // Eliminar vacuna del catálogo
        app.delete("/vaccines/{id}", vaccineController::deleteVaccine);
    }
}