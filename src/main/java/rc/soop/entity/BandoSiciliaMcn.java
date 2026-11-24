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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.time.LocalDateTime;

/**
 *
 * @author Salvatore
 */
@Entity
@Table(name = "bando_sicilia_mcn")
public class BandoSiciliaMcn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "codbando", nullable = false, length = 10)
    private String codbando;

    @Column(name = "accreditato", length = 10)
    private String accreditato;

    @Column(name = "username", nullable = false, length = 50)
    private String username;

    @Column(name = "nome")
    private String nome;

    @Column(name = "cognome")
    private String cognome;

    @Column(name = "nato_a")
    private String natoA;

    @Column(name = "data")
    private String data;

    @Column(name = "carica")
    private String carica;

    @Column(name = "societa")
    private String societa;

    @Column(name = "sedecomune")
    private String sedeComune;

    @Column(name = "sedeprovincia")
    private String sedeProvincia;

    @Column(name = "sedeindirizzo")
    private String sedeIndirizzo;

    @Column(name = "sedecap")
    private String sedeCap;

    @Column(name = "cf")
    private String cf;

    @Column(name = "pivacf", length = 50)
    private String pIvaCf;

    @Column(name = "cciaacomune", length = 50)
    private String cciaaComune;

    @Column(name = "cciaaprovincia", length = 50)
    private String cciaaProvincia;

    @Column(name = "rea", length = 50)
    private String rea;

    @Column(name = "matricolainps", length = 50)
    private String matricolaInps;

    @Column(name = "pec")
    private String pec;

    @Column(name = "mail")
    private String mail;

    @Column(name = "idoneo")
    private String idoneo;

    @Column(name = "cellulare")
    private String cellulare;

    @Column(name = "tipdoc")
    private String tipDoc;

    @Column(name = "docric")
    private String docRic;

    @Column(name = "coddomanda", length = 100)
    private String codDomanda;

    @Column(name = "stato", length = 45)
    private String stato;

    @Column(name = "stato_domanda", length = 50)
    private String statoDomanda;

    @Column(name = "protocollo")
    private String protocollo;

    @Column(name = "rigetto", columnDefinition = "TEXT")
    private String rigetto;

    @Column(name = "decreto", length = 50)
    private String decreto;

    @Column(name = "datadecreto", length = 20)
    private String dataDecreto;

    @Column(name = "scadenzadoc", length = 20)
    private String scadenzaDoc;

    @Column(name = "dataupconvenzionefinale", length = 20)
    private String dataUpConvenzioneFinale;

    @Column(name = "caricasoc")
    private String caricaSoc;

    @Column(name = "dataconsegna")
    private LocalDateTime dataConsegna;

    @Column(name = "timestamp")
    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime timestamp;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodbando() {
        return codbando;
    }

    public void setCodbando(String codbando) {
        this.codbando = codbando;
    }

    public String getAccreditato() {
        return accreditato;
    }

    public void setAccreditato(String accreditato) {
        this.accreditato = accreditato;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public String getNatoA() {
        return natoA;
    }

    public void setNatoA(String natoA) {
        this.natoA = natoA;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getCarica() {
        return carica;
    }

    public void setCarica(String carica) {
        this.carica = carica;
    }

    public String getSocieta() {
        return societa;
    }

    public void setSocieta(String societa) {
        this.societa = societa;
    }

    public String getSedeComune() {
        return sedeComune;
    }

    public void setSedeComune(String sedeComune) {
        this.sedeComune = sedeComune;
    }

    public String getSedeProvincia() {
        return sedeProvincia;
    }

    public void setSedeProvincia(String sedeProvincia) {
        this.sedeProvincia = sedeProvincia;
    }

    public String getSedeIndirizzo() {
        return sedeIndirizzo;
    }

    public void setSedeIndirizzo(String sedeIndirizzo) {
        this.sedeIndirizzo = sedeIndirizzo;
    }

    public String getSedeCap() {
        return sedeCap;
    }

    public void setSedeCap(String sedeCap) {
        this.sedeCap = sedeCap;
    }

    public String getCf() {
        return cf;
    }

    public void setCf(String cf) {
        this.cf = cf;
    }

    public String getpIvaCf() {
        return pIvaCf;
    }

    public void setpIvaCf(String pIvaCf) {
        this.pIvaCf = pIvaCf;
    }

    public String getCciaaComune() {
        return cciaaComune;
    }

    public void setCciaaComune(String cciaaComune) {
        this.cciaaComune = cciaaComune;
    }

    public String getCciaaProvincia() {
        return cciaaProvincia;
    }

    public void setCciaaProvincia(String cciaaProvincia) {
        this.cciaaProvincia = cciaaProvincia;
    }

    public String getRea() {
        return rea;
    }

    public void setRea(String rea) {
        this.rea = rea;
    }

    public String getMatricolaInps() {
        return matricolaInps;
    }

    public void setMatricolaInps(String matricolaInps) {
        this.matricolaInps = matricolaInps;
    }

    public String getPec() {
        return pec;
    }

    public void setPec(String pec) {
        this.pec = pec;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getIdoneo() {
        return idoneo;
    }

    public void setIdoneo(String idoneo) {
        this.idoneo = idoneo;
    }

    public String getCellulare() {
        return cellulare;
    }

    public void setCellulare(String cellulare) {
        this.cellulare = cellulare;
    }

    public String getTipDoc() {
        return tipDoc;
    }

    public void setTipDoc(String tipDoc) {
        this.tipDoc = tipDoc;
    }

    public String getDocRic() {
        return docRic;
    }

    public void setDocRic(String docRic) {
        this.docRic = docRic;
    }

    public String getCodDomanda() {
        return codDomanda;
    }

    public void setCodDomanda(String codDomanda) {
        this.codDomanda = codDomanda;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public String getStatoDomanda() {
        return statoDomanda;
    }

    public void setStatoDomanda(String statoDomanda) {
        this.statoDomanda = statoDomanda;
    }

    public String getProtocollo() {
        return protocollo;
    }

    public void setProtocollo(String protocollo) {
        this.protocollo = protocollo;
    }

    public String getRigetto() {
        return rigetto;
    }

    public void setRigetto(String rigetto) {
        this.rigetto = rigetto;
    }

    public String getDecreto() {
        return decreto;
    }

    public void setDecreto(String decreto) {
        this.decreto = decreto;
    }

    public String getDataDecreto() {
        return dataDecreto;
    }

    public void setDataDecreto(String dataDecreto) {
        this.dataDecreto = dataDecreto;
    }

    public String getScadenzaDoc() {
        return scadenzaDoc;
    }

    public void setScadenzaDoc(String scadenzaDoc) {
        this.scadenzaDoc = scadenzaDoc;
    }

    public String getDataUpConvenzioneFinale() {
        return dataUpConvenzioneFinale;
    }

    public void setDataUpConvenzioneFinale(String dataUpConvenzioneFinale) {
        this.dataUpConvenzioneFinale = dataUpConvenzioneFinale;
    }

    public String getCaricaSoc() {
        return caricaSoc;
    }

    public void setCaricaSoc(String caricaSoc) {
        this.caricaSoc = caricaSoc;
    }

    public LocalDateTime getDataConsegna() {
        return dataConsegna;
    }

    public void setDataConsegna(LocalDateTime dataConsegna) {
        this.dataConsegna = dataConsegna;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

}
