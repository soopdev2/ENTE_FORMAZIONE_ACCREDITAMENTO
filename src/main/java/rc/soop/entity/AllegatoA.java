/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package rc.soop.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.ArrayList;

/**
 *
 * @author srotella
 */
@Entity
@Table(name = "allegato_a")
public class AllegatoA {

    @Id
    private String username;

    String enteistituzionepubblica, associazione, ordineprofessionale, soggettoprivato, formazione;
    String regione1, iscrizione1, servizi, regione2, iscrizione2, ateco;
    String numaule;
    //AULA 1
    String indirizzo1, citta1, provincia1, regioneaula1, titolo1, estremi1, accreditamento1, responsabile1, mailresponsabile1, telresponsabile1, amministrativo1, mailamministrativo1, telamministrativo1;
    //AULA 2
    String indirizzo2, citta2, provincia2, regioneaula2, titolo2, estremi2, accreditamento2, responsabile2, mailresponsabile2, telresponsabile2, amministrativo2, mailamministrativo2, telamministrativo2;
    //AULA 3
    String indirizzo3, citta3, provincia3, regioneaula3, titolo3, estremi3, accreditamento3, responsabile3, mailresponsabile3, telresponsabile3, amministrativo3, mailamministrativo3, telamministrativo3;
    //AULA 4
    String indirizzo4, citta4, provincia4, regioneaula4, titolo4, estremi4, accreditamento4, responsabile4, mailresponsabile4, telresponsabile4, amministrativo4, mailamministrativo4, telamministrativo4;
    //AULA 5
    String indirizzo5, citta5, provincia5, regioneaula5, titolo5, estremi5, accreditamento5, responsabile5, mailresponsabile5, telresponsabile5, amministrativo5, mailamministrativo5, telamministrativo5;
    //ESPERIENZE
    String attivita, destinatari, finanziamento, committente, periodo;
    String attivita2, destinatari2, finanziamento2, committente2, periodo2;
    String attivita3, destinatari3, finanziamento3, committente3, periodo3;
    String attivita4, destinatari4, finanziamento4, committente4, periodo4;
    String attivita5, destinatari5, finanziamento5, committente5, periodo5;
    //PUNTO 3
    String noconsorzio, consorzio, nomeconsorzio;
    //PUNTO 4
    String pec;
    //PUNTO 5
    String numdocenti;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEnteistituzionepubblica() {
        return enteistituzionepubblica;
    }

    public void setEnteistituzionepubblica(String enteistituzionepubblica) {
        this.enteistituzionepubblica = enteistituzionepubblica;
    }

    public String getAssociazione() {
        return associazione;
    }

    public void setAssociazione(String associazione) {
        this.associazione = associazione;
    }

    public String getOrdineprofessionale() {
        return ordineprofessionale;
    }

    public void setOrdineprofessionale(String ordineprofessionale) {
        this.ordineprofessionale = ordineprofessionale;
    }

    public String getSoggettoprivato() {
        return soggettoprivato;
    }

    public void setSoggettoprivato(String soggettoprivato) {
        this.soggettoprivato = soggettoprivato;
    }

    public String getFormazione() {
        return formazione;
    }

    public void setFormazione(String formazione) {
        this.formazione = formazione;
    }

    public String getRegione1() {
        return regione1;
    }

    public void setRegione1(String regione1) {
        this.regione1 = regione1;
    }

    public String getIscrizione1() {
        return iscrizione1;
    }

    public void setIscrizione1(String iscrizione1) {
        this.iscrizione1 = iscrizione1;
    }

    public String getServizi() {
        return servizi;
    }

    public void setServizi(String servizi) {
        this.servizi = servizi;
    }

    public String getRegione2() {
        return regione2;
    }

    public void setRegione2(String regione2) {
        this.regione2 = regione2;
    }

    public String getIscrizione2() {
        return iscrizione2;
    }

    public void setIscrizione2(String iscrizione2) {
        this.iscrizione2 = iscrizione2;
    }

    public String getAteco() {
        return ateco;
    }

    public void setAteco(String ateco) {
        this.ateco = ateco;
    }

    public String getNumaule() {
        return numaule;
    }

    public void setNumaule(String numaule) {
        this.numaule = numaule;
    }

    public String getIndirizzo1() {
        return indirizzo1;
    }

