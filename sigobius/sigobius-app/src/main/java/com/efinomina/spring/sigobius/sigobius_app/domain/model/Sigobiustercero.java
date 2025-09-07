package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "sigobiustercero")
@IdClass(SigobiusterceroId.class)
public class Sigobiustercero implements Serializable {

    @Id
    @Column(name = "id_sigobius", nullable = false, length = 10)
    private Integer idSigobius;

    @Id
    @Column(name = "id_tercero", nullable = false, length = 10)
    private Integer idTercero;


    public Integer getIdSigobius() {
        return idSigobius;
    }

    public void setIdSigobius(Integer idSigobius) {
        this.idSigobius = idSigobius;
    }

    public Integer getIdTercero() {
        return idTercero;
    }

    public void setIdTercero(Integer idTercero) {
        this.idTercero = idTercero;
    }
}
