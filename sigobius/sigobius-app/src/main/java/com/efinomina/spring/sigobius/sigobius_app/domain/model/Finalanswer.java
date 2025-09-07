package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "finalanswer")
public class Finalanswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_finalawrs", nullable = false, length = 10)
    private Integer idFinalawrs;

    @Column(name = "id_controlanswer", nullable = false, length = 10)
    private Integer idControlanswer;

    @Column(name = "datail_awrs", nullable = false, length = 500)
    private String datailAwrs;

    @Column(name = "answer_at_sigobius", nullable = false, length = 19)
    private LocalDateTime answerAtSigobius;


    public Integer getIdFinalawrs() {
        return idFinalawrs;
    }

    public void setIdFinalawrs(Integer idFinalawrs) {
        this.idFinalawrs = idFinalawrs;
    }

    public Integer getIdControlanswer() {
        return idControlanswer;
    }

    public void setIdControlanswer(Integer idControlanswer) {
        this.idControlanswer = idControlanswer;
    }

    public String getDatailAwrs() {
        return datailAwrs;
    }

    public void setDatailAwrs(String datailAwrs) {
        this.datailAwrs = datailAwrs;
    }

    public LocalDateTime getAnswerAtSigobius() {
        return answerAtSigobius;
    }

    public void setAnswerAtSigobius(LocalDateTime answerAtSigobius) {
        this.answerAtSigobius = answerAtSigobius;
    }
}
