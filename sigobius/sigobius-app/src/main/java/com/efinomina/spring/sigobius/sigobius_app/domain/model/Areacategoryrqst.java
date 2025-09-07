package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "areacategoryrqst")
@IdClass(AreacategoryrqstId.class)
public class Areacategoryrqst implements Serializable {

    @Id
    @Column(name = "id_area", nullable = false, length = 10)
    private Integer idArea;
    
    @Id
    @Column(name = "id_ctgryrqst", nullable = false, length = 10)
    private Integer idCtgryrqst;

    public Areacategoryrqst() {
    }

    public Areacategoryrqst(Integer idArea, Integer idCtgryrqst) {
        this.idArea = idArea;
        this.idCtgryrqst = idCtgryrqst;
    }

    public Integer getIdArea() {
        return idArea;
    }

    public void setIdArea(Integer idArea) {
        this.idArea = idArea;
    }

    public Integer getIdCtgryrqst() {
        return idCtgryrqst;
    }

    public void setIdCtgryrqst(Integer idCtgryrqst) {
        this.idCtgryrqst = idCtgryrqst;
    }
}
