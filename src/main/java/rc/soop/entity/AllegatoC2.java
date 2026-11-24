/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package rc.soop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.sql.Timestamp;

/**
 *
 * @author rcosco
 */
@Entity
@Table(name = "allegato_c2")
public class AllegatoC2 {

    @Id
    String username;

    @Column(name = "timestamp")
    private Timestamp data;

    String provincianascita, indirizzoresidenza, capresidenza, cittaresidenza, banca_nome, banca_agenzia, banca_intestatario, iban, unicosi, unicono,
            soggetto1_nome, soggetto1_cognome, soggetto1_cf, soggetto1_luogonascita, soggetto1_datanascita, soggetto1_sesso, soggetto1_indirizzoresidenza, soggetto1_cittaresidenza,
            soggetto2_nome, soggetto2_cognome, soggetto2_cf, soggetto2_luogonascita, soggetto2_datanascita, soggetto2_sesso, soggetto2_indirizzoresidenza, soggetto2_cittaresidenza;

    public AllegatoC2(String username, String provincianascita, String indirizzoresidenza, String capresidenza, String cittaresidenza, String banca_nome,
            String banca_agenzia, String banca_intestatario, String iban, String unicosi, String unicono, String soggetto1_nome,
            String soggetto1_cognome, String soggetto1_cf, String soggetto1_luogonascita, String soggetto1_datanascita, String soggetto1_sesso, String soggetto1_indirizzoresidenza, String soggetto1_cittaresidenza, String soggetto2_nome, String soggetto2_cognome, String soggetto2_cf, String soggetto2_luogonascita, String soggetto2_datanascita, String soggetto2_sesso, String soggetto2_indirizzoresidenza, String soggetto2_cittaresidenza) {
        this.username = username;
        this.provincianascita = provincianascita;
        this.indirizzoresidenza = indirizzoresidenza;
        this.capresidenza = capresidenza;
        this.cittaresidenza = cittaresidenza;
        this.banca_nome = banca_nome;
        this.banca_agenzia = banca_agenzia;
        this.banca_intestatario = banca_intestatario;
        this.iban = iban;
        this.unicosi = unicosi;
        this.unicono = unicono;
        this.soggetto1_nome = soggetto1_nome;
        this.soggetto1_cognome = soggetto1_cognome;
        this.soggetto1_cf = soggetto1_cf;
        this.soggetto1_luogonascita = soggetto1_luogonascita;
        this.soggetto1_datanascita = soggetto1_datanascita;
        this.soggetto1_sesso = soggetto1_sesso;
        this.soggetto1_indirizzoresidenza = soggetto1_indirizzoresidenza;
        this.soggetto1_cittaresidenza = soggetto1_cittaresidenza;
        this.soggetto2_nome = soggetto2_nome;
        this.soggetto2_cognome = soggetto2_cognome;
        this.soggetto2_cf = soggetto2_cf;
        this.soggetto2_luogonascita = soggetto2_luogonascita;
        this.soggetto2_datanascita = soggetto2_datanascita;
        this.soggetto2_sesso = soggetto2_sesso;
        this.soggetto2_indirizzoresidenza = soggetto2_indirizzoresidenza;
        this.soggetto2_cittaresidenza = soggetto2_cittaresidenza;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getProvincianascita() {
        return provincianascita;
    }

    public void setProvincianascita(String provincianascita) {
        this.provincianascita = provincianascita;
    }

    public String getIndirizzoresidenza() {
        return indirizzoresidenza;
    }

    public void setIndirizzoresidenza(String indirizzoresidenza) {
        this.indirizzoresidenza = indirizzoresidenza;
    }

    public String getCapresidenza() {
        return capresidenza;
    }

    public void setCapresidenza(String capresidenza) {
        this.capresidenza = capresidenza;
    }

    public String getCittaresidenza() {
        return cittaresidenza;
    }

    public void setCittaresidenza(String cittaresidenza) {
        this.cittaresidenza = cittaresidenza;
    }

    public String getBanca_nome() {
        return banca_nome;
    }

    public void setBanca_nome(String banca_nome) {
        this.banca_nome = banca_nome;
    }

    public String getBanca_agenzia() {
        return banca_agenzia;
    }

    public void setBanca_agenzia(String banca_agenzia) {
        this.banca_agenzia = banca_agenzia;
    }

    public String getBanca_intestatario() {
        return banca_intestatario;
    }

    public void setBanca_intestatario(String banca_intestatario) {
        this.banca_intestatario = banca_intestatario;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getUnicosi() {
        return unicosi;
    }

    public void setUnicosi(String unicosi) {
        this.unicosi = unicosi;
    }

    public String getUnicono() {
        return unicono;
    }

    public void setUnicono(String unicono) {
        this.unicono = unicono;
    }

    public String getSoggetto1_nome() {
        return soggetto1_nome;
    }

    public void setSoggetto1_nome(String soggetto1_nome) {
        this.soggetto1_nome = soggetto1_nome;
    }

    public String getSoggetto1_cognome() {
        return soggetto1_cognome;
    }

    public void setSoggetto1_cognome(String soggetto1_cognome) {
        this.soggetto1_cognome = soggetto1_cognome;
    }

    public String getSoggetto1_cf() {
        return soggetto1_cf;
    }

    public void setSoggetto1_cf(String soggetto1_cf) {
        this.soggetto1_cf = soggetto1_cf;
    }

    public String getSoggetto1_luogonascita() {
        return soggetto1_luogonascita;
    }

    public void setSoggetto1_luogonascita(String soggetto1_luogonascita) {
        this.soggetto1_luogonascita = soggetto1_luogonascita;
    }

    public String getSoggetto1_datanascita() {
        return soggetto1_datanascita;
    }

    public void setSoggetto1_datanascita(String soggetto1_datanascita) {
        this.soggetto1_datanascita = soggetto1_datanascita;
    }

    public String getSoggetto1_sesso() {
        return soggetto1_sesso;
    }

    public void setSoggetto1_sesso(String soggetto1_sesso) {
        this.soggetto1_sesso = soggetto1_sesso;
    }

    public String getSoggetto1_indirizzoresidenza() {
        return soggetto1_indirizzoresidenza;
    }

    public void setSoggetto1_indirizzoresidenza(String soggetto1_indirizzoresidenza) {
        this.soggetto1_indirizzoresidenza = soggetto1_indirizzoresidenza;
    }

    public String getSoggetto1_cittaresidenza() {
        return soggetto1_cittaresidenza;
    }

    public void setSoggetto1_cittaresidenza(String soggetto1_cittaresidenza) {
        this.soggetto1_cittaresidenza = soggetto1_cittaresidenza;
    }

    public String getSoggetto2_nome() {
        return soggetto2_nome;
    }

    public void setSoggetto2_nome(String soggetto2_nome) {
        this.soggetto2_nome = soggetto2_nome;
    }

    public String getSoggetto2_cognome() {
        return soggetto2_cognome;
    }

    public void setSoggetto2_cognome(String soggetto2_cognome) {
        this.soggetto2_cognome = soggetto2_cognome;
    }

    public String getSoggetto2_cf() {
        return soggetto2_cf;
    }

    public void setSoggetto2_cf(String soggetto2_cf) {
        this.soggetto2_cf = soggetto2_cf;
    }

    public String getSoggetto2_luogonascita() {
        return soggetto2_luogonascita;
    }

    public void setSoggetto2_luogonascita(String soggetto2_luogonascita) {
        this.soggetto2_luogonascita = soggetto2_luogonascita;
    }

    public String getSoggetto2_datanascita() {
        return soggetto2_datanascita;
    }

    public void setSoggetto2_datanascita(String soggetto2_datanascita) {
        this.soggetto2_datanascita = soggetto2_datanascita;
    }

    public String getSoggetto2_sesso() {
        return soggetto2_sesso;
    }

    public void setSoggetto2_sesso(String soggetto2_sesso) {
        this.soggetto2_sesso = soggetto2_sesso;
    }

    public String getSoggetto2_indirizzoresidenza() {
        return soggetto2_indirizzoresidenza;
    }

    public void setSoggetto2_indirizzoresidenza(String soggetto2_indirizzoresidenza) {
        this.soggetto2_indirizzoresidenza = soggetto2_indirizzoresidenza;
    }

    public String getSoggetto2_cittaresidenza() {
        return soggetto2_cittaresidenza;
    }

    public void setSoggetto2_cittaresidenza(String soggetto2_cittaresidenza) {
        this.soggetto2_cittaresidenza = soggetto2_cittaresidenza;
    }

    public Timestamp getData() {
        return data;
    }

    public void setData(Timestamp data) {
        this.data = data;
    }
}
