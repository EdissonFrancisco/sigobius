package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "typerol")
@IdClass(TyperolId.class)
public class Typerol implements Serializable {

    @Id
    @Column(name = "id_rol", nullable = false, length = 10)
    private Integer idRol;

    @Id
    @Column(name = "id_user", nullable = false, length = 10)
    private Integer idUser;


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
}
