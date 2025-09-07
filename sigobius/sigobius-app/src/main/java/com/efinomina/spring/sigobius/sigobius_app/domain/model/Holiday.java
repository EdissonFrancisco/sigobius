package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "holiday")
public class Holiday {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_holiday", nullable = false, length = 10)
    private Integer idHoliday;

    @Column(name = "holiday", length = 10)
    private java.sql.Date holiday;


    public Integer getIdHoliday() {
        return idHoliday;
    }

    public void setIdHoliday(Integer idHoliday) {
        this.idHoliday = idHoliday;
    }

    public java.sql.Date getHoliday() {
        return holiday;
    }

    public void setHoliday(java.sql.Date holiday) {
        this.holiday = holiday;
    }
}