    public void setIndirizzo1(String indirizzo1) {
        this.indirizzo1 = indirizzo1;
    }

    public String getCitta1() {
        return citta1;
    }

    public void setCitta1(String citta1) {
        this.citta1 = citta1;
    }

    public String getProvincia1() {
        return provincia1;
    }

    public void setProvincia1(String provincia1) {
        this.provincia1 = provincia1;
    }

    public String getRegioneaula1() {
        return regioneaula1;
    }

    public void setRegioneaula1(String regioneaula1) {
        this.regioneaula1 = regioneaula1;
    }

    public String getEstremi1() {
        return estremi1;
    }

    public void setEstremi1(String estremi1) {
        this.estremi1 = estremi1;
    }

    public String getAccreditamento1() {
        return accreditamento1;
    }

    public void setAccreditamento1(String accreditamento1) {
        this.accreditamento1 = accreditamento1;
    }

    public String getResponsabile1() {
        return responsabile1;
    }

    public void setResponsabile1(String responsabile1) {
        this.responsabile1 = responsabile1;
    }

    public String getMailresponsabile1() {
        return mailresponsabile1;
    }

    public void setMailresponsabile1(String mailresponsabile1) {
        this.mailresponsabile1 = mailresponsabile1;
    }

    public String getTelresponsabile1() {
        return telresponsabile1;
    }

    public void setTelresponsabile1(String telresponsabile1) {
        this.telresponsabile1 = telresponsabile1;
    }

    public String getAmministrativo1() {
        return amministrativo1;
    }

    public void setAmministrativo1(String amministrativo1) {
        this.amministrativo1 = amministrativo1;
    }

    public String getMailamministrativo1() {
        return mailamministrativo1;
    }

    public void setMailamministrativo1(String mailamministrativo1) {
        this.mailamministrativo1 = mailamministrativo1;
    }

    public String getTelamministrativo1() {
        return telamministrativo1;
    }

    public void setTelamministrativo1(String telamministrativo1) {
        this.telamministrativo1 = telamministrativo1;
    }

    public String getIndirizzo2() {
        return indirizzo2;
    }

    public void setIndirizzo2(String indirizzo2) {
        this.indirizzo2 = indirizzo2;
    }

    public String getCitta2() {
        return citta2;
    }

    public void setCitta2(String citta2) {
        this.citta2 = citta2;
    }

    public String getProvincia2() {
        return provincia2;
    }

    public void setProvincia2(String provincia2) {
        this.provincia2 = provincia2;
    }

    public String getRegioneaula2() {
        return regioneaula2;
    }

    public void setRegioneaula2(String regioneaula2) {
        this.regioneaula2 = regioneaula2;
    }

    public String getEstremi2() {
        return estremi2;
    }

    public void setEstremi2(String estremi2) {
        this.estremi2 = estremi2;
    }

    public String getAccreditamento2() {
        return accreditamento2;
    }

    public void setAccreditamento2(String accreditamento2) {
        this.accreditamento2 = accreditamento2;
    }

    public String getResponsabile2() {
        return responsabile2;
    }

    public void setResponsabile2(String responsabile2) {
        this.responsabile2 = responsabile2;
    }

    public String getMailresponsabile2() {
        return mailresponsabile2;
    }

    public void setMailresponsabile2(String mailresponsabile2) {
        this.mailresponsabile2 = mailresponsabile2;
    }

    public String getTelresponsabile2() {
        return telresponsabile2;
    }

    public void setTelresponsabile2(String telresponsabile2) {
        this.telresponsabile2 = telresponsabile2;
    }

    public String getAmministrativo2() {
        return amministrativo2;
    }

    public void setAmministrativo2(String amministrativo2) {
        this.amministrativo2 = amministrativo2;
    }

    public String getMailamministrativo2() {
        return mailamministrativo2;
    }

    public void setMailamministrativo2(String mailamministrativo2) {
        this.mailamministrativo2 = mailamministrativo2;
    }

    public String getTelamministrativo2() {
        return telamministrativo2;
    }

    public void setTelamministrativo2(String telamministrativo2) {
        this.telamministrativo2 = telamministrativo2;
    }

    public String getIndirizzo3() {
        return indirizzo3;
    }

    public void setIndirizzo3(String indirizzo3) {
        this.indirizzo3 = indirizzo3;
    }

    public String getCitta3() {
        return citta3;
    }

