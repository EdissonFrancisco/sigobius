package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "role_permissions")
@IdClass(RolePermissionsId.class)
public class RolePermissions implements Serializable {

    @Id
    @Column(name = "id_rol", nullable = false, length = 10)
    private Integer idRol;

    @Id
    @Column(name = "id_permission", nullable = false, length = 10)
    private Integer idPermission;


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
}
