package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "jurianswer")
public class Jurianswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_jurianswer", nullable = false, length = 10)
    private Integer idJurianswer;

    @Column(name = "id_finalAwrs", nullable = false, length = 10)
    private Integer idFinalawrs;

    @Column(name = "decision_juri", nullable = false, length = 500)
    private String decisionJuri;

    @Column(name = "resplimit_juri", nullable = false, length = 500)
    private String resplimitJuri;

    @Column(name = "dateentry_juri", nullable = false, length = 500)
    private String dateentryJuri;

    @Column(name = "dateresponse_juri", nullable = false, length = 500)
    private String dateresponseJuri;

    @Column(name = "hipervinculo_juri", nullable = false, length = 500)
    private String hipervinculoJuri;

    @Column(name = "actoadimin_response", nullable = false, length = 500)
    private String actoadiminResponse;


    public Integer getIdJurianswer() {
        return idJurianswer;
    }

    public void setIdJurianswer(Integer idJurianswer) {
        this.idJurianswer = idJurianswer;
    }

    public Integer getIdFinalawrs() {
        return idFinalawrs;
    }

    public void setIdFinalawrs(Integer idFinalawrs) {
        this.idFinalawrs = idFinalawrs;
    }

    public String getDecisionJuri() {
        return decisionJuri;
    }

    public void setDecisionJuri(String decisionJuri) {
        this.decisionJuri = decisionJuri;
    }

    public String getResplimitJuri() {
        return resplimitJuri;
    }

    public void setResplimitJuri(String resplimitJuri) {
        this.resplimitJuri = resplimitJuri;
    }

    public String getDateentryJuri() {
        return dateentryJuri;
    }

    public void setDateentryJuri(String dateentryJuri) {
        this.dateentryJuri = dateentryJuri;
    }

    public String getDateresponseJuri() {
        return dateresponseJuri;
    }

    public void setDateresponseJuri(String dateresponseJuri) {
        this.dateresponseJuri = dateresponseJuri;
    }

    public String getHipervinculoJuri() {
        return hipervinculoJuri;
    }

    public void setHipervinculoJuri(String hipervinculoJuri) {
        this.hipervinculoJuri = hipervinculoJuri;
    }

    public String getActoadiminResponse() {
        return actoadiminResponse;
    }

    public void setActoadiminResponse(String actoadiminResponse) {
        this.actoadiminResponse = actoadiminResponse;
    }
}
