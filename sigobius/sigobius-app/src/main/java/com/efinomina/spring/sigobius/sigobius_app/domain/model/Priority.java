package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "priority")
public class Priority {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_priority", nullable = false, length = 10)
    private Integer idPriority;

    @Column(name = "name_prioryty", length = 500)
    private String namePrioryty;

    @Column(name = "value_priority", nullable = false, length = 10)
    private Integer valuePriority;

    @Column(name = "detail_prioryty", nullable = false, length = 500)
    private String detailPrioryty;


    public Integer getIdPriority() {
        return idPriority;
    }

    public void setIdPriority(Integer idPriority) {
        this.idPriority = idPriority;
    }

    public String getNamePrioryty() {
        return namePrioryty;
    }

    public void setNamePrioryty(String namePrioryty) {
        this.namePrioryty = namePrioryty;
    }

    public Integer getValuePriority() {
        return valuePriority;
    }

    public void setValuePriority(Integer valuePriority) {
        this.valuePriority = valuePriority;
    }

    public String getDetailPrioryty() {
        return detailPrioryty;
    }

    public void setDetailPrioryty(String detailPrioryty) {
        this.detailPrioryty = detailPrioryty;
    }
}
