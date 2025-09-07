package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categoryrqst_tm")
public class CategoryrqstTm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ctgryrqst", nullable = false, length = 10)
    private Integer idCtgryrqst;

    @Column(name = "name_category", nullable = false, length = 500)
    private String nameCategory;


    public Integer getIdCtgryrqst() {
        return idCtgryrqst;
    }

    public void setIdCtgryrqst(Integer idCtgryrqst) {
        this.idCtgryrqst = idCtgryrqst;
    }

    public String getNameCategory() {
        return nameCategory;
    }

    public void setNameCategory(String nameCategory) {
        this.nameCategory = nameCategory;
    }
}