    public void setCitta3(String citta3) {
        this.citta3 = citta3;
    }

    public String getProvincia3() {
        return provincia3;
    }

    public void setProvincia3(String provincia3) {
        this.provincia3 = provincia3;
    }

    public String getRegioneaula3() {
        return regioneaula3;
    }

    public void setRegioneaula3(String regioneaula3) {
        this.regioneaula3 = regioneaula3;
    }

    public String getEstremi3() {
        return estremi3;
    }

    public void setEstremi3(String estremi3) {
        this.estremi3 = estremi3;
    }

    public String getAccreditamento3() {
        return accreditamento3;
    }

    public void setAccreditamento3(String accreditamento3) {
        this.accreditamento3 = accreditamento3;
    }

    public String getResponsabile3() {
        return responsabile3;
    }

    public void setResponsabile3(String responsabile3) {
        this.responsabile3 = responsabile3;
    }

    public String getMailresponsabile3() {
        return mailresponsabile3;
    }

    public void setMailresponsabile3(String mailresponsabile3) {
        this.mailresponsabile3 = mailresponsabile3;
    }

    public String getTelresponsabile3() {
        return telresponsabile3;
    }

    public void setTelresponsabile3(String telresponsabile3) {
        this.telresponsabile3 = telresponsabile3;
    }

    public String getAmministrativo3() {
        return amministrativo3;
    }

    public void setAmministrativo3(String amministrativo3) {
        this.amministrativo3 = amministrativo3;
    }

    public String getMailamministrativo3() {
        return mailamministrativo3;
    }

    public void setMailamministrativo3(String mailamministrativo3) {
        this.mailamministrativo3 = mailamministrativo3;
    }

    public String getTelamministrativo3() {
        return telamministrativo3;
    }

    public void setTelamministrativo3(String telamministrativo3) {
        this.telamministrativo3 = telamministrativo3;
    }

    public String getIndirizzo4() {
        return indirizzo4;
    }

    public void setIndirizzo4(String indirizzo4) {
        this.indirizzo4 = indirizzo4;
    }

    public String getCitta4() {
        return citta4;
    }

    public void setCitta4(String citta4) {
        this.citta4 = citta4;
    }

    public String getProvincia4() {
        return provincia4;
    }

    public void setProvincia4(String provincia4) {
        this.provincia4 = provincia4;
    }

    public String getRegioneaula4() {
        return regioneaula4;
    }

    public void setRegioneaula4(String regioneaula4) {
        this.regioneaula4 = regioneaula4;
    }

    public String getEstremi4() {
        return estremi4;
    }

    public void setEstremi4(String estremi4) {
        this.estremi4 = estremi4;
    }

    public String getAccreditamento4() {
        return accreditamento4;
    }

    public void setAccreditamento4(String accreditamento4) {
        this.accreditamento4 = accreditamento4;
    }

    public String getResponsabile4() {
        return responsabile4;
    }

    public void setResponsabile4(String responsabile4) {
        this.responsabile4 = responsabile4;
    }

    public String getMailresponsabile4() {
        return mailresponsabile4;
    }

    public void setMailresponsabile4(String mailresponsabile4) {
        this.mailresponsabile4 = mailresponsabile4;
    }

    public String getTelresponsabile4() {
        return telresponsabile4;
    }

    public void setTelresponsabile4(String telresponsabile4) {
        this.telresponsabile4 = telresponsabile4;
    }

    public String getAmministrativo4() {
        return amministrativo4;
    }

    public void setAmministrativo4(String amministrativo4) {
        this.amministrativo4 = amministrativo4;
    }

    public String getMailamministrativo4() {
        return mailamministrativo4;
    }

    public void setMailamministrativo4(String mailamministrativo4) {
        this.mailamministrativo4 = mailamministrativo4;
    }

    public String getTelamministrativo4() {
        return telamministrativo4;
    }

    public void setTelamministrativo4(String telamministrativo4) {
        this.telamministrativo4 = telamministrativo4;
    }

    public String getIndirizzo5() {
        return indirizzo5;
    }

    public void setIndirizzo5(String indirizzo5) {
        this.indirizzo5 = indirizzo5;
    }

    public String getCitta5() {
        return citta5;
    }

    public void setCitta5(String citta5) {
        this.citta5 = citta5;
    }

