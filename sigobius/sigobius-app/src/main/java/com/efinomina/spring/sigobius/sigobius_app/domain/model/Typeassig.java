package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "typeassig")
public class Typeassig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_typeAssig", nullable = false, length = 10)
    private Integer idTypeassig;

    @Column(name = "name_typeAssig", nullable = false, length = 500)
    private String nameTypeassig;

    @Column(name = "detail_typeassig", nullable = false, length = 500)
    private String detailTypeassig;


    public Integer getIdTypeassig() {
        return idTypeassig;
    }

    public void setIdTypeassig(Integer idTypeassig) {
        this.idTypeassig = idTypeassig;
    }

    public String getNameTypeassig() {
        return nameTypeassig;
    }

    public void setNameTypeassig(String nameTypeassig) {
        this.nameTypeassig = nameTypeassig;
    }

    public String getDetailTypeassig() {
        return detailTypeassig;
    }

    public void setDetailTypeassig(String detailTypeassig) {
        this.detailTypeassig = detailTypeassig;
    }
}
