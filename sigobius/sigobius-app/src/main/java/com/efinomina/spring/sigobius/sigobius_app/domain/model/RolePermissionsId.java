package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class RolePermissionsId implements Serializable {

    private Integer idRol;
    private Integer idPermission;

    public RolePermissionsId() {
    }

    public RolePermissionsId(Integer idRol, Integer idPermission) {
        this.idRol = idRol;
        this.idPermission = idPermission;
    }

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }

    public Integer getIdPermission() {
        return idPermission;
    }

    public void setIdPermission(Integer idPermission) {
        this.idPermission = idPermission;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RolePermissionsId that = (RolePermissionsId) o;
        return Objects.equals(idRol, that.idRol) && 
               Objects.equals(idPermission, that.idPermission);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idRol, idPermission);
    }
}