    public String getProvincia5() {
        return provincia5;
    }

    public void setProvincia5(String provincia5) {
        this.provincia5 = provincia5;
    }

    public String getRegioneaula5() {
        return regioneaula5;
    }

    public void setRegioneaula5(String regioneaula5) {
        this.regioneaula5 = regioneaula5;
    }

    public String getEstremi5() {
        return estremi5;
    }

    public void setEstremi5(String estremi5) {
        this.estremi5 = estremi5;
    }

    public String getAccreditamento5() {
        return accreditamento5;
    }

    public void setAccreditamento5(String accreditamento5) {
        this.accreditamento5 = accreditamento5;
    }

    public String getResponsabile5() {
        return responsabile5;
    }

    public void setResponsabile5(String responsabile5) {
        this.responsabile5 = responsabile5;
    }

    public String getMailresponsabile5() {
        return mailresponsabile5;
    }

    public void setMailresponsabile5(String mailresponsabile5) {
        this.mailresponsabile5 = mailresponsabile5;
    }

    public String getTelresponsabile5() {
        return telresponsabile5;
    }

    public void setTelresponsabile5(String telresponsabile5) {
        this.telresponsabile5 = telresponsabile5;
    }

    public String getAmministrativo5() {
        return amministrativo5;
    }

    public void setAmministrativo5(String amministrativo5) {
        this.amministrativo5 = amministrativo5;
    }

    public String getMailamministrativo5() {
        return mailamministrativo5;
    }

    public void setMailamministrativo5(String mailamministrativo5) {
        this.mailamministrativo5 = mailamministrativo5;
    }

    public String getTelamministrativo5() {
        return telamministrativo5;
    }

    public void setTelamministrativo5(String telamministrativo5) {
        this.telamministrativo5 = telamministrativo5;
    }

    public String getAttivita() {
        return attivita;
    }

    public void setAttivita(String attivita) {
        this.attivita = attivita;
    }

    public String getDestinatari() {
        return destinatari;
    }

    public void setDestinatari(String destinatari) {
        this.destinatari = destinatari;
    }

    public String getFinanziamento() {
        return finanziamento;
    }

    public void setFinanziamento(String finanziamento) {
        this.finanziamento = finanziamento;
    }

    public String getCommittente() {
        return committente;
    }

