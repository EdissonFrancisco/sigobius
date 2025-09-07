package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PermissionActionsId implements Serializable {

    private Integer idPermission;
    private Integer idAction;

    public PermissionActionsId() {
    }

    public PermissionActionsId(Integer idPermission, Integer idAction) {
        this.idPermission = idPermission;
        this.idAction = idAction;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PermissionActionsId that = (PermissionActionsId) o;
        return Objects.equals(idPermission, that.idPermission) && 
               Objects.equals(idAction, that.idAction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPermission, idAction);
    }
}
