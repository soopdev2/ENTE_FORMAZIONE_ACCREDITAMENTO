package rc.soop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import rc.soop.Enum.FirmaEnum;

/**
 *
 * @author raffaele
 */
@Entity
@Table(name = "docuserbandi")
public class Docuserbandi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codbando")
    private String codbando;

    private String username;
    private String codicedoc;
    private String stato;
    private String datacar;
    private String timestamp;
    private String tipodoc;
    private String note;
    private String stato_firma;

    @Enumerated(EnumType.STRING)
    private FirmaEnum tipo_firma;

    @Lob
    @Column(name = "path", columnDefinition = "LONGTEXT")
    private String path;

    public Docuserbandi(String codbando, String username, String codicedoc, String stato, String path, String datacar, String tipodoc, String note) {
        this.codbando = codbando;
        this.username = username;
        this.codicedoc = codicedoc;
        this.stato = stato;
        this.path = path;
        this.datacar = datacar;
        this.tipodoc = tipodoc;
        this.note = note;
    }

    public Docuserbandi(String codbando, String username, String codicedoc, String stato, String path, String datacar, String timestamp, String tipodoc, String note) {
        this.codbando = codbando;
        this.username = username;
        this.codicedoc = codicedoc;
        this.stato = stato;
        this.path = path;
        this.datacar = datacar;
        this.timestamp = timestamp;
        this.tipodoc = tipodoc;
        this.note = note;
    }

    public Docuserbandi(String codbando, String username, String codicedoc, String stato, String path, String datacar, String tipodoc, String note, String stato_firma, FirmaEnum tipo_firma) {
        this.codbando = codbando;
        this.username = username;
        this.codicedoc = codicedoc;
        this.stato = stato;
        this.path = path;
        this.datacar = datacar;
        this.tipodoc = tipodoc;
        this.note = note;
        this.stato_firma = stato_firma;
        this.tipo_firma = tipo_firma;
    }

    public Docuserbandi() {
    }

    public String getTipodoc() {
        return tipodoc;
    }

    public void setTipodoc(String tipodoc) {
        this.tipodoc = tipodoc;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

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

    public String getDatacar() {
        return datacar;
    }

    public void setDatacar(String datacar) {
        this.datacar = datacar;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStato_firma() {
        return stato_firma;
    }

    public void setStato_firma(String stato_firma) {
        this.stato_firma = stato_firma;
    }

    public FirmaEnum getTipo_firma() {
        return tipo_firma;
    }

    public void setTipo_firma(FirmaEnum tipo_firma) {
        this.tipo_firma = tipo_firma;
    }

}
