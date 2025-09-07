package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "assigstatus")
public class Assigstatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_assigstatus", nullable = false, length = 10)
    private Integer idAssigstatus;

    @Column(name = "id_typeassig", nullable = false, length = 10)
    private Integer idTypeassig;

    @Column(name = "id_priority", nullable = false, length = 10)
    private Integer idPriority;

    @Column(name = "comments_status", nullable = false, length = 500)
    private String commentsStatus;


    public Integer getIdAssigstatus() {
        return idAssigstatus;
    }

    public void setIdAssigstatus(Integer idAssigstatus) {
        this.idAssigstatus = idAssigstatus;
    }

    public Integer getIdTypeassig() {
        return idTypeassig;
    }

    public void setIdTypeassig(Integer idTypeassig) {
        this.idTypeassig = idTypeassig;
    }

    public Integer getIdPriority() {
        return idPriority;
    }

    public void setIdPriority(Integer idPriority) {
        this.idPriority = idPriority;
    }

    public String getCommentsStatus() {
        return commentsStatus;
    }

    public void setCommentsStatus(String commentsStatus) {
        this.commentsStatus = commentsStatus;
    }
}
