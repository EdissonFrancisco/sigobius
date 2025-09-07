package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "typerqst")
public class Typerqst {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_typerqst", nullable = false, length = 10)
    private Integer idTyperqst;

    @Column(name = "id_ctgryrqst", nullable = false, length = 10)
    private Integer idCtgryrqst;

    @Column(name = "name_typerqst", nullable = false, length = 500)
    private String nameTyperqst;


    public Integer getIdTyperqst() {
        return idTyperqst;
    }

    public void setIdTyperqst(Integer idTyperqst) {
        this.idTyperqst = idTyperqst;
    }

    public Integer getIdCtgryrqst() {
        return idCtgryrqst;
    }

    public void setIdCtgryrqst(Integer idCtgryrqst) {
        this.idCtgryrqst = idCtgryrqst;
    }

    public String getNameTyperqst() {
        return nameTyperqst;
    }

    public void setNameTyperqst(String nameTyperqst) {
        this.nameTyperqst = nameTyperqst;
    }
}
