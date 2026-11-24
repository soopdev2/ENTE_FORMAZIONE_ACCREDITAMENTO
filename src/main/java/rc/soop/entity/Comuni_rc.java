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
import static rc.soop.util.Utility.cp_toUTF;

/**
 *
 * @author rcosco
 */
@Entity
@Table(name = "comuni_rc")
public class Comuni_rc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    String codicefiscale, nome, codiceregione, regione, codiceprovincia, provincia;

    public Comuni_rc(int id, String codicefiscale, String nome, String codiceregione, String regione, String codiceprovincia, String provincia) {
        this.id = id;
        this.codicefiscale = codicefiscale;
        this.nome = cp_toUTF(nome);
        this.codiceregione = codiceregione;
        this.regione = cp_toUTF(regione);
        this.codiceprovincia = codiceprovincia;
        this.provincia = cp_toUTF(provincia);
    }

    public String getCodicefiscale() {
        return codicefiscale;
    }

    public void setCodicefiscale(String codicefiscale) {
        this.codicefiscale = codicefiscale;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodiceregione() {
        return codiceregione;
    }

    public void setCodiceregione(String codiceregione) {
        this.codiceregione = codiceregione;
    }

    public String getRegione() {
        return regione;
    }

    public void setRegione(String regione) {
        this.regione = regione;
    }

    public String getCodiceprovincia() {
        return codiceprovincia;
    }

    public void setCodiceprovincia(String codiceprovincia) {
        this.codiceprovincia = codiceprovincia;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

}
