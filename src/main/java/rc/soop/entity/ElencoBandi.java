package rc.soop.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * Entità JPA per la tabella elencobandi
 */
@Entity
@Table(name = "elencobandi")
public class ElencoBandi implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private Long id;

    @Column(name = "codBando")
    private String codBando; // chiave esterna

    @Column(columnDefinition = "TEXT")
    private String descrizione;

    // I campi varbinary vengono mappati come byte[]
    @Column(name = "dataApertura")
    private byte[] dataApertura;

    @Column(name = "dataFineRegistrazione")
    private byte[] dataFineRegistrazione;

    @Column(name = "datachiusura")
    private LocalDateTime dataChiusura;

    @Column(name = "attivo")
    private String attivo;

    @Column(name = "data")
    private Timestamp data;

    @Column(name = "datainizioclick")
    private LocalDateTime dataInizioClick;

    @Column(name = "datafineclick")
    private LocalDateTime dataFineClick;

    @Column(name = "html", columnDefinition = "LONGTEXT")
    private String html;

    @Column(name = "titolo")
    private String titolo;

    
    public ElencoBandi() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodBando() {
        return codBando;
    }

    public void setCodBando(String codBando) {
        this.codBando = codBando;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public byte[] getDataApertura() {
        return dataApertura;
    }

    public void setDataApertura(byte[] dataApertura) {
        this.dataApertura = dataApertura;
    }

    public byte[] getDataFineRegistrazione() {
        return dataFineRegistrazione;
    }

    public void setDataFineRegistrazione(byte[] dataFineRegistrazione) {
        this.dataFineRegistrazione = dataFineRegistrazione;
    }

    public LocalDateTime getDataChiusura() {
        return dataChiusura;
    }

    public void setDataChiusura(LocalDateTime dataChiusura) {
        this.dataChiusura = dataChiusura;
    }

    public String getAttivo() {
        return attivo;
    }

    public void setAttivo(String attivo) {
        this.attivo = attivo;
    }

    public Timestamp getData() {
        return data;
    }

    public void setData(Timestamp data) {
        this.data = data;
    }

    public LocalDateTime getDataInizioClick() {
        return dataInizioClick;
    }

    public void setDataInizioClick(LocalDateTime dataInizioClick) {
        this.dataInizioClick = dataInizioClick;
    }

    public LocalDateTime getDataFineClick() {
        return dataFineClick;
    }

    public void setDataFineClick(LocalDateTime dataFineClick) {
        this.dataFineClick = dataFineClick;
    }

    public String getHtml() {
        return html;
    }

    public void setHtml(String html) {
        this.html = html;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    // ------------------------------------------------------------
    // Utility per conversione dei byte[] -> LocalDateTime (se serve)
    // ------------------------------------------------------------
    public LocalDateTime getDataAperturaAsDate() {
        return decodeVarbinaryDate(dataApertura);
    }

    public LocalDateTime getDataFineRegistrazioneAsDate() {
        return decodeVarbinaryDate(dataFineRegistrazione);
    }

    private LocalDateTime decodeVarbinaryDate(byte[] bytes) {
        try {
            if (bytes == null) {
                return null;
            }
            String str = new String(bytes).trim();
            return LocalDateTime.parse(str.replace(" ", "T"));
        } catch (Exception ex) {
            System.err.println("Errore conversione data varbinary: " + ex.getMessage() + " (" + Arrays.toString(bytes) + ")");
            return null;
        }
    }
}
