package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "officeunitserver")
public class Officeunitserver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_officeunitserver", nullable = false, length = 10)
    private Integer idOfficeunitserver;

    @Column(name = "officeunitserver", nullable = false, length = 500)
    private String officeunitserver;


    public Integer getIdOfficeunitserver() {
        return idOfficeunitserver;
    }

    public void setIdOfficeunitserver(Integer idOfficeunitserver) {
        this.idOfficeunitserver = idOfficeunitserver;
    }

    public String getOfficeunitserver() {
        return officeunitserver;
    }

    public void setOfficeunitserver(String officeunitserver) {
        this.officeunitserver = officeunitserver;
    }
}
