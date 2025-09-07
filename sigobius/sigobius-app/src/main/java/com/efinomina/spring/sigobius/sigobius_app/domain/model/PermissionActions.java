package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "permission_actions")
@IdClass(PermissionActionsId.class)
public class PermissionActions implements Serializable {

    @Id
    @Column(name = "id_permission", nullable = false, length = 10)
    private Integer idPermission;

    @Id
    @Column(name = "id_action", nullable = false, length = 10)
    private Integer idAction;


    public Integer getIdPermission() {
        return idPermission;
    }

    public void setIdPermission(Integer idPermission) {
        this.idPermission = idPermission;
    }

    public Integer getIdAction() {
        return idAction;
    }

    public void setIdAction(Integer idAction) {
        this.idAction = idAction;
    }
}
