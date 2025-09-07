package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class TyperolId implements Serializable {

    private Integer idRol;
    private Integer idUser;

    public TyperolId() {
    }

    public TyperolId(Integer idRol, Integer idUser) {
        this.idRol = idRol;
        this.idUser = idUser;
    }

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TyperolId that = (TyperolId) o;
        return Objects.equals(idRol, that.idRol) && 
               Objects.equals(idUser, that.idUser);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idRol, idUser);
    }
}
