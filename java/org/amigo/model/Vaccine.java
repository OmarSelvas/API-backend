package org.amigo.model;


public class Vaccine {
    private Integer idVaccines;
    private String name;
    private String description;

    // Constructores
    public Vaccine() {}

    public Vaccine(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters y Setters
    public Integer getIdVaccines() {
        return idVaccines;
    }

    public void setIdVaccines(Integer idVaccines) {
        this.idVaccines = idVaccines;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}