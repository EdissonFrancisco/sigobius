package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mixedanswer")
public class Mixedanswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mixedawrs", nullable = false, length = 10)
    private Integer idMixedawrs;

    @Column(name = "id_controlanswer", nullable = false, length = 10)
    private Integer idControlanswer;

    @Column(name = "detail_mixawrs", nullable = false, length = 500)
    private String detailMixawrs;

    @Column(name = "date_mixawrs", nullable = false, length = 19)
    private LocalDateTime dateMixawrs;


    public Integer getIdMixedawrs() {
        return idMixedawrs;
    }

    public void setIdMixedawrs(Integer idMixedawrs) {
        this.idMixedawrs = idMixedawrs;
    }

    public Integer getIdControlanswer() {
        return idControlanswer;
    }

    public void setIdControlanswer(Integer idControlanswer) {
        this.idControlanswer = idControlanswer;
    }

    public String getDetailMixawrs() {
        return detailMixawrs;
    }

    public void setDetailMixawrs(String detailMixawrs) {
        this.detailMixawrs = detailMixawrs;
    }

    public LocalDateTime getDateMixawrs() {
        return dateMixawrs;
    }

    public void setDateMixawrs(LocalDateTime dateMixawrs) {
        this.dateMixawrs = dateMixawrs;
    }
}
