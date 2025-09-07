package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class AreacategoryrqstId implements Serializable {

    private Integer idArea;
    private Integer idCtgryrqst;

    public AreacategoryrqstId() {
    }

    public AreacategoryrqstId(Integer idArea, Integer idCtgryrqst) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AreacategoryrqstId that = (AreacategoryrqstId) o;
        return Objects.equals(idArea, that.idArea) && 
               Objects.equals(idCtgryrqst, that.idCtgryrqst);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idArea, idCtgryrqst);
    }
}

