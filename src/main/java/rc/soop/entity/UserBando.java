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
import java.io.Serializable;

/**
 *
 * @author raffaele
 */
@Entity
@Table(name = "users")
public class UserBando implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    String nome, cognome, username, codiceBando, stato, datareg, timestamp, password, cell, mail, tipo, sino, cf, dataNascita, luogoNascita, sesso;

    String caregiver;

    String pec, cap, comune, indirizzo, provincia, regione;

    String spid;

    public UserBando() {
    }

    public UserBando(String username, String password, String codiceBando, String datareg, String cell, String mail, String tipo, String sino, String cf, String caregiver) {
        this.username = username;
        this.codiceBando = codiceBando;
        this.datareg = datareg;
        this.password = password;
        this.cell = cell;
        this.mail = mail;
        this.tipo = tipo;
        this.sino = sino;
        this.cf = cf;
        this.caregiver = caregiver;
    }

    public UserBando(String username, String password, String codiceBando, String datareg, String cell, String mail, String tipo, String sino) {
        this.username = username;
        this.codiceBando = codiceBando;
        this.datareg = datareg;
        this.password = password;
        this.cell = cell;
        this.mail = mail;
        this.tipo = tipo;
        this.sino = sino;
    }

    public UserBando(String nome, String cognome, String username, String password, String codiceBando, String datareg, String cell, String mail, String tipo, String sino, String cf) {
        this.nome = nome;
        this.cognome = cognome;
        this.username = username;
        this.codiceBando = codiceBando;
        this.datareg = datareg;
        this.password = password;
        this.cell = cell;
        this.mail = mail;
        this.tipo = tipo;
        this.sino = sino;
        this.cf = cf;
    }

    public UserBando(String nome, String cognome, String username, String codiceBando, String stato, String datareg, String timestamp, String password, String cell, String mail, String tipo, String sino, String cf) {
        this.nome = nome;
        this.cognome = cognome;
        this.username = username;
        this.codiceBando = codiceBando;
        this.stato = stato;
        this.datareg = datareg;
        this.timestamp = timestamp;
        this.password = password;
        this.cell = cell;
        this.mail = mail;
        this.tipo = tipo;
        this.sino = sino;
        this.cf = cf;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCodiceBando() {
        return codiceBando;
    }

    public void setCodiceBando(String codiceBando) {
        this.codiceBando = codiceBando;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public String getDatareg() {
        return datareg;
    }

    public void setDatareg(String datareg) {
        this.datareg = datareg;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getSino() {
        return sino;
    }

    public void setSino(String sino) {
        this.sino = sino;
    }

    public String getCf() {
        return cf;
    }

    public void setCf(String cf) {
        this.cf = cf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getDataNascita() {
        return dataNascita;
    }

    public void setDataNascita(String dataNascita) {
        this.dataNascita = dataNascita;
    }

    public String getLuogoNascita() {
        return luogoNascita;
    }

    public void setLuogoNascita(String luogoNascita) {
        this.luogoNascita = luogoNascita;
    }

    public String getSesso() {
        return sesso;
    }

    public void setSesso(String sesso) {
        this.sesso = sesso;
    }

    public String getCaregiver() {
        return caregiver;
    }

    public void setCaregiver(String caregiver) {
        this.caregiver = caregiver;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSpid() {
        return spid;
    }

    public void setSpid(String spid) {
        this.spid = spid;
    }

    public String getPec() {
        return pec;
    }

    public void setPec(String pec) {
        this.pec = pec;
    }

    public String getCap() {
        return cap;
    }

    public void setCap(String cap) {
        this.cap = cap;
    }

    public String getComune() {
        return comune;
    }

    public void setComune(String comune) {
        this.comune = comune;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getRegione() {
        return regione;
    }

    public void setRegione(String regione) {
        this.regione = regione;
    }

}
