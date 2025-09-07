package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "petitioner_tm")
public class PetitionerTm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_petitioner", nullable = false, length = 10)
    private Integer idPetitioner;

    @Column(name = "id_executingunit", nullable = false, length = 10)
    private Integer idExecutingunit;

    @Column(name = "id_officeunitserver", nullable = false, length = 10)
    private Integer idOfficeunitserver;

    @Column(name = "dni_petitioner", nullable = false, length = 19)
    private Long dniPetitioner;

    @Column(name = "name_petitioner", nullable = false, length = 500)
    private String namePetitioner;

    @Column(name = "lastname_petitioner", nullable = false, length = 500)
    private String lastnamePetitioner;

    @Column(name = "estado", length = 10)
    private Integer estado;


    public Integer getIdPetitioner() {
        return idPetitioner;
    }

    public void setIdPetitioner(Integer idPetitioner) {
        this.idPetitioner = idPetitioner;
    }

    public Integer getIdExecutingunit() {
        return idExecutingunit;
    }

    public void setIdExecutingunit(Integer idExecutingunit) {
        this.idExecutingunit = idExecutingunit;
    }

    public Integer getIdOfficeunitserver() {
        return idOfficeunitserver;
    }

    public void setIdOfficeunitserver(Integer idOfficeunitserver) {
        this.idOfficeunitserver = idOfficeunitserver;
    }

    public Long getDniPetitioner() {
        return dniPetitioner;
    }

    public void setDniPetitioner(Long dniPetitioner) {
        this.dniPetitioner = dniPetitioner;
    }

    public String getNamePetitioner() {
        return namePetitioner;
    }

    public void setNamePetitioner(String namePetitioner) {
        this.namePetitioner = namePetitioner;
    }

    public String getLastnamePetitioner() {
        return lastnamePetitioner;
    }

    public void setLastnamePetitioner(String lastnamePetitioner) {
        this.lastnamePetitioner = lastnamePetitioner;
    }

    public Integer getEstado() {
        return estado;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }
}
