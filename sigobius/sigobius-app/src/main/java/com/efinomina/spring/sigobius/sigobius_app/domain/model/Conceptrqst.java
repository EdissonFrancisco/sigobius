package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "conceptrqst")
public class Conceptrqst {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_concptrqst", nullable = false, length = 10)
    private Integer idConcptrqst;

    @Column(name = "id_typerqst", nullable = false, length = 10)
    private Integer idTyperqst;

    @Column(name = "name_conceprqst", nullable = false, length = 500)
    private String nameConceprqst;


    public Integer getIdConcptrqst() {
        return idConcptrqst;
    }

    public void setIdConcptrqst(Integer idConcptrqst) {
        this.idConcptrqst = idConcptrqst;
    }

    public Integer getIdTyperqst() {
        return idTyperqst;
    }

    public void setIdTyperqst(Integer idTyperqst) {
        this.idTyperqst = idTyperqst;
    }

    public String getNameConceprqst() {
        return nameConceprqst;
    }

    public void setNameConceprqst(String nameConceprqst) {
        this.nameConceprqst = nameConceprqst;
    }
}
