package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "controlanswer")
public class Controlanswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ctrolanswer", nullable = false, length = 10)
    private Integer idCtrolanswer;

    @Column(name = "id_answerstatus", nullable = false, length = 10)
    private Integer idAnswerstatus;

    @Column(name = "comments_status", length = 500)
    private String commentsStatus;


    public Integer getIdCtrolanswer() {
        return idCtrolanswer;
    }

    public void setIdCtrolanswer(Integer idCtrolanswer) {
        this.idCtrolanswer = idCtrolanswer;
    }

    public Integer getIdAnswerstatus() {
        return idAnswerstatus;
    }

    public void setIdAnswerstatus(Integer idAnswerstatus) {
        this.idAnswerstatus = idAnswerstatus;
    }

    public String getCommentsStatus() {
        return commentsStatus;
    }

    public void setCommentsStatus(String commentsStatus) {
        this.commentsStatus = commentsStatus;
    }
}
