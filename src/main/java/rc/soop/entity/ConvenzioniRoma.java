/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rc.soop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 *
 * @author Salvatore
 */
@Entity
@Table(name="convenzioniroma")
public class ConvenzioniRoma {
    
    @Id
    @Column(name = "codbando", length = 10, nullable = false)
    private String codbando;

    @Column(name = "username", length = 50, nullable = false)
    private String username;

    @Column(name = "codicedoc", length = 10, nullable = false)
    private String codicedoc;
    
    @Column(name = "tipodoc", length = 100, nullable = false)
    private String tipodoc = "-";

    @Column(name = "stato", length = 10, nullable = false)
    private String stato = "0";

    @Column(name = "path", columnDefinition = "LONGTEXT")
    private String path;

    @Column(name = "timestamp", nullable = false, updatable = false, insertable = false)
    private LocalDateTime timestamp;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @Column(name = "sendmail", length = 1)
    private String sendmail = "0";

    public String getCodbando() {
        return codbando;
    }

    public void setCodbando(String codbando) {
        this.codbando = codbando;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCodicedoc() {
        return codicedoc;
    }

    public void setCodicedoc(String codicedoc) {
        this.codicedoc = codicedoc;
    }

    public String getTipodoc() {
        return tipodoc;
    }

    public void setTipodoc(String tipodoc) {
        this.tipodoc = tipodoc;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getSendmail() {
        return sendmail;
    }

    public void setSendmail(String sendmail) {
        this.sendmail = sendmail;
    }
    
    
}



    