    public void setCommittente(String committente) {
        this.committente = committente;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getAttivita2() {
        return attivita2;
    }

    public void setAttivita2(String attivita2) {
        this.attivita2 = attivita2;
    }

    public String getDestinatari2() {
        return destinatari2;
    }

    public void setDestinatari2(String destinatari2) {
        this.destinatari2 = destinatari2;
    }

    public String getFinanziamento2() {
        return finanziamento2;
    }

    public void setFinanziamento2(String finanziamento2) {
        this.finanziamento2 = finanziamento2;
    }

    public String getCommittente2() {
        return committente2;
    }

    public void setCommittente2(String committente2) {
        this.committente2 = committente2;
    }

    public String getPeriodo2() {
        return periodo2;
    }

    public void setPeriodo2(String periodo2) {
        this.periodo2 = periodo2;
    }

    public String getAttivita3() {
        return attivita3;
    }

    public void setAttivita3(String attivita3) {
        this.attivita3 = attivita3;
    }

    public String getDestinatari3() {
        return destinatari3;
    }

    public void setDestinatari3(String destinatari3) {
        this.destinatari3 = destinatari3;
    }

    public String getFinanziamento3() {
        return finanziamento3;
    }

    public void setFinanziamento3(String finanziamento3) {
        this.finanziamento3 = finanziamento3;
    }

    public String getCommittente3() {
        return committente3;
    }

    public void setCommittente3(String committente3) {
        this.committente3 = committente3;
    }

    public String getPeriodo3() {
        return periodo3;
    }

    public void setPeriodo3(String periodo3) {
        this.periodo3 = periodo3;
    }

    public String getAttivita4() {
        return attivita4;
    }

    public void setAttivita4(String attivita4) {
        this.attivita4 = attivita4;
    }

    public String getDestinatari4() {
        return destinatari4;
    }

    public void setDestinatari4(String destinatari4) {
        this.destinatari4 = destinatari4;
    }

    public String getFinanziamento4() {
        return finanziamento4;
    }

    public void setFinanziamento4(String finanziamento4) {
        this.finanziamento4 = finanziamento4;
    }

    public String getCommittente4() {
        return committente4;
    }

    public void setCommittente4(String committente4) {
        this.committente4 = committente4;
    }

    public String getPeriodo4() {
        return periodo4;
    }

    public void setPeriodo4(String periodo4) {
        this.periodo4 = periodo4;
    }

    public String getAttivita5() {
        return attivita5;
    }

    public void setAttivita5(String attivita5) {
        this.attivita5 = attivita5;
    }

    public String getDestinatari5() {
        return destinatari5;
    }

    public void setDestinatari5(String destinatari5) {
        this.destinatari5 = destinatari5;
    }

    public String getFinanziamento5() {
        return finanziamento5;
    }

    public void setFinanziamento5(String finanziamento5) {
        this.finanziamento5 = finanziamento5;
    }

    public String getCommittente5() {
        return committente5;
    }

    public void setCommittente5(String committente5) {
        this.committente5 = committente5;
    }

    public String getPeriodo5() {
        return periodo5;
    }

    public void setPeriodo5(String periodo5) {
        this.periodo5 = periodo5;
    }

    public String getNoconsorzio() {
        return noconsorzio;
    }

    public void setNoconsorzio(String noconsorzio) {
        this.noconsorzio = noconsorzio;
    }

    public String getConsorzio() {
        return consorzio;
    }

    public void setConsorzio(String consorzio) {
        this.consorzio = consorzio;
    }

    public String getNomeconsorzio() {
        return nomeconsorzio;
    }

    public void setNomeconsorzio(String nomeconsorzio) {
        this.nomeconsorzio = nomeconsorzio;
    }

    public String getPec() {
        return pec;
    }

    public void setPec(String pec) {
        this.pec = pec;
    }

    public String getNumdocenti() {
        return numdocenti;
    }

    public void setNumdocenti(String numdocenti) {
        this.numdocenti = numdocenti;
    }

    public String getTitolo1() {
        return titolo1;
    }

    public void setTitolo1(String titolo1) {
        this.titolo1 = titolo1;
    }

    public String getTitolo2() {
        return titolo2;
    }

    public void setTitolo2(String titolo2) {
        this.titolo2 = titolo2;
    }

    public String getTitolo3() {
        return titolo3;
    }

    public void setTitolo3(String titolo3) {
        this.titolo3 = titolo3;
    }

    public String getTitolo4() {
        return titolo4;
    }

    public void setTitolo4(String titolo4) {
        this.titolo4 = titolo4;
    }

    public String getTitolo5() {
        return titolo5;
    }

    public void setTitolo5(String titolo5) {
        this.titolo5 = titolo5;
    }

// --- METODI DI SUPPORTO ---
    private String getNomeCitta(String codice, ArrayList<Comuni_rc> comuni_rc) {
        if (codice == null || codice.isEmpty()) {
            return "";
        }
        try {
            Comuni_rc c = comuni_rc.stream()
                    .filter(cc -> cc.getId() == Integer.parseInt(codice))
                    .findFirst().orElse(null);
            return c != null ? c.getNome() : codice;
        } catch (Exception e) {
            return codice;
        }
    }

    private String getNomeRegione(String codice, ArrayList<Comuni_rc> comuni_rc) {
        if (codice == null || codice.isEmpty()) {
            return "";
        }
        Comuni_rc c = comuni_rc.stream()
                .filter(cc -> cc.getCodiceregione().equals(codice))
                .findFirst().orElse(null);
        return c != null ? c.getRegione() : codice;
    }

    private String getNomeProvincia(String codice, ArrayList<Comuni_rc> comuni_rc) {
        if (codice == null || codice.isEmpty()) {
            return "";
        }
        Comuni_rc c = comuni_rc.stream()
                .filter(cc -> cc.getCodiceprovincia().equals(codice))
                .findFirst().orElse(null);
        return c != null ? c.getProvincia() : codice;
    }

    private String getDescrizione(String codice, ArrayList<Items> lista) {
        if (codice == null || codice.isEmpty()) {
            return "";
        }
        try {
            Items it = lista.stream()
                    .filter(i -> i.getCodice() == Integer.parseInt(codice))
                    .findFirst()
                    .orElse(new Items(codice, codice));
            return it.getDescrizione();
        } catch (Exception e) {
            return codice;
        }
    }

}
