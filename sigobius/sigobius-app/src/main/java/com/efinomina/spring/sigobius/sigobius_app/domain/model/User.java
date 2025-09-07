package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user", nullable = false, length = 10)
    private Integer idUser;

    @Column(name = "id_area", nullable = false, length = 10)
    private Integer idArea;

    @Column(name = "dni_user", nullable = false, length = 19)
    private Long dniUser;

    @Column(name = "name_user", nullable = false, length = 500)
    private String nameUser;

    @Column(name = "lstname_user", nullable = false, length = 500)
    private String lstnameUser;

    @Column(name = "eml_user", nullable = false, length = 500)
    private String emlUser;


    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public Integer getIdArea() {
        return idArea;
    }

    public void setIdArea(Integer idArea) {
        this.idArea = idArea;
    }

    public Long getDniUser() {
        return dniUser;
    }

    public void setDniUser(Long dniUser) {
        this.dniUser = dniUser;
    }

    public String getNameUser() {
        return nameUser;
    }

    public void setNameUser(String nameUser) {
        this.nameUser = nameUser;
    }

    public String getLstnameUser() {
        return lstnameUser;
    }

    public void setLstnameUser(String lstnameUser) {
        this.lstnameUser = lstnameUser;
    }

    public String getEmlUser() {
        return emlUser;
    }

    public void setEmlUser(String emlUser) {
        this.emlUser = emlUser;
    }
}
