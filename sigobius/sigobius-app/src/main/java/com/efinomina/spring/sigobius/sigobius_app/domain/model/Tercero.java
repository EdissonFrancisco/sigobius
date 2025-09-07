package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tercero")
public class Tercero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tercero", nullable = false, length = 10)
    private Integer idTercero;

    @Column(name = "cod_tercero", nullable = false, length = 500)
    private String codTercero;

    @Column(name = "name_tercero", nullable = false, length = 500)
    private String nameTercero;


    public Integer getIdTercero() {
        return idTercero;
    }

    public void setIdTercero(Integer idTercero) {
        this.idTercero = idTercero;
    }

    public String getCodTercero() {
        return codTercero;
    }

    public void setCodTercero(String codTercero) {
        this.codTercero = codTercero;
    }

    public String getNameTercero() {
        return nameTercero;
    }

    public void setNameTercero(String nameTercero) {
        this.nameTercero = nameTercero;
    }
}
