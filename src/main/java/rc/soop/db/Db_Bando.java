
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package rc.soop.db;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.Table;
import jakarta.persistence.Tuple;
import jakarta.persistence.TupleElement;
import jakarta.persistence.TypedQuery;
import java.lang.reflect.Method;
import static rc.soop.action.ActionB.query_unitamisura_rc;
import static rc.soop.action.Constant.bando;
import static rc.soop.action.Constant.patternITA;
import static rc.soop.action.Constant.patternSql;
import static rc.soop.action.Constant.timestampITA;
import static rc.soop.action.Constant.timestampSQL;
import rc.soop.entity.AllegatoB;
import rc.soop.entity.AllegatoB1;
import rc.soop.entity.AllegatoB1_field;
import rc.soop.entity.AllegatoC2;
import rc.soop.entity.Ateco;
import rc.soop.entity.Comuni_rc;
import rc.soop.entity.Docbandi;
import rc.soop.entity.DocumentiDocente;
import rc.soop.entity.Docuserbandi;
import rc.soop.entity.Docuserconvenzioni;
import rc.soop.entity.Domandecomplete;
import rc.soop.entity.Faq;
import rc.soop.entity.Items;
import rc.soop.entity.Prov_rc;
import rc.soop.entity.Registrazione;
import rc.soop.entity.Reportistica;
import rc.soop.entity.UserBando;
import rc.soop.entity.UserValoriReg;
import rc.soop.entity.Fontifin_rc;
import rc.soop.entity.Attivita_rc;
import rc.soop.entity.Titolistudio_rc;
import rc.soop.entity.Qualificazione_rc;
import rc.soop.entity.Inquadramento_rc;
import rc.soop.entity.Disponibilita_rc;
import rc.soop.entity.Attivita_docenti_rc;
import rc.soop.servlet.HttpSessionCollector;
import static rc.soop.util.Utility.cp_toUTF;
import static rc.soop.util.Utility.estraiEccezione;
import static rc.soop.util.Utility.formatStringtoStringDate;
import static rc.soop.util.Utility.parseIntR;
import static rc.soop.util.Utility.randomP;
import static rc.soop.util.Utility.sanitizeInput;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.StringUtils.leftPad;
import static org.apache.commons.text.WordUtils.capitalize;
import static org.apache.commons.validator.routines.EmailValidator.getInstance;
import org.joda.time.DateTime;
import static org.joda.time.format.DateTimeFormat.forPattern;
import org.joda.time.format.DateTimeFormatter;
import org.mindrot.jbcrypt.BCrypt;
import rc.soop.entity.AllegatoA;
import rc.soop.entity.AnnullaDomande;
import rc.soop.entity.BandoSiciliaMcn;
import rc.soop.entity.ConvenzioniRoma;
import rc.soop.entity.ElencoBandi;
import rc.soop.entity.Nazioni_rc;
import rc.soop.entity.SessionId;
import rc.soop.entity.Tracking;
import rc.soop.util.EncryptionUtil;
import static rc.soop.util.Utility.connessioneDB;

/**
 * @author raffaele
 */
