package rc.soop.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author raffaele
 */
@Entity
@Table(name = "docuserconvenzioni")
public class Docuserconvenzioni {

    private String sendMail = "0";

    @Id
    private String codbando;
    String username, codicedoc, stato, path, datacar, timestamp, tipodoc, note;

    public Docuserconvenzioni(String codbando, String username, String codicedoc, String stato, String path, String datacar, String tipodoc, String note, String sendMail) {
        this.codbando = codbando;
        this.username = username;
        this.codicedoc = codicedoc;
        this.stato = stato;
        this.path = path;
        this.datacar = datacar;
        this.tipodoc = tipodoc;
        this.note = note;
        this.sendMail = sendMail;
    }

    public Docuserconvenzioni(String codbando, String username, String codicedoc, String stato, String path, String datacar, String timestamp, String tipodoc, String note, String sendMail) {
        this.codbando = codbando;
        this.username = username;
        this.codicedoc = codicedoc;
        this.stato = stato;
        this.path = path;
        this.datacar = datacar;
        this.timestamp = timestamp;
        this.tipodoc = tipodoc;
        this.note = note;
        this.sendMail = sendMail;
    }

    public Docuserconvenzioni() {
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

    public String getSendMail() {
        return sendMail;
    }

    public void setSendMail(String sendMail) {
        this.sendMail = sendMail;
    }

}
