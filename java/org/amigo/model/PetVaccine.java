package org.amigo.model;

import java.sql.Date;

public class PetVaccine {
    private Integer idPetVaccines;
    private Integer idPet;
    private Integer idVaccines;
    private Date dateApplied;

    // Constructores
    public PetVaccine() {}

    public PetVaccine(Integer idPet, Integer idVaccines, Date dateApplied) {
        this.idPet = idPet;
        this.idVaccines = idVaccines;
        this.dateApplied = dateApplied;
    }

    // Getters y Setters
    public Integer getIdPetVaccines() {
        return idPetVaccines;
    }

    public void setIdPetVaccines(Integer idPetVaccines) {
        this.idPetVaccines = idPetVaccines;
    }

    public Integer getIdPet() {
        return idPet;
    }

    public void setIdPet(Integer idPet) {
        this.idPet = idPet;
    }

    public Integer getIdVaccines() {
        return idVaccines;
    }

    public void setIdVaccines(Integer idVaccines) {
        this.idVaccines = idVaccines;
    }

    public Date getDateApplied() {
        return dateApplied;
    }

    public void setDateApplied(Date dateApplied) {
        this.dateApplied = dateApplied;
    }
}