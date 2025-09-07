package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sigobius_tm")
public class SigobiusTm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sigobius", nullable = false, length = 10)
    private Integer idSigobius;

    @Column(name = "id_petitioner", length = 10)
    private Integer idPetitioner;

    @Column(name = "id_ctgryrqst", length = 10)
    private Integer idCtgryrqst;

    @Column(name = "code_sigobius", length = 500)
    private String codeSigobius;

    @Column(name = "answer_sigobius", length = 500)
    private String answerSigobius;

    @Column(name = "comments_sigobius", length = 500)
    private String commentsSigobius;

    @Column(name = "filing_Date_sigobius", length = 19)
    private LocalDateTime filingDateSigobius;

    @Column(name = "received_date_sigobius", length = 19)
    private LocalDateTime receivedDateSigobius;

    @Column(name = "answer_date_sigobius", length = 19)
    private LocalDateTime answerDateSigobius;


    public Integer getIdSigobius() {
        return idSigobius;
    }

    public void setIdSigobius(Integer idSigobius) {
        this.idSigobius = idSigobius;
    }

    public Integer getIdPetitioner() {
        return idPetitioner;
    }

    public void setIdPetitioner(Integer idPetitioner) {
        this.idPetitioner = idPetitioner;
    }

    public Integer getIdCtgryrqst() {
        return idCtgryrqst;
    }

    public void setIdCtgryrqst(Integer idCtgryrqst) {
        this.idCtgryrqst = idCtgryrqst;
    }

    public String getCodeSigobius() {
        return codeSigobius;
    }

    public void setCodeSigobius(String codeSigobius) {
        this.codeSigobius = codeSigobius;
    }

    public String getAnswerSigobius() {
        return answerSigobius;
    }

    public void setAnswerSigobius(String answerSigobius) {
        this.answerSigobius = answerSigobius;
    }

    public String getCommentsSigobius() {
        return commentsSigobius;
    }

    public void setCommentsSigobius(String commentsSigobius) {
        this.commentsSigobius = commentsSigobius;
    }

    public LocalDateTime getFilingDateSigobius() {
        return filingDateSigobius;
    }

    public void setFilingDateSigobius(LocalDateTime filingDateSigobius) {
        this.filingDateSigobius = filingDateSigobius;
    }

    public LocalDateTime getReceivedDateSigobius() {
        return receivedDateSigobius;
    }

    public void setReceivedDateSigobius(LocalDateTime receivedDateSigobius) {
        this.receivedDateSigobius = receivedDateSigobius;
    }

    public LocalDateTime getAnswerDateSigobius() {
        return answerDateSigobius;
    }

    public void setAnswerDateSigobius(LocalDateTime answerDateSigobius) {
        this.answerDateSigobius = answerDateSigobius;
    }
}
