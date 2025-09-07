package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class SigobiusterceroId implements Serializable {

    private Integer idSigobius;
    private Integer idTercero;

    public SigobiusterceroId() {
    }

    public SigobiusterceroId(Integer idSigobius, Integer idTercero) {
        this.idSigobius = idSigobius;
        this.idTercero = idTercero;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SigobiusterceroId that = (SigobiusterceroId) o;
        return Objects.equals(idSigobius, that.idSigobius) && 
               Objects.equals(idTercero, that.idTercero);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idSigobius, idTercero);
    }
}
