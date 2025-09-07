package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sigobiususer")
public class Sigobiususer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sigobiususer", nullable = false, length = 10)
    private Integer idSigobiususer;

    @Column(name = "id_user", nullable = false, length = 10)
    private Integer idUser;

    @Column(name = "id_assigstatus", length = 10)
    private Integer idAssigstatus;

    @Column(name = "id_mixedawrs", length = 10)
    private Integer idMixedawrs;

    @Column(name = "id_finalawrs", length = 10)
    private Integer idFinalawrs;

    @Column(name = "id_sigobius", nullable = false, length = 10)
    private Integer idSigobius;

    @Column(name = "status_sigobius", nullable = false, length = 500)
    private String statusSigobius;

    @Column(name = "due_date", nullable = false, length = 19)
    private LocalDateTime dueDate;


    public Integer getIdSigobiususer() {
        return idSigobiususer;
    }

    public void setIdSigobiususer(Integer idSigobiususer) {
        this.idSigobiususer = idSigobiususer;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public Integer getIdAssigstatus() {
        return idAssigstatus;
    }

    public void setIdAssigstatus(Integer idAssigstatus) {
        this.idAssigstatus = idAssigstatus;
    }

    public Integer getIdMixedawrs() {
        return idMixedawrs;
    }

    public void setIdMixedawrs(Integer idMixedawrs) {
        this.idMixedawrs = idMixedawrs;
    }

    public Integer getIdFinalawrs() {
        return idFinalawrs;
    }

    public void setIdFinalawrs(Integer idFinalawrs) {
        this.idFinalawrs = idFinalawrs;
    }

    public Integer getIdSigobius() {
        return idSigobius;
    }

    public void setIdSigobius(Integer idSigobius) {
        this.idSigobius = idSigobius;
    }

    public String getStatusSigobius() {
        return statusSigobius;
    }

    public void setStatusSigobius(String statusSigobius) {
        this.statusSigobius = statusSigobius;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
}
