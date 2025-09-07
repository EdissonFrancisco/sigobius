package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;


@Entity
@Table(name = "answerstatus")
public class Answerstatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_answerstatus", nullable = false, length = 10)
    private Integer idAnswerstatus;

    @Column(name = "name_answerstatus", nullable = false, length = 500)
    private String nameAnswerstatus;

    @Column(name = "detail_answerstatus", nullable = false, length = 500)
    private String detailAnswerstatus;


    public Integer getIdAnswerstatus() {
        return idAnswerstatus;
    }

    public void setIdAnswerstatus(Integer idAnswerstatus) {
        this.idAnswerstatus = idAnswerstatus;
    }

    public String getNameAnswerstatus() {
        return nameAnswerstatus;
    }

    public void setNameAnswerstatus(String nameAnswerstatus) {
        this.nameAnswerstatus = nameAnswerstatus;
    }

    public String getDetailAnswerstatus() {
        return detailAnswerstatus;
    }

    public void setDetailAnswerstatus(String detailAnswerstatus) {
        this.detailAnswerstatus = detailAnswerstatus;
    }
}