@Entity
@Table(name = "Db_Bando")
public class Db_Bando {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String curdate() {
        String out = new DateTime().toString("yyyy-MM-dd");
        try {
            String sql = "SELECT CURDATE()";
            Query query = connessioneDB.em.createNativeQuery(sql);
            Object result = query.getSingleResult();
            if (result != null) {
                out = result.toString();
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return out;
    }

    public boolean getDocumentoFirmato(String username) {
        try {

            String jpql = "SELECT d FROM Docuserbandi d WHERE d.username = :username AND d.tipodoc = PDF_RIEP ";
            TypedQuery<Docuserbandi> query = connessioneDB.em.createQuery(jpql, Docuserbandi.class);
            query.setParameter(1, username);

            List<Docuserbandi> results = query.getResultList();
            if (!results.isEmpty()) {
                for (Docuserbandi d : results) {
                    if (d.getStato().equals("1") || d.getStato().equals("2")) {
                        return true;
                    } else {
                        return false;
                    }
                }
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public Docuserbandi getDocumentoFirmato2(String username) {
        try {

            String jpql = "SELECT d FROM Docuserbandi d "
                    + "WHERE d.username = :username "
                    + "AND d.codicedoc = 'PDF_RIEP' "
                    + "AND d.tipodoc = 'pdf_riepilogativo'";

            TypedQuery<Docuserbandi> query = connessioneDB.em.createQuery(jpql, Docuserbandi.class);
            query.setParameter("username", username);

            List<Docuserbandi> results = query.getResultList();
            System.out.println("results " + results.toString());
            if (!results.isEmpty()) {
                System.out.println("result 0 " + results.get(0));
                return results.get(0);
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return null;
    }

    public boolean bandoAttivoRaf(String cod) {
        boolean out = false;
        try {
            String jpql = "SELECT e FROM ElencoBandi e WHERE e.codBando = :cod AND e.attivo = :attivo";
            TypedQuery<ElencoBandi> query = connessioneDB.em.createQuery(jpql, ElencoBandi.class);
            query.setParameter("cod", cod);
            query.setParameter("attivo", "SI");

            List<ElencoBandi> results = query.getResultList();

            if (!results.isEmpty()) {
                ElencoBandi bando = results.get(0);

                LocalDateTime apertura = bando.getDataAperturaAsDate();
                LocalDateTime fineReg = bando.getDataFineRegistrazioneAsDate();
                LocalDateTime now = LocalDateTime.now();

                if (apertura != null && fineReg != null
                        && (now.isAfter(apertura) && now.isBefore(fineReg))) {
                    out = true;
                } else if (fineReg != null && now.isEqual(fineReg)) {
                    out = true;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return out;
    }

    public String curtime() {
        String out = "";
        try {
            Query query = connessioneDB.em.createNativeQuery("SELECT NOW()");
            Object result = query.getSingleResult();
            if (result != null) {
                out = result.toString().replace("'", "''");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public List<Registrazione> listaCampiReg(String cod, String table) {
        List<Registrazione> li = new ArrayList<>();
        try {
            String sql = "SELECT * FROM " + table
                    + " WHERE codbando = ? AND visibile = ? ORDER BY ordinamento, etichetta";
            Query query = connessioneDB.em.createNativeQuery(sql);
            query.setParameter(1, cod);
            query.setParameter(2, "SI");
            @SuppressWarnings("unchecked")
            List<Object[]> results = query.getResultList();
            for (Object[] row : results) {
                Registrazione reg = new Registrazione(
                        row[0] != null ? row[0].toString() : null,
                        row[1] != null ? row[1].toString().toUpperCase() : null,
                        row[2] != null ? row[2].toString() : null,
                        row[3] != null ? row[3].toString() : null,
                        row[4] != null ? row[4].toString() : null,
                        row[5] != null ? row[5].toString() : null,
                        row[6] != null ? row[6].toString() : null,
                        row[7] != null ? Integer.parseInt(row[7].toString()) : 0,
                        row[8] != null ? row[8].toString() : null,
                        row[9] != null ? row[9].toString() : null,
                        row[10] != null ? row[10].toString() : null
                );
                li.add(reg);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return li;
    }

    public List<String[]> getAllProvince() {
        List<String[]> val = new ArrayList<>();
        try {
            String sql = "SELECT id, descrizione, sigla FROM province ORDER BY descrizione";
            Query query = connessioneDB.em.createNativeQuery(sql);

            @SuppressWarnings("unchecked")
            List<Object[]> results = query.getResultList();

            for (Object[] row : results) {
                String[] v1 = {
                    String.valueOf(row[0]),
                    row[1] + " (" + row[2] + ")"
                };
                val.add(v1);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public List<String[]> occupazione() {
        List<String[]> val = new ArrayList<>();
        try {
            String sql = "SELECT * FROM occupazione";

            @SuppressWarnings("unchecked")
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object[] row : results) {
                String id = row[0] != null ? row[0].toString() : "";
                String descrizione = row[1] != null ? row[1].toString() : "";
                val.add(new String[]{id, descrizione});
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public List<Items> getTipoDoc() {
        List<Items> val = new ArrayList<>();
        try {
            String sql = "SELECT * FROM doc_validi ORDER BY descrizione";

            @SuppressWarnings("unchecked")
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object[] row : results) {
                String id = row[0] != null ? row[0].toString() : "";
                String descrizione = row[1] != null ? row[1].toString().toUpperCase() : "";
                val.add(new Items(id, descrizione));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public String getHTMLBando(String cod) {
        String out = "Descrizione non disponibile.";
        try {
            String sql = "SELECT html FROM ElencoBandi WHERE codBando = ?";

            Object result = connessioneDB.em.createNativeQuery(sql)
                    .setParameter(1, cod)
                    .getSingleResult();

            if (result != null) {
                out = result.toString();
            }

        } catch (NoResultException e) {

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public String getDescrizioneBando(String cod) {
        String out = "Descrizione non disponibile.";
        try {
            String sql = "SELECT descrizione FROM ElencoBandi WHERE codBando = ?";

            Object result = connessioneDB.em.createNativeQuery(sql)
                    .setParameter(1, cod)
                    .getSingleResult();

            if (result != null) {
                out = cp_toUTF(result.toString());
            }

        } catch (NoResultException e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public String getDescrizioneAltroAll(String cod) {
        String out = "Descrizione non disponibile.";
        try {
            String jpql = "SELECT t.descrizione FROM TipiAll t WHERE t.id = :cod";
            List<String> result = connessioneDB.em.createQuery(jpql, String.class)
                    .setParameter("cod", cod)
                    .getResultList();
            if (!result.isEmpty()) {
                out = result.get(0);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public String descr_bandoaperto(String cod) {
        String out = "";
        try {
            String jpql = "SELECT b.dataChiusura FROM ElencoBandi b WHERE b.codBando = :cod";
            List<String> result = connessioneDB.em.createQuery(jpql, String.class)
                    .setParameter("cod", cod)
                    .getResultList();
            if (!result.isEmpty() && result.get(0) != null) {
                String dat = result.get(0).split("\\.")[0];
                DateTimeFormatter fmt = forPattern("yyyy-MM-dd HH:mm:ss");
                DateTime dtout = fmt.parseDateTime(dat);

                out = "L'accreditamento a questo bando è attivo fino alle ore "
                        + dtout.toString("HH:mm:ss")
                        + " del " + dtout.toString("dd/MM/yyyy") + ".";
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ElencoBandi descr_bandochiuso(String cod) {
        ElencoBandi bando = null;
        try {
            bando = connessioneDB.em.createQuery(
                    "SELECT e FROM ElencoBandi e WHERE e.codBando = :cod", ElencoBandi.class)
                    .setParameter("cod", cod)
                    .getSingleResult();
        } catch (NoResultException e) {
            // Nessun risultato trovato
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return bando;
    }

    public String getScadenzaBando(String cod) {
        String out = "Descrizione non disponibile.";

        try {
            String jpql = "SELECT b.dataChiusura FROM ElencoBandi b WHERE b.codBando = :cod";

            List<java.time.LocalDateTime> result = connessioneDB.em.createQuery(jpql, java.time.LocalDateTime.class)
                    .setParameter("cod", cod)
                    .getResultList();

            if (!result.isEmpty() && result.get(0) != null) {
                java.time.LocalDateTime scadenza = result.get(0);

                java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                out = scadenza.format(formatter);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public String getInizioBando(String cod) {
        String out = "Descrizione non disponibile.";
        try {
            String jpql = "SELECT b.dataapertura FROM ElencoBandi b WHERE b.codBando = :cod";
            List<String> result = connessioneDB.em.createQuery(jpql, String.class)
                    .setParameter("cod", cod)
                    .getResultList();
            if (!result.isEmpty() && result.get(0) != null) {
                out = result.get(0);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public boolean isPresenteUsername(String username) {
        boolean out = false;
        try {
            String jpql = "SELECT COUNT(u) FROM UserBando u WHERE u.username = :username";
            Long count = connessioneDB.em.createQuery(jpql, Long.class)
                    .setParameter("username", username)
                    .getSingleResult();
            out = count != null && count > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public boolean notaIsPresente(String bandorif, String username, String nota) {
        boolean out = false;
        try {
            String jpql = "SELECT d.note FROM Docuserbandi d "
                    + "WHERE d.codbando = :bandorif AND d.username = :username AND d.codicedoc = :codicedoc";
            List<String> results = connessioneDB.em.createQuery(jpql, String.class)
                    .setParameter("bandorif", bandorif)
                    .setParameter("username", username)
                    .setParameter("codicedoc", "ALTR")
                    .getResultList();

            for (String existingNota : results) {
                if (existingNota != null && nota.trim().equals(existingNota.trim())) {
                    out = true;
                    break;
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public boolean isDomandaPresente(String bandorif, String username) {
        boolean out = false;
        try {
            String jpql = "SELECT COUNT(d) FROM Domandecomplete d WHERE d.codbando = :bandorif AND d.username = :username";
            Long count = connessioneDB.em.createQuery(jpql, Long.class)
                    .setParameter("bandorif", bandorif)
                    .setParameter("username", username)
                    .getSingleResult();
            out = count != null && count > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public boolean insertUserReg(UserBando ub) {
        try {
            connessioneDB.em.getTransaction().begin();
            connessioneDB.em.persist(ub);
            connessioneDB.em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            connessioneDB.em.getTransaction().rollback();
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public int insertUserRegistration(ArrayList<UserValoriReg> liout) {
        int x = 0;
        for (UserValoriReg uvr : liout) {
            try {
                uvr.setTimestamp(uvr.getDatareg());
                connessioneDB.em.persist(uvr);
                x++;
            } catch (Exception ex) {
                insertTracking("ERROR SYSTEM", estraiEccezione(ex) + " - ENTITY: " + uvr.toString());
                return 0;
            }
        }
        return x;
    }

    public boolean esisteAllegatoA(String username) {
        boolean out = false;
        try {
            String jpql = "SELECT COUNT(a) FROM AllegatoA a WHERE a.username = :username";
            Long count = connessioneDB.em.createQuery(jpql, Long.class)
                    .setParameter("username", username)
                    .getSingleResult();
            out = count != null && count > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public boolean esisteAllegatoB(String username) {
        try {
            String jpql = "SELECT COUNT(a) FROM AllegatoB a WHERE a.username = :username";
            Long count = connessioneDB.em.createQuery(jpql, Long.class)
                    .setParameter("username", username)
                    .getSingleResult();
            return count != null && count > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public boolean esisteAllegatoC2(String username) {
        try {
            String jpql = "SELECT COUNT(a) FROM AllegatoC2 a WHERE a.username = :username";
            Long count = connessioneDB.em.createQuery(jpql, Long.class)
                    .setParameter("username", username)
                    .getSingleResult();
            return count != null && count > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public boolean esisteAllegatoB1(String username) {
        try {
            String jpql = "SELECT COUNT(a.idAllegatoB1) FROM AllegatoB1 a WHERE a.username = :username";
            Long count = connessioneDB.em.createQuery(jpql, Long.class)
                    .setParameter("username", username)
                    .getSingleResult();

            if (count != null && count > 0) {
                int countInt = count.intValue();
                int docentiCount = getDocentiAllegatoA(username);
                return countInt == docentiCount;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public boolean esisteAllegatoB1Field(String username, int iddocente) {
        try {
            String jpql = "SELECT COUNT(a) FROM AllegatoB1Field a WHERE a.username = :username AND a.iddocente = :iddocente";
            Long count = connessioneDB.em.createQuery(jpql, Long.class)
                    .setParameter("username", username)
                    .setParameter("iddocente", iddocente)
                    .getSingleResult();
            return count != null && count > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public boolean remdatiAllegatoA(String username) {
        try {
            AllegatoA allegatoA = findAllegatoAByUsername(username);
            if (allegatoA != null) {
                try {
                    connessioneDB.em.getTransaction().begin();
                    connessioneDB.em.remove(allegatoA);
                    connessioneDB.em.getTransaction().commit();
                    return true;
                } catch (Exception e) {
                    connessioneDB.em.getTransaction().rollback();
                    insertTracking("ERROR SYSTEM", estraiEccezione(e));
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
            return false;
        }
        return false;
    }

    public AllegatoA findAllegatoAByUsername(String username) {
        try {
            TypedQuery<AllegatoA> query = connessioneDB.em.createQuery("SELECT * FROM AllegatoA a WHERE a.username:username", AllegatoA.class)
                    .setParameter("username", username);
            if (!query.getResultList().isEmpty()) {
                return query.getResultList().get(0);
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return null;
    }

    public boolean remdatiAllegatoB(String username) {
        try {
            AllegatoB allegatoB = findAllegatoBByUsername(username);
            if (allegatoB != null) {
                try {
                    connessioneDB.em.getTransaction().begin();
                    connessioneDB.em.remove(allegatoB);
                    connessioneDB.em.getTransaction().commit();
                    return true;
                } catch (Exception e) {
                    connessioneDB.em.getTransaction().rollback();
                    insertTracking("ERROR SYSTEM", estraiEccezione(e));
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
            return false;
        }
        return false;
    }

    public AllegatoB findAllegatoBByUsername(String username) {
        try {
            TypedQuery<AllegatoB> query = connessioneDB.em.createQuery("SELECT * FROM AllegatoB a WHERE a.username:username", AllegatoB.class)
                    .setParameter("username", username);
            if (!query.getResultList().isEmpty()) {
                return query.getResultList().get(0);
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return null;
    }

    public AllegatoC2 findAllegatoC2ByUsername(String username) {
        try {
            TypedQuery<AllegatoC2> query = connessioneDB.em.createQuery("SELECT * FROM AllegatoC2 a WHERE a.username:username", AllegatoC2.class)
                    .setParameter("username", username);
            if (!query.getResultList().isEmpty()) {
                return query.getResultList().get(0);
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return null;
    }

    public boolean remdatiAllegatoC2(String username) {
        try {
            AllegatoC2 allegatoC2 = findAllegatoC2ByUsername(username);
            if (allegatoC2 != null) {
                try {
                    connessioneDB.em.getTransaction().begin();
                    connessioneDB.em.remove(allegatoC2);
                    connessioneDB.em.getTransaction().commit();
                    return true;
                } catch (Exception e) {
                    connessioneDB.em.getTransaction().rollback();
                    insertTracking("ERROR SYSTEM", estraiEccezione(e));
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
            return false;
        }
        return false;
    }

    public boolean esisteusrnamedomande(String username) {
        try {
            String jpql = "SELECT COUNT(b) FROM BandoSiciliaMcn b WHERE b.username = :username";
            Long count = connessioneDB.em.createQuery(jpql, Long.class)
                    .setParameter("username", username)
                    .getSingleResult();
            return count != null && count > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public boolean deletebando(String username) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            String jpqlSelect = "SELECT b FROM BandoSiciliaMcn b WHERE b.username = :username";

            TypedQuery<BandoSiciliaMcn> query = connessioneDB.em.createQuery(jpqlSelect, BandoSiciliaMcn.class)
                    .setParameter("username", username);

            List<BandoSiciliaMcn> bandi = query.getResultList();

            if (!bandi.isEmpty()) {
                for (BandoSiciliaMcn bando : bandi) {
                    connessioneDB.em.remove(bando);
                }

                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }

            return success;

        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public String changeUserPassword(String user) {
        try {
            String jpql = "SELECT u FROM User u WHERE u.username = :username";
            UserBando foundUser = connessioneDB.em.createQuery(jpql, UserBando.class)
                    .setParameter("username", user)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);

            if (foundUser != null && getInstance().isValid(foundUser.getMail())) {

                String pass = randomP();
                String passHashed = BCrypt.hashpw(pass, BCrypt.gensalt());

                connessioneDB.em.getTransaction().begin();
                foundUser.setPassword(passHashed);
                connessioneDB.em.merge(foundUser);
                connessioneDB.em.getTransaction().commit();

                return pass;
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
            try {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            } catch (Exception rollbackEx) {
                insertTracking("ERROR SYSTEM", estraiEccezione(rollbackEx));
            }
        }
        return null;
    }

    public UserBando getUser(String user) {
        try {
            String jpql = "SELECT u FROM UserBando u WHERE u.username = :username";
            UserBando foundUser = connessioneDB.em.createQuery(jpql, UserBando.class)
                    .setParameter("username", user)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);

            if (foundUser != null) {
                String tipo = foundUser.getTipo();
                String bando = foundUser.getCodiceBando();

                if ("1".equals(tipo)) {
                    return foundUser;
                } else {
                    boolean att = bandoAttivoRaf(bando);
                    if (att) {
                        return foundUser;
                    }
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return null;
    }

    public UserBando getUserByUsername(String user) {
        try {
            String jpql = "SELECT u FROM UserBando u WHERE u.username = :username";
            UserBando foundUser = connessioneDB.em.createQuery(jpql, UserBando.class)
                    .setParameter("username", user)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);

            if (foundUser != null) {
                return foundUser;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return null;
    }

    public UserBando getUserById(Long id) {
        try {
            String jpql = "SELECT u FROM UserBando u WHERE u.id = :id";
            UserBando foundUser = connessioneDB.em.createQuery(jpql, UserBando.class)
                    .setParameter("id", id)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);

            if (foundUser != null) {
                return foundUser;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return null;
    }

    public UserBando getUser(String user, String codice_fiscale, String password) {
        try {

            String jpql = "SELECT u FROM UserBando u WHERE u.username = :username AND u.cf= :codice_fiscale";
            UserBando ub = connessioneDB.em.createQuery(jpql, UserBando.class)
                    .setParameter("username", user)
                    .setParameter("codice_fiscale", codice_fiscale)
                    .getSingleResult();

            if (ub != null) {
                String dbPassword = ub.getPassword();

                if (BCrypt.checkpw(password, dbPassword)) {
                    String tipo = ub.getTipo();
                    String bando = EncryptionUtil.decrypt(ub.getCodiceBando());

                    if ("1".equals(tipo)) {
                        return ub;
                    } else {
                        boolean att = bandoAttivoRaf(bando);
                        if (att) {
                            return ub;
                        }
                    }
                } else {
                    insertTracking("ERROR SYSTEM", "PASSWORD ERRATA");
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return null;
    }

    public String getSiNo(String username) {
        String sino = "";
        try {
            String jpql = "SELECT u.valore FROM UserValoriReg u WHERE u.campo = :campo AND u.username = :username";
            sino
                    = connessioneDB.em.createQuery(jpql, String.class
                    )
                            .setParameter("campo", "accreditato")
                            .setParameter("username", username)
                            .getResultStream()
                            .findFirst()
                            .orElse("");
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return sino;
    }

    public String getTipoSoggetto(String username) {
        String tipo = "";
        try {
            String sql = "SELECT * FROM AllegatoA WHERE username = :username";
            Object result = connessioneDB.em.createNativeQuery(sql, AllegatoA.class
            )
                    .setParameter("username", username)
                    .getSingleResult();

            if (result != null) {
                Tuple row = (Tuple) result;
                if ("SI".equals(row.get("soggettosingolo"))) {
                    tipo = "soggettosingolo";
                } else if ("SI".equals(row.get("costituenda"))) {
                    tipo = "costituenda";
                } else if ("SI".equals(row.get("costituita"))) {
                    tipo = "costituita";
                } else if ("SI".equals(row.get("rete"))) {
                    tipo = "rete";
                } else if ("SI".equals(row.get("consorzio"))) {
                    tipo = "consorzio";
                }
            }
        } catch (NoResultException e) {

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return tipo;
    }

    public boolean esisteUserMail(String user, String mail) {
        boolean out = false;
        try {
            String jpql = "SELECT u FROM Users u WHERE u.username = :username AND u.mail = :mail AND u.stato = :stato";
            List<?> results = connessioneDB.em.createQuery(jpql)
                    .setParameter("username", user)
                    .setParameter("mail", mail)
                    .setParameter("stato", "1")
                    .getResultList();
            out = !results.isEmpty();
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public boolean cambiaValoreUser(String username, String field, String value) {
        boolean success = false;

        // Lista dei campi ammessi (ESSENZIALE per la sicurezza e la reflection)
        // Aggiungi qui tutti i campi dell'entità User che vuoi rendere aggiornabili.
        List<String> allowedFields = Arrays.asList("mail", "stato", "nome", "cognome");

        if (!allowedFields.contains(field)) {
            insertTracking("ERROR SYSTEM", "Tentativo di aggiornare campo non permesso: " + field);
            return false;
        }

        try {
            connessioneDB.em.getTransaction().begin();

            TypedQuery<UserBando> query = connessioneDB.em.createQuery("SELECT u FROM User u WHERE u.username = :username", UserBando.class
            )
                    .setParameter("username", username);

            List<UserBando> userList = query.getResultList();

            if (!userList.isEmpty()) {
                UserBando user = userList.get(0);

                String capitalizedField = field.substring(0, 1).toUpperCase() + field.substring(1);
                String setterName = "set" + capitalizedField;

                Method setter = UserBando.class
                        .getMethod(setterName, String.class
                        );

                setter.invoke(user, value);

                connessioneDB.em.merge(user);

                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }

            return success;

        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public ArrayList<String[]> listaCodDocRichiestiBando(String cod) {
        ArrayList<String[]> val = new ArrayList<>();
        try {
            String jpql = "SELECT d.codicedoc, d.titolo FROM Docbandi d WHERE d.codbando = :codbando";
            List<Object[]> results = connessioneDB.em.createQuery(jpql)
                    .setParameter("codbando", cod)
                    .getResultList();

            for (Object[] row : results) {
                String[] out = {(String) row[0], (String) row[1]};
                val.add(out);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public ArrayList<Docbandi> listaDocRichiestiBando(String cod) {
        ArrayList<Docbandi> val = new ArrayList<>();
        try {
            String jpql = "SELECT d FROM Docbandi d WHERE d.codbando = :codbando ORDER BY d.ordinamento, d.codicedoc";
            List<Docbandi> results = connessioneDB.em.createQuery(jpql, Docbandi.class
            )
                    .setParameter("codbando", cod)
                    .getResultList();
            val.addAll(results);
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public ArrayList<Docbandi> listaDocRichiestiBando2(String cod, String username) {
        ArrayList<Docbandi> val = new ArrayList<>();
        List<String> codiciAmmessi = Arrays.asList("NEW_1", "NEW_2", "NEW_3");
        UserBando ub = getUserByUsername(username);

        try {
            String jpql = "SELECT d FROM Docbandi d "
                    + "WHERE d.codbando = :codbando "
                    + "AND d.codicedoc IN :codici "
                    + "ORDER BY d.ordinamento, d.codicedoc";

            List<Docbandi> results = connessioneDB.em.createQuery(jpql, Docbandi.class)
                    .setParameter("codbando", cod)
                    .setParameter("codici", codiciAmmessi)
                    .getResultList();

            for (Docbandi d : results) {
                if (ub.getSpid().equals("SI") && d.getSpid().equals("SI")) {
                    if (d.getSpid().equals("NO")) {
                        val.add(d);
                    }
                } else {
                    val.add(d);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return val;
    }

    public ArrayList<Docuserbandi> listaDocUserBando_nofilemcn(String cod, String username) {
        ArrayList<Docuserbandi> val = new ArrayList<>();
        try {
            String jpql = "SELECT d FROM Docuserbandi d WHERE d.codbando = :codbando AND d.username = :username AND d.stato = :stato AND d.codicedoc <> :excludedCodice";
            List<Docuserbandi> results = connessioneDB.em.createQuery(jpql, Docuserbandi.class
            )
                    .setParameter("codbando", cod)
                    .setParameter("username", username)
                    .setParameter("stato", "1")
                    .setParameter("excludedCodice", "RALL")
                    .getResultList();
            val.addAll(results);
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public ArrayList<Docuserbandi> listaDocUserBandoNocontent(String cod, String username) {
        ArrayList<Docuserbandi> val = new ArrayList<>();
        try {
            String jpql = "SELECT d.codicedoc, d.datacar, d.timestamp, d.tipodoc, d.note "
                    + "FROM Docuserbandi d WHERE d.codbando = :codbando AND d.username = :username AND d.stato = :stato ORDER BY d.datacar";
            List<Object[]> results = connessioneDB.em.createQuery(jpql)
                    .setParameter("codbando", cod)
                    .setParameter("username", username)
                    .setParameter("stato", "1")
                    .getResultList();
            for (Object[] row : results) {
                Docuserbandi db = new Docuserbandi(
                        cod,
                        username,
                        (String) row[0], // codicedoc
                        "1", // stato fisso
                        "-", // costante
                        (String) row[1], // datacar
                        (String) row[2], // timestamp
                        (String) row[3], // tipodoc
                        (String) row[4] // note
                );
                val.add(db);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public List<Docuserbandi> listaDocUserBando(String cod, String username) {
        List<Docuserbandi> val = new ArrayList<>();
        try {
            String jpql = "SELECT d FROM Docuserbandi d WHERE d.codbando = :cod AND d.username = :username AND d.stato = :stato ORDER BY d.datacar";
            val
                    = connessioneDB.em.createQuery(jpql, Docuserbandi.class
                    )
                            .setParameter("cod", cod)
                            .setParameter("username", username)
                            .setParameter("stato", "1")
                            .getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public List<Docuserbandi> listaDocUserBando(String cod, String username, String coddoc) {
        List<Docuserbandi> val = new ArrayList<>();
        try {
            String jpql = "SELECT d FROM Docuserbandi d WHERE d.codbando = :cod AND d.username = :username AND d.stato = :stato AND d.codicedoc = :coddoc ORDER BY d.datacar";
            val
                    = connessioneDB.em.createQuery(jpql, Docuserbandi.class
                    )
                            .setParameter("cod", cod)
                            .setParameter("username", username)
                            .setParameter("stato", "1")
                            .setParameter("coddoc", coddoc)
                            .getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public Docuserbandi docUserBando(String cod, String username, String codicedoc, String tipologia, String note) {
        Docuserbandi dub = null;
        try {
            String jpql = "SELECT d FROM Docuserbandi d WHERE d.codbando = :cod "
                    + "AND d.username = :username "
                    + "AND d.codicedoc = :codicedoc "
                    + "AND d.stato = :stato "
                    + "AND d.tipodoc = :tipologia "
                    + "AND d.note = :note "
                    + "ORDER BY d.datacar";

            List<Docuserbandi> results = connessioneDB.em.createQuery(jpql, Docuserbandi.class
            )
                    .setParameter("cod", cod)
                    .setParameter("username", username)
                    .setParameter("codicedoc", codicedoc)
                    .setParameter("stato", "1")
                    .setParameter("tipologia", tipologia)
                    .setParameter("note", note)
                    .getResultList();

            if (!results.isEmpty()) {
                dub = results.get(0);  // Prendi il primo risultato
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return dub;
    }

    public String nome_cognome_user(String username) {
        StringBuilder out = new StringBuilder();
        try {
            String jpql = "SELECT u.valore FROM UserValoriReg u "
                    + "WHERE u.username = :username "
                    + "AND (u.campo = 'nome' OR u.campo = 'cognome') "
                    + "ORDER BY u.campo";

            List<String> results = connessioneDB.em.createQuery(jpql, String.class
            )
                    .setParameter("username", username)
                    .getResultList();

            for (String val : results) {
                out.append(val.toLowerCase()).append(" ");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }

        return capitalize(out.toString().trim());
    }

    public ArrayList<UserValoriReg> listaValoriUserbandoCONV(String cod, String username) {
        ArrayList<UserValoriReg> li = new ArrayList<>();
        try {
            ArrayList<Comuni_rc> comuni_rc = query_comuni_rc();
            List<Items> tipo_doc = getTipoDoc();

            String sql = "SELECT * FROM usersvalori WHERE codbando = '" + cod + "' AND username = '" + username + "' ORDER BY campo";
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object[] row : results) {
                String campo = (String) row[2];  // assuming 'campo' is the 3rd column
                String valore = ((String) row[3]).toUpperCase().trim(); // 'valore'
                String valore1 = valore;

                switch (campo) {
                    case "comunecciaa":
                    case "sedecomune":
                        if (!valore.isEmpty()) {
                            Comuni_rc c0 = comuni_rc.stream()
                                    .filter(c -> c.getId() == parseIntR(valore))
                                    .findAny().orElse(null);
                            if (c0 != null) {
                                valore1 = c0.getNome();
                            }
                        }
                        break;
                    case "regccciaa":
                    case "sederegione":
                        if (!valore.isEmpty()) {
                            Comuni_rc c0 = comuni_rc.stream()
                                    .filter(c -> c.getCodiceregione().equals(valore))
                                    .findAny().orElse(null);
                            if (c0 != null) {
                                valore1 = c0.getRegione();
                            }
                        }
                        break;
                    case "tipdoc1":
                        if (!valore.isEmpty()) {
                            Items it1 = tipo_doc.stream()
                                    .filter(c -> c.getCod().equals(valore))
                                    .findAny()
                                    .orElse(new Items(valore, valore));
                            valore1 = it1.getDescrizione();
                        }
                        break;
                    case "proccciaa":
                        if (!valore.isEmpty()) {
                            Comuni_rc c0 = comuni_rc.stream()
                                    .filter(c -> c.getCodiceprovincia().equals(valore))
                                    .findAny().orElse(null);
                            if (c0 != null) {
                                valore1 = c0.getProvincia();
                            }
                        }
                        break;
                    default:
                        break;
                }

                UserValoriReg reg = new UserValoriReg(
                        (String) row[0], (String) row[1], campo,
                        valore1, (String) row[4], (String) row[5]
                );
                li.add(reg);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return li;
    }

    public ArrayList<UserValoriReg> listaValoriUserbando(String cod, String username) {
        ArrayList<UserValoriReg> li = new ArrayList<>();
        try {
            ArrayList<Comuni_rc> comuni_rc = query_comuni_rc();
            List<Items> tipo_doc = getTipoDoc();

            // Query nativa
            String sql = "SELECT * FROM usersvalori WHERE codbando = :cod AND username = :username ORDER BY campo";
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql)
                    .setParameter("cod", cod)
                    .setParameter("username", username)
                    .getResultList();

            for (Object[] row : results) {
                String campo = (String) row[2];
                String valore = ((String) row[3]).toUpperCase().trim();
                String valore1 = valore;

                switch (campo) {
                    case "comunecciaa":
                    case "sedecomune":
                        if (!valore.isEmpty()) {
                            Comuni_rc c0 = comuni_rc.stream()
                                    .filter(c -> c.getId() == parseIntR(valore))
                                    .findAny().orElse(null);
                            if (c0 != null) {
                                valore1 = c0.getNome();
                            }
                        }
                        break;
                    case "regccciaa":
                    case "sederegione":
                        if (!valore.isEmpty()) {
                            Comuni_rc c0 = comuni_rc.stream()
                                    .filter(c -> c.getCodiceregione().equals(valore))
                                    .findAny().orElse(null);
                            if (c0 != null) {
                                valore1 = c0.getRegione();
                            }
                        }
                        break;
                    case "tipdoc1":
                        if (!valore.isEmpty()) {
                            Items it1 = tipo_doc.stream()
                                    .filter(c -> c.getCod().equals(valore))
                                    .findAny()
                                    .orElse(new Items(valore, valore));
                            valore1 = it1.getDescrizione();
                        }
                        break;
                    case "sedeprov":
                    case "proccciaa":
                        if (!valore.isEmpty()) {
                            Comuni_rc c0 = comuni_rc.stream()
                                    .filter(c -> c.getCodiceprovincia().equals(valore))
                                    .findAny().orElse(null);
                            if (c0 != null) {
                                valore1 = c0.getProvincia();
                            }
                        }
                        break;
                    default:
                        break;
                }

                UserValoriReg reg = new UserValoriReg(
                        (String) row[0], (String) row[1], campo,
                        valore1, (String) row[4], (String) row[5]
                );
                li.add(reg);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }

        return li;
    }

    public boolean insertDocUserBandoPdfRiepilogativo(Docuserbandi dub) {
        if (dub == null) {
            return false;
        }

        try {
            LocalDateTime now = LocalDateTime.now();
            dub.setTimestamp(now.toString());
            connessioneDB.em.getTransaction().begin();

            System.out.println("dub c" + dub.getCodicedoc());

            connessioneDB.em.persist(dub);

            connessioneDB.em.flush();

            connessioneDB.em.getTransaction().commit();
            return true;

        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }

            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
            ex.printStackTrace();
            return false;
        }
    }

    public boolean insertDocUserBando(Docuserbandi dub) {
        if (dub == null) {
            return false;
        }

        try {
            LocalDateTime now = LocalDateTime.now();
            dub.setTimestamp(now.toString());
            connessioneDB.em.getTransaction().begin();

            if (dub.getTipodoc() == null) {
                String jpqlCount = "SELECT COUNT(d) FROM Docuserbandi d WHERE d.username = :username AND d.codicedoc = 'RALL'";
                Long count = connessioneDB.em.createQuery(jpqlCount, Long.class)
                        .setParameter("username", dub.getUsername())
                        .getSingleResult();

                int valore = (count != null ? count.intValue() : 0) + 1;
                dub.setTipodoc(String.valueOf(valore));
            }
            connessioneDB.em.persist(dub);

            connessioneDB.em.flush();

            connessioneDB.em.getTransaction().commit();
            return true;

        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }

            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
            ex.printStackTrace();
            return false;
        }
    }

    public String getPath(String id) {
        String path = "-";
        try {
            String sql = "SELECT url FROM path WHERE id = ?";
            String result = (String) connessioneDB.em.createNativeQuery(sql)
                    .setParameter(1, id)
                    .getSingleResult();
            if (result != null) {
                path = result;
            }
        } catch (NoResultException e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return path;
    }

    public String getPathDocUserBando(String bandorif, String username, String codicedoc) {
        String path = "-";
        try {
            String jpql = "SELECT d.path FROM Docuserbandi d "
                    + "WHERE d.codbando = :bandorif "
                    + "AND d.username = :username "
                    + "AND d.codicedoc = :codicedoc "
                    + "ORDER BY d.timestamp DESC";

            List<String> risultati = connessioneDB.em.createQuery(jpql, String.class)
                    .setParameter("bandorif", bandorif)
                    .setParameter("username", username)
                    .setParameter("codicedoc", codicedoc)
                    .setMaxResults(1)
                    .getResultList();

            if (!risultati.isEmpty()) {
                path = risultati.get(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return path;
    }

    public String getPathDocUserBando(String username, String codicedoc) {
        String path = "-";
        try {
            String jpql = "SELECT d.path FROM Docuserbandi d "
                    + "WHERE d.username = :username "
                    + "AND d.codicedoc = :codicedoc "
                    + "ORDER BY d.timestamp DESC";

            List<String> results = connessioneDB.em.createQuery(jpql, String.class
            )
                    .setParameter("username", username)
                    .setParameter("codicedoc", codicedoc)
                    .setMaxResults(1)
                    .getResultList();

            if (!results.isEmpty()) {
                path = results.get(0);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return path;
    }

    public String getPathDocUserBando(String bandorif, String username, String codicedoc, String tipologia, String note) {
        String path = "-";
        try {
            String jpql = "SELECT d.path FROM Docuserbandi d "
                    + "WHERE d.codbando = :bandorif "
                    + "AND d.username = :username "
                    + "AND d.codicedoc = :codicedoc "
                    + "AND d.tipodoc = :tipologia "
                    + "AND d.stato = :stato "
                    + "AND d.note = :note "
                    + "ORDER BY d.timestamp DESC";

            List<String> results = connessioneDB.em.createQuery(jpql, String.class
            )
                    .setParameter("bandorif", bandorif)
                    .setParameter("username", username)
                    .setParameter("codicedoc", codicedoc)
                    .setParameter("tipologia", tipologia)
                    .setParameter("stato", "1")
                    .setParameter("note", note)
                    .setMaxResults(1)
                    .getResultList();

            if (!results.isEmpty()) {
                path = results.get(0);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return path;
    }

    public String getPathDocModello(String bandorif, String codicedoc) {
        String path = "-";
        try {
            String jpql = "SELECT d.download FROM Docbandi d "
                    + "WHERE d.codbando = :bandorif AND d.codicedoc = :codicedoc";

            List<String> results = connessioneDB.em.createQuery(jpql, String.class
            )
                    .setParameter("bandorif", bandorif)
                    .setParameter("codicedoc", codicedoc)
                    .setMaxResults(1)
                    .getResultList();

            if (!results.isEmpty()) {
                path = sanitizeInput(results.get(0).replaceAll("'", "''"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return path;
    }

    public boolean insertDomandaDaCanc(String bandorif, String username, String datacanc, String codiceconferma) {
        try {
            connessioneDB.em.getTransaction().begin();

            AnnullaDomande nuovaDomanda = new AnnullaDomande();

            nuovaDomanda.setCodbando(bandorif);
            nuovaDomanda.setUsername(username);
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

            LocalDateTime ldt = LocalDateTime.parse(datacanc, formatter);
            nuovaDomanda.setDatacanc(ldt);
            nuovaDomanda.setCodiceconferma(codiceconferma);

            connessioneDB.em.persist(nuovaDomanda);

            connessioneDB.em.getTransaction().commit();

            return true;

        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public String[] controllaDomandadaEliminare(String codconf) {
        String[] v = new String[3];
        try {
            String sql = "SELECT codbando, username, datacanc FROM annulladomande "
                    + "WHERE codiceconferma = ? AND stato = ?";

            List<Object[]> results = connessioneDB.em.createNativeQuery(sql)
                    .setParameter(1, codconf)
                    .setParameter(2, "0")
                    .setMaxResults(1)
                    .getResultList();

            if (!results.isEmpty()) {
                Object[] row = results.get(0);
                v[0] = (String) row[0];
                v[1] = (String) row[1];
                v[2] = (String) row[2];
                return v;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return null;
    }

    public boolean cambiaStatoUser(String username, String stato) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            TypedQuery<UserBando> query = connessioneDB.em.createQuery("SELECT u FROM User u WHERE u.username = :username", UserBando.class
            )
                    .setParameter("username", username);

            List<UserBando> userList = query.getResultList();

            if (!userList.isEmpty()) {
                UserBando user = userList.get(0);

                user.setStato(stato);

                connessioneDB.em.merge(user);

                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }

            return success;

        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public boolean removeAllDocUserBando(String codbando, String username) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            String jpqlSelect = "SELECT d FROM Docuserbandi d WHERE d.codbando = :codbando AND d.username = :username";

            TypedQuery<Docuserbandi> query = connessioneDB.em.createQuery(jpqlSelect, Docuserbandi.class
            )
                    .setParameter("codbando", codbando)
                    .setParameter("username", username);

            List<Docuserbandi> documenti = query.getResultList();
            int deletedCount = 0;

            if (!documenti.isEmpty()) {
                for (Docuserbandi documento : documenti) {
                    connessioneDB.em.remove(documento);
                    deletedCount++;
                }

                connessioneDB.em.getTransaction().commit();
                success = deletedCount > 0;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }

        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return success;
    }

    public boolean removeSingleDocUserBando(String codbando, String username, String codicedoc, String tipologia) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            TypedQuery<Docuserbandi> query = connessioneDB.em.createQuery("SELECT d FROM Docuserbandi d WHERE d.codbando = :codbando AND d.username = :username AND d.codicedoc = :codicedoc AND d.tipodoc = :tipodoc", Docuserbandi.class
            )
                    .setParameter("codbando", codbando)
                    .setParameter("username", username)
                    .setParameter("codicedoc", codicedoc)
                    .setParameter("tipodoc", tipologia);

            List<Docuserbandi> documenti = query.getResultList();

            if (!documenti.isEmpty()) {
                for (Docuserbandi documento : documenti) {
                    connessioneDB.em.remove(documento);
                }
                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }
        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return success;
    }

    public boolean removeSingleDocUserBandoAltri(String codbando, String username, String codicedoc, String note) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            TypedQuery<Docuserbandi> query = connessioneDB.em.createQuery("SELECT d FROM Docuserbandi d WHERE d.codbando = :codbando AND d.username = :username AND d.codicedoc = :codicedoc AND d.note = :note", Docuserbandi.class
            )
                    .setParameter("codbando", codbando)
                    .setParameter("username", username)
                    .setParameter("codicedoc", codicedoc)
                    .setParameter("note", note);

            List<Docuserbandi> documenti = query.getResultList();

            if (!documenti.isEmpty()) {
                for (Docuserbandi documento : documenti) {
                    connessioneDB.em.remove(documento);
                }
                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }
        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return success;
    }

    public boolean removeSingleDocUserBandoAltri(String codbando, String username, String codicedoc, String tipologia, String note) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            TypedQuery<Docuserbandi> query = connessioneDB.em.createQuery("SELECT d FROM Docuserbandi d WHERE d.codbando = :codbando AND d.username = :username AND d.codicedoc = :codicedoc AND d.tipodoc = :tipodoc AND d.note = :note", Docuserbandi.class
            )
                    .setParameter("codbando", codbando)
                    .setParameter("username", username)
                    .setParameter("codicedoc", codicedoc)
                    .setParameter("tipodoc", tipologia)
                    .setParameter("note", note);

            List<Docuserbandi> documenti = query.getResultList();

            if (!documenti.isEmpty()) {
                for (Docuserbandi documento : documenti) {
                    connessioneDB.em.remove(documento);
                }
                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }
        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return success;
    }

    public boolean removeAllValoriUserBando(String codbando, String username) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            TypedQuery<UserValoriReg> query = connessioneDB.em.createQuery("SELECT u FROM UserValoriReg u WHERE u.codbando = :codbando AND u.username = :username", UserValoriReg.class
            )
                    .setParameter("codbando", codbando)
                    .setParameter("username", username);

            List<UserValoriReg> valori = query.getResultList();

            if (!valori.isEmpty()) {
                for (UserValoriReg valore : valori) {
                    connessioneDB.em.remove(valore);
                }
                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }
        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return success;
    }

    public boolean removeAllValoriUserBandoDOC1(String codbando, String username) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            String jpqlSelect = "SELECT u FROM UserValoriReg u WHERE u.codbando = :codbando AND u.username = :username AND u.campo IN "
                    + "(SELECT d.campo FROM DomandaOnline d WHERE d.codbando = :codbando AND d.visibile = :visibile)";

            TypedQuery<UserValoriReg> query = connessioneDB.em.createQuery(jpqlSelect, UserValoriReg.class
            )
                    .setParameter("codbando", codbando)
                    .setParameter("username", username)
                    .setParameter("visibile", "SI");

            List<UserValoriReg> valoriDaEliminare = query.getResultList();

            if (!valoriDaEliminare.isEmpty()) {
                for (UserValoriReg valore : valoriDaEliminare) {
                    connessioneDB.em.remove(valore);
                }
                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }

        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return success;
    }

    public boolean cambiaStatoRichiestaAnnulla(String id, String stato) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            AnnullaDomande richiesta = connessioneDB.em.find(AnnullaDomande.class,
                    id);

            if (richiesta != null) {
                richiesta.setStato(stato);
                connessioneDB.em.merge(richiesta);

                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }

        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return success;
    }

    public List<String[]> listCodFiscBando(String codbando) {
        List<String[]> liout2 = new ArrayList<>();
        try {
            String sql = "SELECT username, campo, valore FROM usersvalori "
                    + "WHERE codbando = :codbando AND (campo = :cf OR campo = :linea)";

            List<Object[]> results = connessioneDB.em.createNativeQuery(sql)
                    .setParameter("codbando", codbando)
                    .setParameter("cf", "cf")
                    .setParameter("linea", "linea")
                    .getResultList();

            // Liout equivale alla prima lista (username, campo, valore)
            List<String[]> liout = new ArrayList<>();
            for (Object[] row : results) {
                String[] v1 = {
                    row[0] != null ? row[0].toString() : null,
                    row[1] != null ? row[1].toString() : null,
                    row[2] != null ? row[2].toString() : null
                };
                liout.add(v1);
            }

            // Ricostruzione cf-linea per ogni username
            for (String[] entry : liout) {
                String usr = entry[0];
                String[] out = new String[2];
                for (String[] inner : liout) {
                    if (usr.equals(inner[0])) {
                        if ("cf".equals(inner[1])) {
                            out[0] = inner[2];
                        } else if ("linea".equals(inner[1])) {
                            out[1] = inner[2];
                        }
                    }
                }
                liout2.add(out);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return liout2;
    }

    public boolean inviaDomanda(Domandecomplete doc) {
        try {
            connessioneDB.em.getTransaction().begin();
            Domandecomplete domandeComplete = new Domandecomplete();
            if (doc.getCodbando() != null) {
                domandeComplete.setCodbando(doc.getCodbando());
            }

            if (doc.getUsername() != null) {
                domandeComplete.setUsername(doc.getUsername());
            }

            if (doc.getDatainvio() != null) {
                domandeComplete.setDatainvio(doc.getDatainvio());
            }
            connessioneDB.em.persist(domandeComplete);
            connessioneDB.em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
            return false;
        }
    }

    public Domandecomplete isPresenteDomandaCompleta(String bandorif, String username) {
        try {
            String jpql = "SELECT d FROM Domandecomplete d WHERE d.codbando = :bandorif AND d.username = :username AND d.stato = :stato";

            return connessioneDB.em.createQuery(jpql, Domandecomplete.class
            )
                    .setParameter("bandorif", bandorif)
                    .setParameter("username", username)
                    .setParameter("stato", "1")
                    .getSingleResult();
        } catch (NoResultException e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
            return null;
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
            return null;
        }
    }

    public Domandecomplete
            isDomandaCompletaConsolidata(String bandorif, String username) {
        try {

            TypedQuery<Domandecomplete> query = connessioneDB.em.createQuery("SELECT d FROM Domandecomplete d WHERE d.codbando = :bandorif AND d.username = :username AND d.stato = :stato", Domandecomplete.class
            )
                    .setParameter("bandorif", bandorif)
                    .setParameter("username", username)
                    .setParameter("stato", "1");
            return query.getSingleResult();

        } catch (NoResultException e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
            return null;
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
            return null;
        }
    }

    public boolean annullaDomandaCompleta(String bandorif, String username) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            TypedQuery<Domandecomplete> query = connessioneDB.em.createQuery(
                    "SELECT d FROM Domandecomplete d WHERE d.codbando = :bandorif AND d.username = :username", Domandecomplete.class
            )
                    .setParameter("bandorif", bandorif)
                    .setParameter("username", username);

            List<Domandecomplete> domande = query.getResultList();

            if (!domande.isEmpty()) {
                for (Domandecomplete domanda : domande) {
                    domanda.setStato("0");
                    connessioneDB.em.merge(domanda);
                }

                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }

        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return success;
    }

    public boolean insertTracking(String idUser, String azione) {
        try {
            Tracking t = new Tracking();
            t.setIdUser(idUser);
            t.setAzione(azione);

            connessioneDB.em.persist(t);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public ArrayList<String[]> getListaAllBando(String bando) {
        ArrayList<String[]> val = new ArrayList<>();
        try {
            String sql = "SELECT * FROM tipiall WHERE bandorif = :bando ORDER BY descrizione";
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql)
                    .setParameter("bando", bando)
                    .getResultList();

            for (Object[] row : results) {
                String[] v1 = new String[3];
                for (int i = 0; i < 3; i++) {
                    v1[i] = row[i] != null ? row[i].toString() : null;
                }
                val.add(v1);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public ArrayList<String[]> getListaAllBandoRUP(String bando) {
        ArrayList<String[]> val = new ArrayList<>();
        try {
            String sql = "SELECT * FROM tipiall_rup WHERE bandorif = :bando ORDER BY descrizione";
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql)
                    .setParameter("bando", bando)
                    .getResultList();

            for (Object[] row : results) {
                String[] v1 = new String[3];
                for (int i = 0; i < 3; i++) {
                    v1[i] = row[i] != null ? row[i].toString() : null;
                }
                val.add(v1);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public ArrayList<Domandecomplete> listaconsegnatestato(String lineaintervento) {
        ArrayList<Domandecomplete> li = new ArrayList<>();
        try {
            String jpql = "SELECT d FROM Domandecomplete d WHERE d.lineaintervento = :lineaintervento AND d.coddomanda <> '-'";

            List<Domandecomplete> results = connessioneDB.em.createQuery(jpql, Domandecomplete.class
            )
                    .setParameter("lineaintervento", lineaintervento)
                    .getResultList();

            for (Domandecomplete d : results) {
                String decre = "";
                if ("-".equals(d.getDecreto()) || "-".equals(d.getDataconsegna())) {
                } else {
                    decre = d.getDecreto() + " DEL " + d.getDataconsegna();
                }

                Domandecomplete dc = new Domandecomplete(
                        d.getId(),
                        d.getUsername(),
                        d.getNome(),
                        d.getCognome(),
                        d.getCf(),
                        d.getDataconsegna(),
                        d.getRagsoc(),
                        d.getPiva(),
                        d.getCodfissog(),
                        d.getStatoDomanda(),
                        d.getProtocollo(),
                        decre
                );

                li.add(dc);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return li;
    }

    public ArrayList<Reportistica> listareports(String bandorif) {
        ArrayList<Reportistica> lc = new ArrayList<>();
        try {
            String jpql = "SELECT r FROM Reportistica r WHERE r.bando = :bandorif ORDER BY r.ordine";
            lc
                    .addAll(connessioneDB.em.createQuery(jpql, Reportistica.class
                    )
                            .setParameter("bandorif", bandorif)
                            .getResultList());
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return lc;
    }

    public boolean removeAllcampiDomanda(String codbando, String username) {
        boolean success = false;
        try {
            connessioneDB.em.getTransaction().begin();

            TypedQuery<BandoSiciliaMcn> query = connessioneDB.em.createQuery(
                    "SELECT b FROM BandoSiciliaMcn b WHERE b.codbando = :codbando AND b.username = :username", BandoSiciliaMcn.class
            )
                    .setParameter("codbando", codbando)
                    .setParameter("username", username);

            List<BandoSiciliaMcn> campi = query.getResultList();

            if (!campi.isEmpty()) {
                for (BandoSiciliaMcn campo : campi) {
                    connessioneDB.em.remove(campo);
                }
                connessioneDB.em.getTransaction().commit();
                success = true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            }
        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return success;
    }

//    public boolean removeAllDomandaValue(String codbando, String username) {
//        boolean success = false;
//        try {
//            connessioneDB.em.getTransaction().begin();
//
//            TypedQuery<BandoD3> query = connessioneDB.em.createQuery(
//                    "SELECT b FROM BandoD3 b WHERE b.codbando = :codbando AND b.username = :username", BandoD3.class)
//                    .setParameter("codbando", codbando)
//                    .setParameter("username", username);
//
//            List<BandoD3> domande = query.getResultList();
//
//            if (!domande.isEmpty()) {
//                for (BandoD3 domanda : domande) {
//                    domanda.setStato("A");
//                    connessioneDB.em.merge(domanda);
//                }
//                connessioneDB.em.getTransaction().commit();
//                success = true;
//            } else {
//                if (connessioneDB.em.getTransaction().isActive()) {
//                    connessioneDB.em.getTransaction().rollback();
//                }
//            }
//        } catch (Exception ex) {
//            if (connessioneDB.em.getTransaction().isActive()) {
//                connessioneDB.em.getTransaction().rollback();
//            }
//            ex.printStackTrace();  ex.printStackTrace();            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
//        }
//        return success;
//    }
    public boolean isDomandaAnnullata(String bandorif, String username) {
        boolean es = false;
        try {
            String sql = "SELECT id FROM annulladomande WHERE codbando = :bandorif AND username = :username AND stato = '1'";
            List<?> result = connessioneDB.em.createNativeQuery(sql)
                    .setParameter("bandorif", bandorif)
                    .setParameter("username", username)
                    .getResultList();
            es = !result.isEmpty();
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return es;
    }

    public String getPathFaq(String id) {
        String path = "--";
        try {
            String sql = "SELECT pathpdf FROM faq WHERE id = :id";
            Object result = connessioneDB.em.createNativeQuery(sql)
                    .setParameter("id", id)
                    .getSingleResult();
            if (result != null) {
                path = result.toString();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return path;
    }

//    public String generaProt(String username) {
//        String prot = "0";
//        try {
//            connessioneDB.em.getTransaction().begin();
//
//            ProtocolloDomanda nuovaDomanda = new ProtocolloDomanda();
//            nuovaDomanda.setUsername(username);
//            connessioneDB.em.persist(nuovaDomanda);
//
//            connessioneDB.em.flush();
//
//            connessioneDB.em.getTransaction().commit();
//
//            if (nuovaDomanda.getId() != null) {
//                prot = String.format("%010d", nuovaDomanda.getId());
//            }
//
//        } catch (Exception ex) {
//            if (connessioneDB.em.getTransaction().isActive()) {
//                connessioneDB.em.getTransaction().rollback();
//            }
//            ex.printStackTrace();  ex.printStackTrace();            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
//        }
//        return prot;
//    }
    public ArrayList<String[]> comuni() {
        ArrayList<String[]> val = new ArrayList<>();
        try {
            String sql = "SELECT * FROM comuni ORDER BY nome, provincia";
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object[] row : results) {
                String[] o = {
                    leftPad(row[0].toString(), 5, "0"),
                    row[1].toString(),
                    row[3].toString(),
                    row[4].toString()
                };
                val.add(o);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public boolean invioattivo(String bando) {
        boolean es = false;
        try {
            String sql = "SELECT codBando FROM ElencoBandi WHERE codBando = :bando AND (now() < datainizioclick OR now() > datafineclick) AND attivo = :attivo";
            List<String> result = connessioneDB.em.createNativeQuery(sql)
                    .setParameter("bando", bando)
                    .setParameter("attivo", "SI")
                    .getResultList();

            es = !result.isEmpty();
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return es;
    }

    public ArrayList<String[]> getAllStatiEur() {
        ArrayList<String[]> val = new ArrayList<>();
        try {
            String sql = "SELECT * FROM nazeur ORDER BY ordine";
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object[] row : results) {
                String[] v1 = {String.valueOf(row[1]), String.valueOf(row[1])};
                val.add(v1);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public ArrayList<String[]> getSesso() {
        ArrayList<String[]> val = new ArrayList<>();
        try {
            String sql = "SELECT * FROM sesso ORDER BY sesso DESC";
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object[] row : results) {
                String[] v1 = {String.valueOf(row[0]), String.valueOf(row[0])};
                val.add(v1);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public List<Domandecomplete> listaconsegnatestato(String data_da, String data_a, String stato) {
        List<Domandecomplete> li = new ArrayList<>();
        try {
            String sql = "SELECT coddomanda, username, nome, cognome, cf, dataconsegna, societa, pivacf, pec, stato_domanda, protocollo, decreto, datadecreto "
                    + "FROM bando_sicilia_mcn WHERE coddomanda <> '-'";

            // FILTRI DATE
            if (!data_da.trim().isEmpty() && data_a.trim().isEmpty()) {
                sql += " AND dataconsegna LIKE :data_da";
            } else if (data_da.trim().isEmpty() && !data_a.trim().isEmpty()) {
                sql += " AND dataconsegna LIKE :data_a";
            } else if (!data_da.trim().isEmpty() && !data_a.trim().isEmpty()) {
                sql += " AND dataconsegna > :data_da_inizio AND dataconsegna < :data_a_fine";
            }

            // FILTRO STATO
            if (!stato.isEmpty()) {
                if (stato.equals("S") || stato.equals("A") || stato.equals("R")) {
                    sql += " AND stato_domanda = :stato";
                } else {
                    sql += " AND stato_domanda = 'A'";
                }
            }

            Query query = connessioneDB.em.createNativeQuery(sql);

            if (!data_da.trim().isEmpty() && data_a.trim().isEmpty()) {
                query.setParameter("data_da", data_da + "%");
            } else if (data_da.trim().isEmpty() && !data_a.trim().isEmpty()) {
                query.setParameter("data_a", data_a + "%");
            } else if (!data_da.trim().isEmpty() && !data_a.trim().isEmpty()) {
                query.setParameter("data_da_inizio", data_da + " 00:00:00");
                query.setParameter("data_a_fine", data_a + " 23:59:59");
            }

            if (!stato.isEmpty() && (stato.equals("S") || stato.equals("A") || stato.equals("R"))) {
                query.setParameter("stato", stato);
            }

            List<Object[]> results = query.getResultList();

            for (Object[] rs : results) {

                String coddomanda = rs[0] != null ? rs[0].toString().replace("'", "''") : "";
                String username = rs[1] != null ? rs[1].toString().replace("'", "''") : "";
                String nome = rs[2] != null ? rs[2].toString().replace("'", "''") : "";
                String cognome = rs[3] != null ? rs[3].toString().replace("'", "''") : "";
                String cf = rs[4] != null ? rs[4].toString().replace("'", "''") : "";
                String dataconsegna = rs[5] != null ? rs[5].toString().replace("'", "''") : "";
                String societa = rs[6] != null ? rs[6].toString().replace("'", "''") : "";
                String pivacf = rs[7] != null ? rs[7].toString().replace("'", "''") : "";
                String pec = rs[8] != null ? rs[8].toString().replace("'", "''") : "";
                String statoDomanda = rs[9] != null ? rs[9].toString().replace("'", "''") : "";
                String protocollo = rs[10] != null ? rs[10].toString().replace("'", "''") : "";
                String decreto = rs[11] != null ? rs[11].toString().replace("'", "''") : "";
                String datadecreto = rs[12] != null ? rs[12].toString().replace("'", "''") : "";

                String decre = "";
                if (!decreto.equals("-") && !datadecreto.equals("-")) {
                    decre = decreto + " DEL " + datadecreto;
                }

                boolean convenzionedainviare = countDocumentConvenzioni(username) == 3;
                boolean convenzioneinviataROMA = "1".equals(getInvioEmailROMA(username));
                boolean convenzionecaricatacontrofirmata = isConvenzioneROMA(username);

                Domandecomplete dc1 = new Domandecomplete(
                        Long.valueOf(coddomanda), username, nome, cognome, cf, dataconsegna,
                        societa, pivacf, pec, statoDomanda, protocollo, decre
                );

                if (convenzionedainviare) {
                    if (convenzioneinviataROMA) {
                        if (convenzionecaricatacontrofirmata) {
                            dc1.setStatoDomanda("A2");
                        } else {
                            dc1.setStatoDomanda("A3");
                        }
                    } else {
                        dc1.setStatoDomanda("A1");
                    }
                }

                dc1.setConvenzionedainviare(convenzionedainviare);
                dc1.setConvenzioneinviataROMA(convenzioneinviataROMA);
                dc1.setConvenzionecaricatacontrofirmata(convenzionecaricatacontrofirmata);

                if (stato.isEmpty() || stato.equals(dc1.getStatoDomanda())) {
                    li.add(dc1);
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }

        return li;
    }

    public boolean insAllegatoA(
            // PUNTO 1
            String username,
            String soggettosingolo, String costituenda, String costituita, String rete, String consorzio,
            String accreditata, String iscrizione,
            // PUNTO 2
            String numaule,
            // AULA 1
            String indirizzo1, String citta1,
            String provincia1, String regioneaula1, String titolo1, String estremi1, String accreditamento1,
            String responsabile1, String mailresponsabile1, String telresponsabile1,
            String amministrativo1, String mailamministrativo1, String telamministrativo1,
            // AULA 2
            String indirizzo2, String citta2,
            String provincia2, String regioneaula2, String titolo2, String estremi2, String accreditamento2,
            String responsabile2, String mailresponsabile2, String telresponsabile2,
            String amministrativo2, String mailamministrativo2, String telamministrativo2,
            // AULA 3
            String indirizzo3, String citta3,
            String provincia3, String regioneaula3, String titolo3, String estremi3, String accreditamento3,
            String responsabile3, String mailresponsabile3, String telresponsabile3,
            String amministrativo3, String mailamministrativo3, String telamministrativo3,
            // AULA 4
            String indirizzo4, String citta4,
            String provincia4, String regioneaula4, String titolo4, String estremi4, String accreditamento4,
            String responsabile4, String mailresponsabile4, String telresponsabile4,
            String amministrativo4, String mailamministrativo4, String telamministrativo4,
            // AULA 5
            String indirizzo5, String citta5,
            String provincia5, String regioneaula5, String titolo5, String estremi5, String accreditamento5,
            String responsabile5, String mailresponsabile5, String telresponsabile5,
            String amministrativo5, String mailamministrativo5, String telamministrativo5,
            // PUNTO 4
            String pec,
            // PUNTO 5
            String numdocenti,
            // PRIVACY
            String privacy1, String privacy2,
            // ELENCOENTI
            String elencoenti, String numiscrreg) {

        String insert = "INSERT INTO AllegatoA VALUES ("
                + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
                + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
                + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
                + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
                + "?"
                + ")";

        try {
            var query = connessioneDB.em.createNativeQuery(insert);

            query.setParameter(1, username);
            query.setParameter(2, soggettosingolo);
            query.setParameter(3, costituenda);
            query.setParameter(4, costituita);
            query.setParameter(5, rete);
            query.setParameter(6, consorzio);
            query.setParameter(7, accreditata);
            query.setParameter(8, iscrizione);
            query.setParameter(9, numaule);

            query.setParameter(10, indirizzo1);
            query.setParameter(11, citta1);
            query.setParameter(12, provincia1);
            query.setParameter(13, regioneaula1);
            query.setParameter(14, estremi1);
            query.setParameter(15, accreditamento1);
            query.setParameter(16, responsabile1);
            query.setParameter(17, mailresponsabile1);
            query.setParameter(18, telresponsabile1);
            query.setParameter(19, amministrativo1);
            query.setParameter(20, mailamministrativo1);
            query.setParameter(21, telamministrativo1);

            query.setParameter(22, indirizzo2);
            query.setParameter(23, citta2);
            query.setParameter(24, provincia2);
            query.setParameter(25, regioneaula2);
            query.setParameter(26, estremi2);
            query.setParameter(27, accreditamento2);
            query.setParameter(28, responsabile2);
            query.setParameter(29, mailresponsabile2);
            query.setParameter(30, telresponsabile2);
            query.setParameter(31, amministrativo2);
            query.setParameter(32, mailamministrativo2);
            query.setParameter(33, telamministrativo2);

            query.setParameter(34, indirizzo3);
            query.setParameter(35, citta3);
            query.setParameter(36, provincia3);
            query.setParameter(37, regioneaula3);
            query.setParameter(38, estremi3);
            query.setParameter(39, accreditamento3);
            query.setParameter(40, responsabile3);
            query.setParameter(41, mailresponsabile3);
            query.setParameter(42, telresponsabile3);
            query.setParameter(43, amministrativo3);
            query.setParameter(44, mailamministrativo3);
            query.setParameter(45, telamministrativo3);

            query.setParameter(46, indirizzo4);
            query.setParameter(47, citta4);
            query.setParameter(48, provincia4);
            query.setParameter(49, regioneaula4);
            query.setParameter(50, estremi4);
            query.setParameter(51, accreditamento4);
            query.setParameter(52, responsabile4);
            query.setParameter(53, mailresponsabile4);
            query.setParameter(54, telresponsabile4);
            query.setParameter(55, amministrativo4);
            query.setParameter(56, mailamministrativo4);
            query.setParameter(57, telamministrativo4);

            query.setParameter(58, indirizzo5);
            query.setParameter(59, citta5);
            query.setParameter(60, provincia5);
            query.setParameter(61, regioneaula5);
            query.setParameter(62, estremi5);
            query.setParameter(63, accreditamento5);
            query.setParameter(64, responsabile5);
            query.setParameter(65, mailresponsabile5);
            query.setParameter(66, telresponsabile5);
            query.setParameter(67, amministrativo5);
            query.setParameter(68, mailamministrativo5);
            query.setParameter(69, telamministrativo5);

            query.setParameter(70, pec);
            query.setParameter(71, numdocenti);
            query.setParameter(72, privacy1);
            query.setParameter(73, privacy2);

            query.setParameter(74, titolo1);
            query.setParameter(75, titolo2);
            query.setParameter(76, titolo3);
            query.setParameter(77, titolo4);
            query.setParameter(78, titolo5);

            query.setParameter(79, elencoenti);
            query.setParameter(80, numiscrreg);
            query.setParameter(81, java.time.LocalDate.now());

            query.executeUpdate();

            return true;
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }

        return false;
    }

    public boolean insAllegatoB(List<AllegatoB> dainserire, String datetime) {

        if (!connessioneDB.em.getTransaction().isActive()) {
            connessioneDB.em.getTransaction().begin();
        }

        try {
            for (AllegatoB allegatob : dainserire) {
                allegatob.setData(Timestamp.valueOf(datetime));

                connessioneDB.em.persist(allegatob);
            }

            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().commit();
            }

            return true;

        } catch (Exception e) {
            if (connessioneDB.em.getTransaction().isActive() && !connessioneDB.em.getTransaction().getRollbackOnly()) {
                connessioneDB.em.getTransaction().rollback();
            }

            insertTracking("ERROR SYSTEM", estraiEccezione(e));
            return false;
        }
    }

    public boolean insertAllegatoC2(AllegatoC2 dainserire, String datetime) {
        try {
            if (!connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().begin();
            }

            dainserire.setData(Timestamp.valueOf(datetime));

            connessioneDB.em.persist(dainserire);

            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().commit();
            }

            return true;

        } catch (Exception e) {
            if (connessioneDB.em.getTransaction().isActive() && !connessioneDB.em.getTransaction().getRollbackOnly()) {
                connessioneDB.em.getTransaction().rollback();
            }

            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public boolean verificaDomandaCompleta(String username) {
        boolean es = false;
        try {
            String query = "SELECT username FROM Domandecomplete WHERE username = :username";
            List<?> result = connessioneDB.em.createNativeQuery(query)
                    .setParameter("username", username)
                    .getResultList();
            es = !result.isEmpty();
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return es;
    }

    public boolean insAllegatoB1(String idallegato_b1, String username, String allegatocv,
            String allegatodr, String allegatob1) {
        try {
            AllegatoB1 nuovoAllegato = new AllegatoB1();

            nuovoAllegato.setUsername(username);
            nuovoAllegato.setAllegatocv(allegatocv);
            nuovoAllegato.setAllegatodr(allegatodr);
            nuovoAllegato.setAllegatob1(allegatob1);

            connessioneDB.em.persist(nuovoAllegato);

            return true;
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public boolean isPresenzaAllegatoB1(String idallegato_b1, String username) {
        boolean es = false;
        String query = "SELECT * FROM AllegatoB1 WHERE id = ? AND username = ?";
        try {
            List<?> result = connessioneDB.em.createNativeQuery(query)
                    .setParameter(1, idallegato_b1)
                    .setParameter(2, username)
                    .getResultList();

            es = !result.isEmpty();
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return es;
    }

    public ArrayList<AllegatoB1> getAllegatoB1(String username, String id) {
        ArrayList<AllegatoB1> al = new ArrayList<>();
        try {
            String query = "SELECT id, allegatocv, allegatodr, allegatob1 "
                    + "FROM AllegatoB1 WHERE username = ? AND id = ?";

            List<Object[]> results = connessioneDB.em.createNativeQuery(query)
                    .setParameter(1, username)
                    .setParameter(2, id)
                    .getResultList();

            for (Object[] row : results) {
                AllegatoB1 b1 = new AllegatoB1();
                b1.setIdAllegatoB1((String) row[0]);
                b1.setAllegatocv((String) row[1]);
                b1.setAllegatodr((String) row[2]);
                b1.setAllegatob1((String) row[3]);
                al.add(b1);
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return al;
    }

    public boolean delAllegatiDocenti(String username, String id) {
        boolean esito = false;

        try {

            AllegatoB1 allegatoDaRimuovere = connessioneDB.em.find(AllegatoB1.class,
                    id);

            if (allegatoDaRimuovere != null) {
                connessioneDB.em.remove(allegatoDaRimuovere);

                String countQuery = "SELECT a FROM AllegatoB1 a WHERE a.username = :user";

                List<AllegatoB1> altriAllegati = connessioneDB.em.createQuery(countQuery, AllegatoB1.class
                )
                        .setParameter("user", username)
                        .getResultList();

                if (altriAllegati.isEmpty()) {

                    String findDocUser = "SELECT d FROM Docuserbandi d WHERE d.username = :user AND d.codiceDoc = 'ALB1'";

                    List<Docuserbandi> docUserBandiList = connessioneDB.em.createQuery(findDocUser, Docuserbandi.class
                    )
                            .setParameter("user", username)
                            .getResultList();

                    if (!docUserBandiList.isEmpty()) {
                        connessioneDB.em.remove(docUserBandiList.get(0));
                    }

                    esito = true;
                } else {
                    esito = false;
                }
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return esito;
    }

    public boolean delAllAllegatiDocenti(String username) {
        boolean esito = false;
        try {
            String findQuery = "SELECT a FROM AllegatoB1 a WHERE a.username = :user";

            List<AllegatoB1> allegatiDaRimuovere = connessioneDB.em.createQuery(findQuery, AllegatoB1.class
            )
                    .setParameter("user", username)
                    .getResultList();

            if (!allegatiDaRimuovere.isEmpty()) {
                for (AllegatoB1 allegato : allegatiDaRimuovere) {
                    connessioneDB.em.remove(allegato);
                }
                esito = true;
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return esito;
    }

    public String listaDocUserBandoDocenti(String username, String codice, String iddocente) {
        String content = null;
        try {
            String sql;

            if (codice.equals("ALB1")) {
                sql = "SELECT allegatob1 FROM AllegatoB1 WHERE username = ? AND id = ?";
            } else if (codice.equals("CV")) {
                sql = "SELECT allegatocv FROM AllegatoB1 WHERE username = ? AND id = ?";
            } else if (codice.equals("DR")) {
                sql = "SELECT allegatodr FROM AllegatoB1 WHERE username = ? AND id = ?";
            } else {
                return content;
            }

            List<?> result = connessioneDB.em.createNativeQuery(sql)
                    .setParameter(1, username)
                    .setParameter(2, iddocente)
                    .getResultList();

            if (!result.isEmpty()) {
                content = (String) result.get(0);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return content;
    }

    public ArrayList<DocumentiDocente> listaDocUserBandoDocenti(String username, boolean withcontent) {
        ArrayList<DocumentiDocente> val = new ArrayList<>();
        try {
            String sql = "SELECT * FROM AllegatoB1 WHERE username = ?";
            if (!withcontent) {
                sql = "SELECT id, data FROM AllegatoB1 WHERE username = ?";
            }

            List<?> resultList = connessioneDB.em.createNativeQuery(sql)
                    .setParameter(1, username)
                    .getResultList();

            for (Object obj : resultList) {
                Object[] row;
                if (withcontent || sql.contains("*")) {
                    row = (Object[]) obj;
                } else {
                    row = new Object[]{((Object[]) obj)[0], ((Object[]) obj)[1]};
                }

                DocumentiDocente dd = new DocumentiDocente();
                dd.setCoddoc((String) row[0]);
                if (withcontent) {
                    dd.setCv((String) row[2]);
                    dd.setDr((String) row[3]);
                    dd.setB1((String) row[4]);
                }
                dd.setData((String) row[1]);

                String sql2 = "SELECT nome, cognome FROM AllegatoB WHERE username = ? AND id = ?";
                List<?> subResult = connessioneDB.em.createNativeQuery(sql2)
                        .setParameter(1, username)
                        .setParameter(2, dd.getCoddoc())
                        .getResultList();

                if (!subResult.isEmpty()) {
                    Object[] row2 = (Object[]) subResult.get(0);
                    dd.setNomecognome(row2[0] + " " + row2[1]);
                    val.add(dd);
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public boolean insAllegatoB1Field(String iddocente, String username, String periodo, String durata, String incarico,
            String finanziamento, String attivita, String committente, String rif) {
        try {
            AllegatoB1_field nuovoField = new AllegatoB1_field();

            nuovoField.setIddocente(iddocente);
            nuovoField.setUsername(username);
            nuovoField.setPeriodo(periodo);
            nuovoField.setDurata(durata);
            nuovoField.setIncarico(incarico);
            nuovoField.setFinanziamento(finanziamento);
            nuovoField.setAttivita(attivita);
            nuovoField.setCommittente(committente);
            nuovoField.setRif(rif);

            connessioneDB.em.persist(nuovoField);

            return true;
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public boolean delAllegatoB1Field(String id, String username) {
        try {
            AllegatoB1_field fieldDaRimuovere = connessioneDB.em.find(AllegatoB1_field.class,
                    id);

            if (fieldDaRimuovere != null && fieldDaRimuovere.getUsername().equals(username)) {
                connessioneDB.em.remove(fieldDaRimuovere);
                return true;
            }
            return false;

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public boolean delAllegatoB1Field(String username) {
        boolean esito = false;
        try {
            String findQuery = "SELECT a FROM AllegatoB1Field a WHERE a.username = :user";

            List<AllegatoB1_field> fieldsDaRimuovere = connessioneDB.em.createQuery(findQuery, AllegatoB1_field.class
            )
                    .setParameter("user", username)
                    .getResultList();

            if (!fieldsDaRimuovere.isEmpty()) {
                for (AllegatoB1_field field : fieldsDaRimuovere) {
                    connessioneDB.em.remove(field);
                }
                esito = true;
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return esito;
    }

    public HashMap<String, String> getAllegato_B(String username, String iddocente) {
        HashMap<String, String> map = new HashMap<>();
        try {
            ArrayList<Comuni_rc> comuni_rc = query_comuni_rc();
            ArrayList<Titolistudio_rc> titolistudio = query_titolistudio_rc();
            ArrayList<Qualificazione_rc> qualifiche = query_qualificazione_rc();

            String sql = "SELECT * FROM AllegatoB WHERE username = ? AND id = ?";
            Object result = connessioneDB.em.createNativeQuery(sql)
                    .setParameter(1, username)
                    .setParameter(2, iddocente)
                    .getSingleResult();

            if (result != null) {
                Object[] row;
                if (result instanceof Object[]) {
                    row = (Object[]) result;
                } else {
                    row = new Object[]{result};
                }

                List<String> columnNames = Arrays.asList(
                        "username", "id", "nome", "cognome", "CF", "comune", "datanascita",
                        "sesso", "regione", "mail", "pec", "tel", "titolistudio",
                        "qualifiche", "elencoenti", "inquadramento"
                );

                columnNames.forEach(col -> map.put(col, ""));

                SortedSet<String> indici = new TreeSet<>(map.keySet());
                for (String ind : indici) {
                    try {
                        int colIndex = columnNames.indexOf(ind);
                        if (colIndex < 0) {
                            continue;
                        }

                        String valore = row[colIndex] != null ? row[colIndex].toString().toUpperCase().trim() : "";
                        String valore1 = valore;

                        if (ind.startsWith("regione") && !valore.isEmpty()) {
                            Comuni_rc c0 = comuni_rc.stream()
                                    .filter(c1 -> c1.getCodiceregione().equals(valore))
                                    .findAny().orElse(null);
                            if (c0 != null) {
                                valore1 = c0.getRegione();
                            }
                        } else if (ind.startsWith("comune") && !valore.isEmpty()) {
                            Comuni_rc c0 = comuni_rc.stream()
                                    .filter(c1 -> c1.getId() == parseIntR(valore))
                                    .findAny().orElse(null);
                            if (c0 != null) {
                                valore1 = c0.getNome();
                            }
                        } else if (ind.startsWith("titolistudio") && !valore.isEmpty()) {
                            Titolistudio_rc it1 = titolistudio.stream()
                                    .filter(c1 -> c1.getCodice() == parseIntR(valore))
                                    .findAny()
                                    .orElse(new Titolistudio_rc(parseIntR(valore), valore));
                            valore1 = it1.getDescrizione();
                        } else if (ind.startsWith("qualifiche") && !valore.isEmpty()) {
                            Qualificazione_rc it1 = qualifiche.stream()
                                    .filter(c1 -> c1.getId() == parseIntR(valore))
                                    .findAny()
                                    .orElse(new Qualificazione_rc(parseIntR(valore), valore));
                            valore1 = it1.getDescrizione();
                        }

                        map.replace(ind, valore1);
                    } catch (Exception e) {
                        insertTracking("ERROR SYSTEM", estraiEccezione(e));
                    }
                }
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return map;
    }

    public HashMap<String, String> getAllegato_B1(String username, String iddocente) {
        HashMap<String, String> mapdest = new HashMap<>();
        try {
            ArrayList<Items> unitamisura = query_unitamisura_rc();
            ArrayList<Attivita_docenti_rc> attivita = query_attivita_docenti_rc();
            ArrayList<Inquadramento_rc> inquadr = query_inquadramento_rc();
            ArrayList<Fontifin_rc> fonti = query_fontifin_rc();

            String sql = "SELECT * FROM AllegatoB1_field WHERE username = :username AND iddocente = :iddocente";
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql)
                    .setParameter("username", username)
                    .setParameter("iddocente", iddocente)
                    .getResultList();

            if (!results.isEmpty()) {
                Object[] row = results.get(0);

                List<String> columns = List.of(
                        "iddocente", "username", "periodo", "durata", "incarico", "finanziamento",
                        "attivita", "committente", "rif"
                );

                for (int i = 0; i < columns.size(); i++) {
                    String col = columns.get(i);
                    String value = row[i] != null ? row[i].toString().trim() : "";

                    switch (col) {
                        case "um":
                            String[] parts = value.split("-");
                            mapdest.put("du" + iddocente, parts[0].trim());
                            mapdest.put("um" + iddocente, parts[1].trim());
                            break;
                        case "durata":
                            break;
                        default:
                            String valore1 = value;
                            if (col.startsWith("incarico") && !value.isEmpty()) {
                                Inquadramento_rc it1 = inquadr.stream()
                                        .filter(c1 -> c1.getId() == parseIntR(value))
                                        .findAny().orElse(new Inquadramento_rc(parseIntR(value), value));
                                valore1 = it1.getDescrizione();
                            } else if (col.startsWith("attivita") && !value.isEmpty()) {
                                Attivita_docenti_rc it1 = attivita.stream()
                                        .filter(c1 -> c1.getCodice() == parseIntR(value))
                                        .findAny().orElse(new Attivita_docenti_rc(parseIntR(value), value));
                                valore1 = it1.getDescrizione();
                            } else if (col.startsWith("finanziamento") && !value.isEmpty()) {
                                Fontifin_rc it1 = fonti.stream()
                                        .filter(c1 -> c1.getCodice() == parseIntR(value))
                                        .findAny().orElse(new Fontifin_rc(parseIntR(value), value));
                                valore1 = it1.getDescrizione();
                            }
                            mapdest.put(col + iddocente, valore1);
                            break;
                    }
                }
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return mapdest;
    }

    public AllegatoC2 getAllegatoC2(String username) {
        AllegatoC2 out = null;
        try {
            ArrayList<Comuni_rc> comuni_rc = query_comuni_rc();

            String sql = "SELECT * FROM allegato_c2 WHERE username = :username";
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql)
                    .setParameter("username", username)
                    .getResultList();

            if (!results.isEmpty()) {
                Object[] row = results.get(0);

                String soggetto1_luogonascita = "";
                String soggetto2_luogonascita = "";

                String luogonascita1 = row[14] != null ? row[14].toString() : "";
                String luogonascita2 = row[22] != null ? row[22].toString() : "";

                if (!luogonascita1.isEmpty()) {
                    Comuni_rc c0 = comuni_rc.stream()
                            .filter(c -> c.getId() == parseIntR(luogonascita1))
                            .findAny().orElse(null);
                    if (c0 != null) {
                        soggetto1_luogonascita = c0.getNome();
                    }
                }

                if (!luogonascita2.isEmpty()) {
                    Comuni_rc c0 = comuni_rc.stream()
                            .filter(c -> c.getId() == parseIntR(luogonascita2))
                            .findAny().orElse(null);
                    if (c0 != null) {
                        soggetto2_luogonascita = c0.getNome();
                    }
                }

                out = new AllegatoC2(
                        username,
                        row[1] != null ? row[1].toString() : "",
                        row[2] != null ? row[2].toString() : "",
                        row[3] != null ? row[3].toString() : "",
                        row[4] != null ? row[4].toString() : "",
                        row[5] != null ? row[5].toString() : "",
                        row[6] != null ? row[6].toString() : "",
                        row[7] != null ? row[7].toString() : "",
                        row[8] != null ? row[8].toString() : "",
                        row[9] != null ? row[9].toString() : "",
                        row[10] != null ? row[10].toString() : "",
                        row[11] != null ? row[11].toString() : "",
                        row[12] != null ? row[12].toString() : "",
                        row[13] != null ? row[13].toString() : "",
                        soggetto1_luogonascita,
                        row[15] != null ? row[15].toString() : "",
                        row[16] != null ? row[16].toString() : "",
                        row[17] != null ? row[17].toString() : "",
                        row[18] != null ? row[18].toString() : "",
                        row[19] != null ? row[19].toString() : "",
                        row[20] != null ? row[20].toString() : "",
                        row[21] != null ? row[21].toString() : "",
                        soggetto2_luogonascita,
                        row[23] != null ? row[23].toString() : "",
                        row[24] != null ? row[24].toString() : "",
                        row[25] != null ? row[25].toString() : "",
                        row[26] != null ? row[26].toString() : ""
                );
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return out;
    }

    public HashMap<String, String> getAllegatoA(String username) {
        HashMap<String, String> map = new HashMap<>();
        try {
            ArrayList<Comuni_rc> comuni_rc = query_comuni_rc();
            ArrayList<Attivita_rc> aree = query_aree_rc();
            ArrayList<Fontifin_rc> fonti = query_fontifin_rc();
            ArrayList<Disponibilita_rc> disponibilita = query_disponibilita_rc();

            Query q = connessioneDB.em.createNativeQuery("SELECT * FROM AllegatoA WHERE username = :username");
            q.setParameter("username", username);

            @SuppressWarnings("unchecked")
            List<Object[]> results = q.getResultList();

            if (!results.isEmpty()) {
                // Ottenimento dinamico dei nomi delle colonne usando metadati di JPA (via TupleQuery)
                Query tq = connessioneDB.em.createNativeQuery("SELECT * FROM AllegatoA WHERE username = :username", Tuple.class
                );
                tq.setParameter("username", username);
                @SuppressWarnings("unchecked")
                List<Tuple> tupleList = tq.getResultList();

                if (!tupleList.isEmpty()) {
                    Tuple t = tupleList.get(0);

                    // Inizializza la mappa con i nomi delle colonne
                    for (TupleElement<?> element : t.getElements()) {
                        String columnName = element.getAlias();
                        map.put(columnName, "");
                    }

                    // Elaborazione valori
                    SortedSet<String> indici = new TreeSet<>(map.keySet());
                    for (String ind : indici) {
                        try {
                            Object rawValue = t.get(ind);
                            String valore = rawValue != null ? rawValue.toString().toUpperCase().trim() : "";
                            String valore1 = valore;

                            if (ind.startsWith("citta") && !valore.equals("")) {
                                Comuni_rc c0 = comuni_rc.stream()
                                        .filter(c1 -> c1.getId() == parseIntR(valore))
                                        .findAny().orElse(null);
                                if (c0 != null) {
                                    valore1 = c0.getNome();
                                }
                            } else if (ind.startsWith("regione") && !valore.equals("")) {
                                Comuni_rc c0 = comuni_rc.stream()
                                        .filter(c1 -> c1.getCodiceregione().equals(valore))
                                        .findAny().orElse(null);
                                if (c0 != null) {
                                    valore1 = c0.getRegione();
                                }
                            } else if (ind.startsWith("provincia") && !valore.equals("")) {
                                Comuni_rc c0 = comuni_rc.stream()
                                        .filter(c1 -> c1.getCodiceprovincia().equals(valore))
                                        .findAny().orElse(null);
                                if (c0 != null) {
                                    valore1 = c0.getProvincia();
                                }
                            } else if (ind.startsWith("titolo") && !valore.equals("")) {
                                Disponibilita_rc it1 = disponibilita.stream()
                                        .filter(c1 -> c1.getCodice() == parseIntR(valore))
                                        .findAny().orElse(new Disponibilita_rc(parseIntR(valore), valore));
                                valore1 = it1.getDescrizione();
                            } else if (ind.startsWith("finanziamento") && !valore.equals("")) {
                                Fontifin_rc it1 = fonti.stream()
                                        .filter(c1 -> c1.getCodice() == parseIntR(valore))
                                        .findAny().orElse(new Fontifin_rc(parseIntR(valore), valore));
                                valore1 = it1.getDescrizione();
                            } else if (ind.startsWith("area") && !valore.equals("")) {
                                Attivita_rc it1 = aree.stream()
                                        .filter(c1 -> c1.getCodice() == parseIntR(valore))
                                        .findAny().orElse(new Attivita_rc(parseIntR(valore), valore));
                                valore1 = it1.getDescrizione();
                            }

                            map.replace(ind, valore1);
                        } catch (Exception e) {
                            insertTracking("ERROR SYSTEM", estraiEccezione(e));
                        }
                    }
                }
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return map;
    }

    public List<AllegatoB> getAllegatoB(String username) {

        List<AllegatoB> out = new ArrayList<>();

        ArrayList<Inquadramento_rc> inquadr = query_inquadramento_rc();

        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT * FROM AllegatoB WHERE username = ? ORDER BY id", AllegatoB.class
            );
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<AllegatoB> results = query.getResultList();

            for (AllegatoB record : results) {

                String inquadramento = record.getInquadramento() != null ? record.getInquadramento().trim() : "";
                String inquadramento1 = inquadramento;

                if (!inquadramento.isEmpty()) {
                    Inquadramento_rc it1 = inquadr.stream()
                            .filter(c1 -> c1.getId() == parseIntR(inquadramento))
                            .findAny()
                            .orElse(new Inquadramento_rc(parseIntR(inquadramento), inquadramento));
                    inquadramento1 = it1.getDescrizione().toUpperCase();
                }

                out.add(new AllegatoB(
                        record.getUsername(),
                        record.getId(),
                        record.getNome(),
                        record.getCognome(),
                        record.getCF(),
                        record.getComune(),
                        record.getDatanascita(),
                        record.getSesso(),
                        record.getRegione(),
                        record.getMail(),
                        record.getPec(),
                        record.getTel(),
                        record.getTitolistudio(),
                        record.getQualifiche(),
                        record.getElencoenti(),
                        inquadramento1
                ));
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }

        return out;
    }

    public AllegatoB getAllegatoB(String username, String id) {
        AllegatoB out = null;

        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT * FROM AllegatoB WHERE username = ? AND id = ?", AllegatoB.class
            );
            query.setParameter(1, username);
            query.setParameter(2, id);

            @SuppressWarnings("unchecked")
            List<AllegatoB> results = query.getResultList();

            if (!results.isEmpty()) {
                AllegatoB record = results.get(0);
                out = new AllegatoB(
                        record.getUsername(),
                        record.getId(),
                        record.getNome(),
                        record.getCognome(),
                        record.getCF(),
                        record.getComune(),
                        record.getDatanascita(),
                        record.getSesso(),
                        record.getRegione(),
                        record.getMail(),
                        record.getPec(),
                        record.getTel(),
                        record.getTitolistudio(),
                        record.getQualifiche(),
                        record.getElencoenti(),
                        record.getInquadramento()
                );
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return out;
    }

    public List<AllegatoB1_field> alb1(String user, String iddoc) {
        List<AllegatoB1_field> al = new ArrayList<>();
        try {
            ArrayList<Items> unitamisura = query_unitamisura_rc();
            ArrayList<Attivita_docenti_rc> attivita = query_attivita_docenti_rc();
            ArrayList<Inquadramento_rc> inquadr = query_inquadramento_rc();
            ArrayList<Fontifin_rc> fonti = query_fontifin_rc();

            // Query nativa con EntityManager
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT * FROM AllegatoB1_field WHERE username = ? AND iddocente = ?", AllegatoB1_field.class
            );
            query.setParameter(1, user);
            query.setParameter(2, iddoc);

            @SuppressWarnings("unchecked")
            List<AllegatoB1_field> results = query.getResultList();

            for (AllegatoB1_field rs : results) {
                AllegatoB1_field alb1 = new AllegatoB1_field();

                String att = rs.getAttivita();
                Attivita_docenti_rc it_attivita = attivita.stream()
                        .filter(c1 -> c1.getCodice() == parseIntR(att))
                        .findAny()
                        .orElse(new Attivita_docenti_rc(parseIntR(att), att));
                alb1.setAttivita(it_attivita.getDescrizione());

                String inc = rs.getIncarico();
                Inquadramento_rc it_incarico = inquadr.stream()
                        .filter(c1 -> c1.getId() == parseIntR(inc))
                        .findAny()
                        .orElse(new Inquadramento_rc(parseIntR(inc), inc));
                alb1.setIncarico(it_incarico.getDescrizione());

                String fin = rs.getFinanziamento();
                Fontifin_rc it_finanziamento = fonti.stream()
                        .filter(c1 -> c1.getCodice() == parseIntR(fin))
                        .findAny()
                        .orElse(new Fontifin_rc(parseIntR(fin), fin));
                alb1.setFinanziamento(it_finanziamento.getDescrizione());

                alb1.setCommittente(rs.getCommittente());

                String[] durataSplit = rs.getDurata() != null ? rs.getDurata().split("-") : new String[]{"", ""};
                alb1.setDurata(durataSplit[0].trim());

                String um = durataSplit.length > 1 ? durataSplit[1].trim() : "";
                Items it_unitamisura = unitamisura.stream()
                        .filter(c1 -> c1.getCod().equals(um))
                        .findAny()
                        .orElse(new Items(um, um));
                alb1.setUm(it_unitamisura.getDescrizione());

                alb1.setIddocente(rs.getIddocente());
                alb1.setPeriodo(rs.getPeriodo());
                alb1.setRif(rs.getRif());
                alb1.setUsername(rs.getUsername());

                al.add(alb1);
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return al;
    }

    public boolean presenzaAllB1Field(String user, String iddoc) {
        boolean out = false;
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT username FROM AllegatoB1_field WHERE username = ? AND iddocente = ?");
            query.setParameter(1, user);
            query.setParameter(2, iddoc);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();

            out = !results.isEmpty();

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return out;
    }

    public int getDocentiAllegatoA(String username) {
        int out = -1;
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT numdocenti FROM AllegatoA WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<Number> results = query.getResultList();

            if (!results.isEmpty() && results.get(0) != null) {
                out = results.get(0).intValue();
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return out;
    }

    public ArrayList<String> getUsername() {
        ArrayList<String> al = new ArrayList<>();
        try {
            String sql = "SELECT username FROM usersvalori "
                    + "WHERE username IN (SELECT username FROM Domandecomplete) "
                    + "AND username NOT IN (SELECT username FROM bando_sicilia_mcn) "
                    + "GROUP BY username";

            Query query = connessioneDB.em.createNativeQuery(sql);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();

            al.addAll(results);

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return al;
    }

    public ArrayList<String[]> getDescDocumenti() {
        ArrayList<String[]> val = new ArrayList<>();
        try {
            String sql = "SELECT id, descrizione FROM doc_validi";
            Query query = connessioneDB.em.createNativeQuery(sql);

            @SuppressWarnings("unchecked")
            List<Object[]> results = query.getResultList();

            for (Object[] row : results) {
                String[] v1 = {row[0] != null ? row[0].toString() : "",
                    row[1] != null ? row[1].toString() : ""};
                val.add(v1);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return val;
    }

    public String expexcel_ricerca(String data_da, String data_a) {
        String generatedString = randomAlphabetic(7);
        ArrayList<String[]> documenti = getDescDocumenti();
        // try {
        // String sql = "SELECT * FROM bando_sicilia_mcn where coddomanda<>'-'";
        // if (!data_da.trim().equals("") && data_a.equals("")) {
        // sql = sql + " and dataconsegna like '" + data_da + "%'";
        // } else if (!data_da.trim().equals("") && !data_a.equals("")) {
        // sql = sql + " and dataconsegna>'" + data_da + " 00:00:00' and dataconsegna<'"
        // + data_a + " 23:59:59'";
        // }
        // PreparedStatement ps = this.c.prepareStatement(sql + " limit 1000");
        // ResultSet rs = ps.executeQuery();
        // XSSFWorkbook workbook = new XSSFWorkbook();
        // File xl = new File("/mnt/bando/bandoba0h8/temp/" + generatedString +
        // "bando_sicilia_mcn.xlsx");
        // if (rs.next()) {
        // XSSFSheet sheet = workbook.createSheet("DOMANDE CONSEGNATE");
        // XSSFFont font = workbook.createFont();
        // font.setFontName(HSSFFont.FONT_ARIAL);
        // font.setFontHeightInPoints((short) 12);
        // font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
        // XSSFCellStyle style1 = (XSSFCellStyle) workbook.createCellStyle();
        // style1.setFillBackgroundColor(new XSSFColor());
        // style1.setFillForegroundColor(new XSSFColor(new java.awt.Color(192, 192,
        // 192)));
        // style1.setFillPattern(CellStyle.SOLID_FOREGROUND);
        // style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
        // style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
        // style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
        // style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
        // style1.setFont(font);
        // XSSFFont font2 = workbook.createFont();
        // font2.setFontName(HSSFFont.FONT_ARIAL);
        // font2.setFontHeightInPoints((short) 12);
        // XSSFCellStyle style2 = (XSSFCellStyle) workbook.createCellStyle();
        // style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
        // style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
        // style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
        // style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
        // style2.setFont(font2);
        // int cntriga = 1;
        // Row rowP = sheet.createRow((short) cntriga);
        // Cell cl = rowP.createCell(1);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Codice domanda");
        // cl = rowP.createCell(2);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Username");
        // cl = rowP.createCell(3);
        // cl.setCellStyle(style1);
        // cl.setCellValue("SA già accreditato");
        // cl = rowP.createCell(4);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Cognome");
        // cl = rowP.createCell(5);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Nome");
        // cl = rowP.createCell(6);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Nato a");
        // cl = rowP.createCell(7);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Data nascita");
        // cl = rowP.createCell(8);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Carica societaria");
        // cl = rowP.createCell(9);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Società");
        // cl = rowP.createCell(10);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Comune sede");
        // cl = rowP.createCell(11);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Provincia sede");
        // cl = rowP.createCell(12);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Indirizzo sede");
        // cl = rowP.createCell(13);
        // cl.setCellStyle(style1);
        // cl.setCellValue("CAP sede");
        // cl = rowP.createCell(14);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Codice fiscale");
        // cl = rowP.createCell(15);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Partita iva/Codice fiscale SA");
        // cl = rowP.createCell(16);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Comune CCIAA");
        // cl = rowP.createCell(17);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Provincia CCIAA");
        // cl = rowP.createCell(18);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Numero REA");
        // cl = rowP.createCell(19);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Matricola Inps");
        // cl = rowP.createCell(20);
        // cl.setCellStyle(style1);
        // cl.setCellValue("PEC");
        // cl = rowP.createCell(21);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Email");
        // cl = rowP.createCell(22);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Idoneità");
        // cl = rowP.createCell(23);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Cellulare");
        // cl = rowP.createCell(24);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Tipo documento");
        // cl = rowP.createCell(25);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Numero documento");
        // cl = rowP.createCell(26);
        // cl.setCellStyle(style1);
        // cl.setCellValue("Data consegna");
        // rs.beforeFirst();
        // while (rs.next()) {
        // cntriga++;
        // rowP = sheet.createRow((short) cntriga);
        // cl = rowP.createCell(1);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("coddomanda"));
        // cl = rowP.createCell(2);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("username"));
        // cl = rowP.createCell(3);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("accreditato"));
        // cl = rowP.createCell(4);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("cognome").toUpperCase());
        // cl = rowP.createCell(5);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("nome").toUpperCase());
        // cl = rowP.createCell(6);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("nato_a").toUpperCase());
        // cl = rowP.createCell(7);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("data").toUpperCase());
        // cl = rowP.createCell(8);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("carica").toUpperCase());
        // cl = rowP.createCell(9);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("societa").toUpperCase());
        // cl = rowP.createCell(10);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("sedecomune").toUpperCase());
        // cl = rowP.createCell(11);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("sedeprovincia").toUpperCase());
        // cl = rowP.createCell(12);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("sedeindirizzo").toUpperCase());
        // cl = rowP.createCell(13);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("sedecap").toUpperCase());
        // cl = rowP.createCell(14);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("cf").toUpperCase());
        // cl = rowP.createCell(15);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("pivacf").toUpperCase());
        // cl = rowP.createCell(16);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("cciaacomune").toUpperCase());
        // cl = rowP.createCell(17);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("cciaaprovincia").toUpperCase());
        // cl = rowP.createCell(18);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("rea").toUpperCase());
        // cl = rowP.createCell(19);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("matricolainps").toUpperCase());
        // cl = rowP.createCell(20);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("pec").toUpperCase());
        // cl = rowP.createCell(21);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("mail").toUpperCase());
        // cl = rowP.createCell(22);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("idoneo").toUpperCase());
        // cl = rowP.createCell(23);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("cellulare").toUpperCase());
        //
        // cl = rowP.createCell(24);
        // cl.setCellStyle(style2);
        // cl.setCellValue(formatAL(rs.getString("tipdoc").toUpperCase(), documenti,
        // 1));
        // cl = rowP.createCell(25);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("docric"));
        // cl = rowP.createCell(26);
        // cl.setCellStyle(style2);
        // cl.setCellValue(rs.getString("dataconsegna").toUpperCase());
        // }
        // for (int c = 1; c < 60; c++) {
        // sheet.autoSizeColumn(c);
        // }
        // }
        // FileOutputStream out = new FileOutputStream(xl);
        // workbook.write(out);
        // out.close();
        // //String base64 = new
        // String(Base64.encodeBase64(FileUtils.readFileToByteArray(xl)));
        // return "/mnt/bando/bandoba0h8/temp/" + generatedString +
        // "bando_sicilia_mcn.xlsx";
        //
        // } catch (SQLException | IOException ex) {
        // ex.printStackTrace();  ex.printStackTrace();            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        // }
        return null;
    }

    public Domandecomplete domandeComplete(String cod, String username) {
        Domandecomplete dc = new Domandecomplete();
        try {
            String sql = "SELECT * FROM usersvalori WHERE codbando = '" + cod + "' AND username = '" + username + "'";
            List<Object[]> results = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object[] row : results) {
                String campo = (String) row[2];
                String valore = (String) row[3];

                dc.setCodbando(cod);
                dc.setUsername(username);

                switch (campo) {
                    case "accreditato":
                        dc.setAccreditato(valore);
                        break;
                    case "caricasoc":
                        dc.setCarica(valore);
                        break;
                    case "cell":
                        dc.setCellulare(valore);
                        break;
                    case "cf":
                        dc.setCf(valore);
                        break;
                    case "cognome":
                        dc.setCognome(valore);
                        break;
                    case "comunecciaa":
                        dc.setCciaacomune(valore);
                        break;
                    case "data":
                        dc.setData(valore);
                        break;
                    case "docric1":
                        dc.setDocric(valore);
                        break;
                    case "email":
                        dc.setMail(valore);
                        break;
                    case "idoneo":
                        dc.setIdoneo(valore);
                        break;
                    case "matricolainps":
                        dc.setMatricolainps(valore);
                        break;
                    case "nato":
                        dc.setNato_a(valore);
                        break;
                    case "nome":
                        dc.setNome(valore);
                        break;
                    case "pec":
                        dc.setPec(valore);
                        break;
                    case "piva":
                        dc.setPivacf(valore);
                        break;
                    case "proccciaa":
                        dc.setCciaaprovincia(valore);
                        break;
                    case "rea":
                        dc.setRea(valore);
                        break;
                    case "sedecap":
                        dc.setSedecap(valore);
                        break;
                    case "sedecomune":
                        dc.setSedecomune(valore);
                        break;
                    case "sedeindirizzo":
                        dc.setSedeindirizzo(valore);
                        break;
                    case "sedeprov":
                        dc.setSedeprovincia(valore);
                        break;
                    case "societa":
                        dc.setSocieta(valore);
                        break;
                    case "tipdoc1":
                        dc.setTipdoc(valore);
                        break;
                }

                // Set codice e data consegna della domanda completa
                String[] valoriDomandaCompleta = getCodiceDomanda(username);
                dc.setCoddomanda(valoriDomandaCompleta[0]);
                dc.setDataconsegna(valoriDomandaCompleta[1]);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }

        return dc;
    }

    public String[] getCodiceDomanda(String username) {
        String[] valori = new String[2];
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT id, timestamp FROM Domandecomplete WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<Object[]> results = query.getResultList();

            if (!results.isEmpty() && results.get(0) != null) {
                Object[] row = results.get(0);
                valori[0] = row[0] != null ? row[0].toString() : null;
                valori[1] = row[1] != null ? row[1].toString() : null;
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return valori;
    }

    public boolean isPresenzaDocumento(String username, String tipologia) {
        boolean out = false;
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT username FROM Docuserbandi WHERE username = ? AND codicedoc = ?");
            query.setParameter(1, username);
            query.setParameter(2, tipologia);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();

            out = !results.isEmpty();

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return out;
    }

    public boolean setStatoDomandaAccRif(String username, String stato, String protocollo, String motivazione, String decreto, String datadecreto) {
        try {
            BandoSiciliaMcn bando = connessioneDB.em.find(BandoSiciliaMcn.class,
                    username);

            if (bando != null && "S".equals(bando.getStatoDomanda())) {

                bando.setStatoDomanda(stato);
                bando.setProtocollo(protocollo);
                bando.setRigetto(motivazione);
                bando.setDecreto(decreto);
                bando.setDataDecreto(datadecreto);

                connessioneDB.em.merge(bando);

                return true;
            }

            return false;

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public String getDecretoDomandaInviata(String username) {
        String out = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT decreto, datadecreto FROM bando_sicilia_mcn WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<Object[]> results = query.getResultList();

            if (!results.isEmpty()) {
                Object[] row = results.get(0);
                String decreto = row[0] != null ? row[0].toString() : "-";
                String datadecreto = row[1] != null ? row[1].toString() : "-";
                if (!decreto.equals("-") && !datadecreto.equals("-")) {
                    out = decreto + " DEL " + datadecreto;
                }
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
            out = "";
        }
        return out;
    }

    public String[] getDecreto(String username) {
        String[] out = {"", ""};
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT decreto, datadecreto FROM bando_sicilia_mcn WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<Object[]> results = query.getResultList();
            if (!results.isEmpty()) {
                Object[] row = results.get(0);
                out[0] = row[0] != null ? row[0].toString() : "";
                out[1] = row[1] != null ? row[1].toString() : "";
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
            out[0] = "";
            out[1] = "";
        }
        return out;
    }

    public String getStatoDomandaInviata(String username) {
        String out = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT stato_domanda FROM bando_sicilia_mcn WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty()) {
                out = results.get(0);
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
            out = "";
        }
        return out;
    }

    public String getCodiceDomandaInviata(String username) {
        String out = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT coddomanda FROM bando_sicilia_mcn WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty()) {
                out = results.get(0);
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
            out = "";
        }
        return out;
    }

    public String getProtocolloDomandaInviata(String username) {
        String out = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT protocollo FROM bando_sicilia_mcn WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty()) {
                out = sanitizeInput(results.get(0).replaceAll("'", "''"));
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
            out = "";
        }
        return out;
    }

    public String getDataInvioDomanda(String username) {
        String datainvio = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT dataconsegna FROM bando_sicilia_mcn WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                datainvio = formatStringtoStringDate(results.get(0), timestampSQL, patternITA, false);
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return datainvio;
    }

    public boolean getStatoDomanda(String username) {
        boolean es = false;
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT username FROM bando_sicilia_mcn WHERE stato_domanda = 'A' AND username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            es = !results.isEmpty();

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return es;
    }

    public boolean insertDocumentUserConvenzioni(Docuserconvenzioni dub) {
        try {
            Docuserconvenzioni newDoc = new Docuserconvenzioni();

            newDoc.setCodbando(dub.getCodbando());
            newDoc.setUsername(dub.getUsername());
            newDoc.setCodicedoc(dub.getCodicedoc());
            newDoc.setPath(dub.getPath());

            connessioneDB.em.persist(newDoc);

            return true;

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public boolean verPresenzaConvenzioni(String username, String coddoc) {
        boolean es = false;
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT username FROM Docuserconvenzioni WHERE username = ? AND codicedoc = ?");
            query.setParameter(1, username);
            query.setParameter(2, coddoc);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            es = !results.isEmpty();

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return es;
    }

    public String getPathConvenzioni(String username, String coddoc) {
        String path = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT path FROM Docuserconvenzioni WHERE username = ? AND codicedoc = ?");
            query.setParameter(1, username);
            query.setParameter(2, coddoc);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                path = results.get(0);
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return path;
    }

    public boolean remDocConvenzioni(String username, String coddoc) {
        try {
            String jpql = "SELECT d FROM Docuserconvenzioni d WHERE d.username = :user AND d.codicedoc = :doc";

            List<Docuserconvenzioni> resultList = connessioneDB.em.createQuery(jpql, Docuserconvenzioni.class
            )
                    .setParameter("user", username)
                    .setParameter("doc", coddoc)
                    .getResultList();

            if (!resultList.isEmpty()) {
                Docuserconvenzioni docDaRimuovere = resultList.get(0);
                connessioneDB.em.remove(docDaRimuovere);
                return true;
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public boolean verificaPresenzaConvenzioni(String username, String coddoc) {
        boolean es = false;
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT username FROM Docuserconvenzioni WHERE username = ? AND codicedoc = ?");
            query.setParameter(1, username);
            query.setParameter(2, coddoc);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            es = !results.isEmpty();

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return es;
    }

    public int countDocumentConvenzioni(String username) {
        int count = 0;
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT COUNT(username) FROM Docuserconvenzioni WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<Number> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                count = results.get(0).intValue();
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return count;
    }

    public boolean setStatoInvioDocumenti(String username) {
        try {
            String jpql = "SELECT d FROM Docuserconvenzioni d WHERE d.username = :user";

            List<Docuserconvenzioni> documenti = connessioneDB.em.createQuery(jpql, Docuserconvenzioni.class
            )
                    .setParameter("user", username)
                    .getResultList();

            if (documenti.isEmpty()) {
                return false;
            }

            for (Docuserconvenzioni doc : documenti) {
                doc.setStato("1");
                connessioneDB.em.merge(doc);
            }

            return true;

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public boolean verificaInvioConvenzione(String username) {
        boolean es = false;
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT username FROM Docuserconvenzioni WHERE username = ? AND stato = '1'");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            es = !results.isEmpty();

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return es;
    }

    public String getDataInvioConvenzione(String username) {
        String data = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT tipodoc FROM Docuserconvenzioni WHERE username = ? AND sendmail = '1'");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                data = formatStringtoStringDate(results.get(0), timestampSQL, patternITA, false);
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return data;
    }

    public ArrayList<Docuserconvenzioni> getDocumentiConvenzioni(String username) {
        ArrayList<Docuserconvenzioni> al = new ArrayList<>();
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT * FROM Docuserconvenzioni WHERE username = ? AND stato = '1'");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<Object[]> results = query.getResultList();
            for (Object[] row : results) {
                Docuserconvenzioni d = new Docuserconvenzioni();
                d.setCodicedoc(row[2] != null ? row[2].toString() : "");
                d.setPath(row[3] != null ? row[3].toString() : "");
                d.setNote("-");
                d.setUsername(row[1] != null ? row[1].toString() : "");
                d.setDatacar(row[5] != null ? row[5].toString() : "");
                al.add(d);
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return al;
    }

    public boolean settaInvioEmailROMA(String username, String datainvio) {
        boolean es = false;

        try {
            Docuserconvenzioni doc = connessioneDB.em.find(Docuserconvenzioni.class,
                    username);

            if (doc != null) {
                doc.setSendMail("1");
                doc.setTipodoc(datainvio);

                connessioneDB.em.merge(doc);

                es = true;
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return es;
    }

    public String getInvioEmailROMA(String username) {
        String out = "0";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT sendmail FROM Docuserconvenzioni WHERE username = ? AND codicedoc = 'CONV'");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                out = results.get(0);
            }

        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return out;
    }

    // DOCUMENTAZIONE PROVENIENTE DA ROMA
    public boolean insertConvenzioneROMA(String username, String path) {
        try {
            ConvenzioniRoma nuovaConvenzione = new ConvenzioniRoma();

            nuovaConvenzione.setCodbando(bando);
            nuovaConvenzione.setUsername(username);
            nuovaConvenzione.setCodicedoc("CONVROMA");
            nuovaConvenzione.setPath(path);

            connessioneDB.em.persist(nuovaConvenzione);

            return true;

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return false;
    }

    public String getConvenzioneROMA(String username) {
        String pathRoma = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT path FROM convenzioniroma WHERE username = ? ORDER BY timestamp DESC LIMIT 1");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                pathRoma = results.get(0);
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return pathRoma;
    }

    public boolean isConvenzioneROMA(String username) {
        boolean exists = false;
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT username FROM convenzioniroma WHERE username = ? LIMIT 1");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            exists = !results.isEmpty();
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return exists;
    }

    public String getDatafirmaConvenzioneROMA(String username) {
        String data = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT timestamp FROM convenzioniroma WHERE username = ? ORDER BY timestamp DESC LIMIT 1");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<Object> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                data = formatStringtoStringDate(results.get(0).toString(), timestampSQL, patternITA, false);
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return data;
    }

    public String getCellUtente(String username) {
        String cell = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT cell FROM users WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                cell = results.get(0).trim();
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return cell;
    }

    public String getEmailUtente(String username) {
        String email = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT mail FROM users WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                email = results.get(0);
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return email;
    }

    public String[] getValoriPerEmail(String username) {
        String[] valori = new String[7];
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT username, coddomanda, protocollo, mail, societa, decreto, datadecreto "
                    + "FROM bando_sicilia_mcn WHERE username = ?");
            query.setParameter(1, username);

            @SuppressWarnings("unchecked")
            List<Object[]> results = query.getResultList();
            if (!results.isEmpty()) {
                Object[] row = results.get(0);
                for (int i = 0; i < row.length; i++) {
                    valori[i] = row[i] != null ? row[i].toString() : null;
                }
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return valori;
    }

    public String getCF_user(String user) {
        String valore = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT valore FROM usersvalori WHERE username = ? AND campo = 'cfuser'");
            query.setParameter(1, user);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                valore = results.get(0);
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return valore;
    }

    public String getCF(String user) {
        String valore = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT valore FROM usersvalori WHERE username = ? AND campo = 'cf'");
            query.setParameter(1, user);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                valore = results.get(0);
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return valore;
    }

    public String getRagioneSociale(String user) {
        String valore = "";
        try {
            Query query = connessioneDB.em.createNativeQuery(
                    "SELECT valore FROM usersvalori WHERE username = ? AND campo = 'societa'");
            query.setParameter(1, user);

            @SuppressWarnings("unchecked")
            List<String> results = query.getResultList();
            if (!results.isEmpty() && results.get(0) != null) {
                valore = sanitizeInput(results.get(0).replaceAll("'", "''"));
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return valore;
    }

    public ArrayList<Ateco> query_ateco(String com) {
        ArrayList<Ateco> out = new ArrayList<>();
        try {
            String sql = "SELECT * FROM ateco_cr WHERE codice LIKE ? OR descrizione LIKE ? ORDER BY descrizione";
            List<Object[]> resultList = connessioneDB.em.createNativeQuery(sql)
                    .setParameter(1, "%" + com + "%")
                    .setParameter(2, "%" + com + "%")
                    .getResultList();

            for (Object[] row : resultList) {
                String codice = row[0].toString();
                String descrizione = row[1].toString();
                Ateco c1 = new Ateco(codice, descrizione);
                if (descrizione.trim().equalsIgnoreCase(com.trim())) {
                    out.add(0, c1);
                } else {
                    out.add(c1);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Comuni_rc> query_comuninazioni_rc(String com) {
        ArrayList<Comuni_rc> out = new ArrayList<>();
        try {
            // Query sui comuni
            String sqlComuni = "SELECT * FROM comuni_rc WHERE nome LIKE '%" + com + "%' ORDER BY nome";
            List<Object[]> comuniResults = connessioneDB.em.createNativeQuery(sqlComuni).getResultList();
            for (Object[] row : comuniResults) {
                Comuni_rc c1 = new Comuni_rc(
                        ((Number) row[0]).intValue(),
                        row[1].toString().trim(),
                        row[2].toString().trim(),
                        row[3].toString().trim(),
                        row[4].toString().trim(),
                        row[5].toString().trim(),
                        row[6].toString().trim()
                );
                if (c1.getNome().equalsIgnoreCase(com.trim())) {
                    out.add(0, c1);
                } else {
                    out.add(c1);
                }
            }

            // Query sulle nazioni
            String sqlNazioni = "SELECT * FROM nazioni_rc WHERE nome LIKE '%" + com + "%' ORDER BY nome";
            List<Object[]> nazioniResults = connessioneDB.em.createNativeQuery(sqlNazioni).getResultList();
            for (Object[] row : nazioniResults) {
                Comuni_rc c1 = new Comuni_rc(
                        999999 + ((Number) row[0]).intValue(),
                        row[2].toString(),
                        row[1].toString(),
                        "00",
                        "EE",
                        "00",
                        "EE"
                );
                if (c1.getNome().equalsIgnoreCase(com.trim())) {
                    out.add(0, c1);
                } else {
                    out.add(c1);
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }

        return out;
    }

    public ArrayList<Comuni_rc> query_comuni_rc(String com) {
        ArrayList<Comuni_rc> out = new ArrayList<>();
        try {
            String sql = "SELECT * FROM comuni_rc WHERE nome LIKE ? ORDER BY nome";
            List<Object[]> resultList = connessioneDB.em.createNativeQuery(sql)
                    .setParameter(1, "%" + com + "%")
                    .getResultList();

            for (Object[] row : resultList) {
                Comuni_rc c1 = new Comuni_rc(
                        ((Number) row[0]).intValue(),
                        row[1].toString().trim(),
                        row[2].toString().trim(),
                        row[3].toString().trim(),
                        row[4].toString().trim(),
                        row[5].toString().trim(),
                        row[6].toString().trim()
                );

                if (c1.getNome().equalsIgnoreCase(com.trim())) {
                    out.add(0, c1);
                } else {
                    out.add(c1);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Prov_rc> query_province_rc() {
        ArrayList<Prov_rc> out = new ArrayList<>();
        try {
            String sql = "SELECT codiceprovincia, provincia FROM comuni_rc GROUP BY codiceprovincia";
            List<Object[]> resultList = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object[] row : resultList) {
                out.add(new Prov_rc(row[0].toString(), row[1].toString()));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Prov_rc> query_regione_rc() {
        ArrayList<Prov_rc> out = new ArrayList<>();
        try {
            String sql = "SELECT codiceregione, regione FROM comuni_rc GROUP BY regione";
            List<Object[]> resultList = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object[] row : resultList) {
                out.add(new Prov_rc(row[0].toString(), row[1].toString()));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Comuni_rc> query_nazioni_rc() {
        ArrayList<Comuni_rc> out = new ArrayList<>();
        try {
            String sql = "SELECT * FROM nazioni_rc ORDER BY nome";
            List<Object[]> resultList = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object[] row : resultList) {
                out.add(new Comuni_rc(
                        999999 + ((Number) row[0]).intValue(),
                        row[2].toString(),
                        row[1].toString(),
                        "00",
                        "EE",
                        "00",
                        "EE"
                ));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Nazioni_rc> query_nazioni_rc2() {
        ArrayList<Nazioni_rc> out = new ArrayList<>();
        try {
            List<Nazioni_rc> resultList = connessioneDB.em.createQuery("SELECT n FROM Nazioni_rc n ORDER BY n.nome", Nazioni_rc.class)
                    .getResultList();

            out.addAll(resultList);

            if (!out.isEmpty()) {
                return out;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Comuni_rc> query_comuni_rc() {
        ArrayList<Comuni_rc> out = new ArrayList<>();

        try {
            List<Comuni_rc> results = connessioneDB.em.createQuery("SELECT c FROM Comuni_rc c", Comuni_rc.class
            )
                    .getResultList();
            out.addAll(results);
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Fontifin_rc> query_fontifin_rc() {
        ArrayList<Fontifin_rc> out = new ArrayList<>();

        try {
            List<Fontifin_rc> results = connessioneDB.em.createQuery("SELECT f FROM Fontifin_rc f", Fontifin_rc.class
            )
                    .getResultList();
            out.addAll(results);
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Attivita_rc> query_aree_rc() {
        ArrayList<Attivita_rc> out = new ArrayList<>();

        try {
            List<Attivita_rc> results = connessioneDB.em.createQuery("SELECT a FROM Attivita_rc a", Attivita_rc.class
            )
                    .getResultList();
            out.addAll(results);
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Titolistudio_rc> query_titolistudio_rc() {
        ArrayList<Titolistudio_rc> out = new ArrayList<>();

        try {
            List<Titolistudio_rc> results = connessioneDB.em.createQuery("SELECT t FROM Titolistudio_rc t", Titolistudio_rc.class
            )
                    .getResultList();
            out.addAll(results);
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Qualificazione_rc> query_qualificazione_rc() {
        ArrayList<Qualificazione_rc> out = new ArrayList<>();

        try {
            List<Qualificazione_rc> results = connessioneDB.em.createQuery("SELECT q FROM Qualificazione_rc q", Qualificazione_rc.class
            )
                    .getResultList();
            out.addAll(results);
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Inquadramento_rc> query_inquadramento_rc() {
        ArrayList<Inquadramento_rc> out = new ArrayList<>();

        try {
            List<Inquadramento_rc> results = connessioneDB.em.createQuery("SELECT i FROM Inquadramento_rc i", Inquadramento_rc.class
            )
                    .getResultList();
            out.addAll(results);
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Disponibilita_rc> query_disponibilita_rc() {
        ArrayList<Disponibilita_rc> out = new ArrayList<>();

        try {
            List<Disponibilita_rc> results = connessioneDB.em.createQuery("SELECT d FROM Disponibilita_rc d", Disponibilita_rc.class
            )
                    .getResultList();
            out.addAll(results);
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public ArrayList<Attivita_docenti_rc> query_attivita_docenti_rc() {
        ArrayList<Attivita_docenti_rc> out = new ArrayList<>();

        try {
            List<Attivita_docenti_rc> results = connessioneDB.em.createQuery("SELECT a FROM Attivita_docenti_rc a", Attivita_docenti_rc.class
            )
                    .getResultList();
            out.addAll(results);
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public void deletesessionid(String sid) {
        try {
            connessioneDB.em.getTransaction().begin();
            TypedQuery<SessionId> query = connessioneDB.em.createQuery("SELECT s FROM SessionId s WHERE s.sessionId = :sid", SessionId.class)
                    .setParameter("sid", sid);

            SessionId session = null;

            if (!query.getResultList().isEmpty()) {
                session = query.getResultList().get(0);
            }

            if (session != null) {
                connessioneDB.em.remove(session);
            }

            connessioneDB.em.getTransaction().commit();
        } catch (Exception ex) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
    }

    public void newsessionid(String user, String sid, String time) {
        try {
            String jpqlSelect = "SELECT s.sessionid FROM Sessionid s WHERE s.user = :user ORDER BY s.time DESC";

            List<String> result = connessioneDB.em.createQuery(jpqlSelect, String.class
            )
                    .setParameter("user", user)
                    .setMaxResults(1)
                    .getResultList();

            if (!result.isEmpty()) {
                String lastSessionId = result.get(0);
                HttpSessionCollector.destroy(lastSessionId);
            }

            connessioneDB.em.getTransaction().begin();

            SessionId nuovaSessione = new SessionId();
            nuovaSessione.setSessionId(sid);
            nuovaSessione.setUser(user);
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            LocalDateTime ldt = LocalDateTime.parse(time, formatter);
            nuovaSessione.setTime(ldt);

            connessioneDB.em.persist(nuovaSessione);

            connessioneDB.em.getTransaction().commit();

        } catch (Exception ex) {
            try {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
            } catch (Exception e) {
                insertTracking("ERROR SYSTEM", estraiEccezione(e));
            }
        }
    }

    public Faq getFAQ(String idfaq) {
        Faq out = null;
        try {
            String jpql = "SELECT f FROM Faq f WHERE f.idfaq = :faqId";

            out
                    = connessioneDB.em.createQuery(jpql, Faq.class
                    )
                            .setParameter("faqId", parseIntR(idfaq))
                            .getSingleResult();
        } catch (Exception ex) {
            ex.printStackTrace();
            insertTracking("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public List<Faq> elencoFAQ(String stato) {
        String jpql;

        if (stato != null && !stato.isEmpty()) {
            jpql = "SELECT f FROM Faq f WHERE f.tipo = :stato_tipo ORDER BY f.date_ask";
        } else {
            jpql = "SELECT f FROM Faq f WHERE f.tipo <> 3 ORDER BY f.tipo, f.date_ask";

        }

        try {
            TypedQuery<Faq> query = connessioneDB.em.createQuery(jpql, Faq.class
            );

            if (stato != null && !stato.isEmpty()) {
                try {
                    int statoInt = Integer.parseInt(stato);
                    query.setParameter("stato_tipo", statoInt);
                } catch (NumberFormatException e) {
                    return Collections.emptyList();
                }
            }

            return query.getResultList();

        } catch (Exception ex) {
            ex.printStackTrace();
            return Collections.emptyList();
        }
    }

    private static String getResultSetString(ResultSet resultset, String colName) {
        try {
            String v = resultset.getString(colName);
            if (resultset.wasNull()) {
                return "";
            }
            if (v != null) {
                return v.trim();
            }
        } catch (SQLException ex) {
        }
        return "";
    }

    public boolean delete_faq(String idfaq) {
        try {
            connessioneDB.em.getTransaction().begin();

            Faq faqToDelete = connessioneDB.em.find(Faq.class,
                    idfaq);

            if (faqToDelete != null) {
                faqToDelete.setTipo(3);

                connessioneDB.em.merge(faqToDelete);

                connessioneDB.em.getTransaction().commit();
                return true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
                return false;
            }

        } catch (Exception e) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public boolean edit_faq(String idfaq, String domanda_mod, String risposta, String usernamerisposta) {
        try {
            String date_answer = curdate();
            connessioneDB.em.getTransaction().begin();

            Faq faqToEdit = connessioneDB.em.find(Faq.class,
                    idfaq);

            if (faqToEdit != null) {
                faqToEdit.setDate_answer(date_answer);
                faqToEdit.setDomanda_mod(domanda_mod);
                faqToEdit.setRisposta(risposta);
                faqToEdit.setTipo(2);
                faqToEdit.setUsernamerisposta(usernamerisposta);

                connessioneDB.em.merge(faqToEdit);

                connessioneDB.em.getTransaction().commit();
                return true;
            } else {
                if (connessioneDB.em.getTransaction().isActive()) {
                    connessioneDB.em.getTransaction().rollback();
                }
                return false;
            }

        } catch (Exception e) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public boolean addFaq(String domanda, String risposta, String usernamesoggetto, String tipo) {
        try {
            String date_ask = curdate();

            connessioneDB.em.getTransaction().begin();

            Faq nuovaFaq = new Faq();

            nuovaFaq.setDate_ask(date_ask);
            nuovaFaq.setDomanda(domanda);
            nuovaFaq.setDomanda_mod(domanda);
            nuovaFaq.setUsernamesoggetto(usernamesoggetto);

            if ("1".equals(tipo)) {
                nuovaFaq.setDate_answer(date_ask);
                nuovaFaq.setRisposta(risposta);
                nuovaFaq.setTipo(2);
                nuovaFaq.setUsernamerisposta(usernamesoggetto);
            } else {
                nuovaFaq.setTipo(1);
            }

            connessioneDB.em.persist(nuovaFaq);

            connessioneDB.em.getTransaction().commit();
            return true;

        } catch (Exception e) {
            if (connessioneDB.em.getTransaction().isActive()) {
                connessioneDB.em.getTransaction().rollback();
            }
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return false;
    }

    public String[] excelreport() {
        try {
            String sql = "SELECT aggiornamento, content FROM excelreport ORDER BY aggiornamento DESC LIMIT 1";
            Object[] result = (Object[]) connessioneDB.em.createNativeQuery(sql).getSingleResult();

            if (result != null) {
                String[] out = {formatStringtoStringDate(result[0].toString(), timestampSQL, timestampITA, false), result[1].toString()};
                return out;
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return null;
    }

    public List<String> elencoaccreditati() {
        List<String> out = new LinkedList<>();
        try {
            String sql = "SELECT DISTINCT UPPER(valore) FROM usersvalori "
                    + "WHERE (campo='cf' OR campo='piva') AND username IN "
                    + "(SELECT DISTINCT(username) FROM bando_sicilia_mcn WHERE stato_domanda <> 'R')";
            List<?> results = connessioneDB.em.createNativeQuery(sql).getResultList();

            for (Object obj : results) {
                out.add(obj.toString());
            }
        } catch (Exception e) {
            insertTracking("ERROR SYSTEM", estraiEccezione(e));
        }
        return out;
    }

}
