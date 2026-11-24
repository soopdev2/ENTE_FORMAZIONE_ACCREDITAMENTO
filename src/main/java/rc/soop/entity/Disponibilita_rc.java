/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rc.soop.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author Salvatore
 */
@Entity
@Table(name = "disponibilita_rc")
public class Disponibilita_rc {

    @Id
    private int codice;
    private String descrizione;

    public int getCodice() {
        return codice;
    }

    public void setCodice(int codice) {
        this.codice = codice;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public Disponibilita_rc(int codice, String descrizione) {
        this.codice = codice;
        this.descrizione = descrizione;
    }

    public Disponibilita_rc() {
    }

}
