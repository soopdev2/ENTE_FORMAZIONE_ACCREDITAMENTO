/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package rc.soop.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author srotella
 */
@Entity
@Table(name = "allegato_b1_field")
public class AllegatoB1_field {

    @Id
    private String username;

    String iddocente, periodo, durata, um, incarico, finanziamento, attivita, committente, rif;

    public String getUm() {
        return um;
    }

    public void setUm(String um) {
        this.um = um;
    }

    public String getIddocente() {
        return iddocente;
    }

    public void setIddocente(String iddocente) {
        this.iddocente = iddocente;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getDurata() {
        return durata;
    }

    public void setDurata(String durata) {
        this.durata = durata;
    }

    public String getIncarico() {
        return incarico;
    }

    public void setIncarico(String incarico) {
        this.incarico = incarico;
    }

    public String getFinanziamento() {
        return finanziamento;
    }

    public void setFinanziamento(String finanziamento) {
        this.finanziamento = finanziamento;
    }

    public String getAttivita() {
        return attivita;
    }

    public void setAttivita(String attivita) {
        this.attivita = attivita;
    }

    public String getCommittente() {
        return committente;
    }

    public void setCommittente(String committente) {
        this.committente = committente;
    }

    public String getRif() {
        return rif;
    }

    public void setRif(String rif) {
        this.rif = rif;
    }

}
