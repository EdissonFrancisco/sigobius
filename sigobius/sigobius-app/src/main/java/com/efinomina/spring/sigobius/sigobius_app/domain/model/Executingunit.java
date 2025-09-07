package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "executingunit")
public class Executingunit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_executingunit", nullable = false, length = 10)
    private Integer idExecutingunit;

    @Column(name = "code_extngunit", nullable = false, length = 10)
    private Integer codeExtngunit;

    @Column(name = "name_extngunit", nullable = false, length = 500)
    private String nameExtngunit;

    @Column(name = "descrp_extngunit", nullable = false, length = 500)
    private String descrpExtngunit;


    public Integer getIdExecutingunit() {
        return idExecutingunit;
    }

    public void setIdExecutingunit(Integer idExecutingunit) {
        this.idExecutingunit = idExecutingunit;
    }

    public Integer getCodeExtngunit() {
        return codeExtngunit;
    }

    public void setCodeExtngunit(Integer codeExtngunit) {
        this.codeExtngunit = codeExtngunit;
    }

    public String getNameExtngunit() {
        return nameExtngunit;
    }

    public void setNameExtngunit(String nameExtngunit) {
        this.nameExtngunit = nameExtngunit;
    }

    public String getDescrpExtngunit() {
        return descrpExtngunit;
    }

    public void setDescrpExtngunit(String descrpExtngunit) {
        this.descrpExtngunit = descrpExtngunit;
    }
}
