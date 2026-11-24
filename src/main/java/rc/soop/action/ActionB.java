/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package rc.soop.action;

import static com.google.common.base.Splitter.on;
import static rc.soop.action.Pdf_new.nullaosta;
import rc.soop.db.Db_Bando;
import rc.soop.entity.AllegatoB;
import rc.soop.entity.AllegatoB1;
import rc.soop.entity.AllegatoB1_field;
import rc.soop.entity.AllegatoC2;
import rc.soop.entity.Comuni_rc;
import rc.soop.entity.Docbandi;
import rc.soop.entity.DocumentiDocente;
import rc.soop.entity.Docuserbandi;
import rc.soop.entity.Docuserconvenzioni;
import rc.soop.entity.Domandecomplete;
import rc.soop.entity.Faq;
import rc.soop.entity.FileDownload;
import rc.soop.entity.Items;
import rc.soop.entity.Prov_rc;
import rc.soop.entity.Registrazione;
import rc.soop.entity.Reportistica;
import rc.soop.entity.UserValoriReg;
import rc.soop.entity.Attivita_rc;
import rc.soop.entity.Attivita_docenti_rc;
import rc.soop.entity.Titolistudio_rc;
import static rc.soop.util.Utility.createDir;
import static rc.soop.util.Utility.estraiEccezione;
import static rc.soop.util.Utility.formatStringtoStringDate;
import static rc.soop.util.Utility.parseIntR;
import static rc.soop.util.Utility.sanitizePath;
import static rc.soop.util.Utility.zipListFiles;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import static java.util.Arrays.asList;
import java.util.HashMap;
import java.util.List;
import static org.apache.commons.codec.binary.Base64.encodeBase64String;
import static org.apache.commons.io.FileUtils.readFileToByteArray;
import static org.apache.commons.io.FilenameUtils.getExtension;
import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomNumeric;
import org.apache.commons.lang3.StringUtils;
import static org.apache.commons.lang3.StringUtils.capitalize;
import static org.apache.commons.lang3.StringUtils.stripAccents;
import org.apache.tika.Tika;
import org.joda.time.DateTime;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import rc.soop.entity.ElencoBandi;
import rc.soop.entity.Fontifin_rc;
import rc.soop.entity.Inquadramento_rc;
import rc.soop.entity.Nazioni_rc;
import rc.soop.entity.Qualificazione_rc;
import rc.soop.entity.UserBando;
import static rc.soop.util.EncryptionUtil.decrypt;

/**
 *
 * @author raffaele
 */
public class ActionB {

    public static void trackingAction(String username, String azione) {
        Db_Bando dbb = new Db_Bando();
        dbb.insertTracking(username, azione);

    }

    public static boolean verificaBando(String cod) {
        Db_Bando dbb = new Db_Bando();
        boolean bo = dbb.bandoAttivoRaf(cod);

        return bo;
    }

    public static Domandecomplete isPresenteDomandaCompleta(String bando, String username) {
        Db_Bando dbb = new Db_Bando();
        Domandecomplete dc = dbb.isPresenteDomandaCompleta(bando, username);

        return dc;
    }

    public static Domandecomplete isDomandaCompletaConsolidata(String bando, String username) {
        Db_Bando dbb = new Db_Bando();
        Domandecomplete dc = dbb.isDomandaCompletaConsolidata(bando, username);

        return dc;
    }

    public static List<Registrazione> listaCampiReg(String bando, String az) {
        Db_Bando dbb = new Db_Bando();
        List<Registrazione> bo = new ArrayList<>();
        if (az == null) {
            bo = dbb.listaCampiReg(bando, "registrazione");
        }

        return bo;
    }

    public static List<String[]> province() {
        Db_Bando db = new Db_Bando();
        List<String[]> desc = db.getAllProvince();

        return desc;
    }

    public static ArrayList<String[]> comuni() {
        Db_Bando db = new Db_Bando();
        ArrayList<String[]> desc = db.comuni();

        return desc;
    }

    public static List<Items> tipoDoc() {
        Db_Bando db = new Db_Bando();
        List<Items> desc = db.getTipoDoc();

        return desc;
    }

    public static String getDescrizioneBando(String cod) {
        Db_Bando dbb = new Db_Bando();
        String bo = dbb.getDescrizioneBando(cod);

        return capitalize(bo);
    }

    public static String getHTMLBando(String cod) {
        Db_Bando dbb = new Db_Bando();
        String bo = dbb.getHTMLBando(cod);

        return bo;
    }

    public static String getDescrizioneAltroAllUser(String cod) {
        Db_Bando dbb = new Db_Bando();
        String bo = dbb.getDescrizioneAltroAll(cod);

        return bo;
    }

    public static String descr_bandoaperto(String cod) {
        Db_Bando dbb = new Db_Bando();
        String bo = dbb.descr_bandoaperto(cod);

        return bo;
    }

    public static ElencoBandi descr_bandochiuso(String cod) {
        Db_Bando dbb = new Db_Bando();
        ElencoBandi bo = dbb.descr_bandochiuso(cod);

        return bo;
    }

    public static String getScadenzaBando(String cod) {
        Db_Bando dbb = new Db_Bando();
        String bo = dbb.getScadenzaBando(cod);

        String pat1 = "yyyy-MM-dd";
        String pat2 = "dd/MM/yyyy";
        boolean ts = false;

        if (bo.length() > 10) {
            pat1 = "yyyy-MM-dd HH:mm:ss";
            pat2 = "dd/MM/yyyy  HH:mm:ss";
            ts = true;
        }

        return formatStringtoStringDate(bo, pat1, pat2, ts);
    }

    public static String generateUsername(String nome, String cognome) {
        nome = stripAccents(nome).replaceAll("[^a-zA-Z0-9]", "");
        cognome = stripAccents(cognome).replaceAll("[^a-zA-Z0-9]", "");
        String result;
        if (nome.length() > 1) {
            result = StringUtils.substring(nome, 0, 1).toUpperCase(); // First char
        } else {
            result = randomAlphabetic(1).toUpperCase();
        }
        if (cognome.length() > 5) {
            result += cognome.substring(0, 5).toUpperCase();
        } else {
            result += cognome.toUpperCase();
        }
        result += randomNumeric(4);
        return result;
    }

    public static ArrayList<Docbandi> listaDocRichiesti(String cod) {
        Db_Bando dbb = new Db_Bando();
        ArrayList<Docbandi> liout = dbb.listaDocRichiestiBando(cod);

        return liout;
    }

    public static ArrayList<String[]> listacodDocRichiesti(Db_Bando db, String bandorif, String username) {
        ArrayList<String[]> liout = new ArrayList<>();
        ArrayList<String[]> listart = db.listaCodDocRichiestiBando(bandorif);
        for (int i = 0; i < listart.size(); i++) {
//            if (getSino(username).equals("SI")) {
//                if (listart.get(i)[0].equals("DOCR") || listart.get(i)[0].equals("DONL")) {
//                    liout.add(listart.get(i));
//                }
//            } else {
//                if (listart.get(i)[0].equals("DOCR") || listart.get(i)[0].equals("DONLA")
//                        || listart.get(i)[0].equals("DONLB") || listart.get(i)[0].equals("ALB1")) {
            liout.add(listart.get(i));
//                }
//            }
        }
        return liout;
    }

    public static ArrayList<Docbandi> listaDocRichiesti(Db_Bando db, String bandorif, String username) {
        ArrayList<Docbandi> liout = new ArrayList<>();
        ArrayList<Docbandi> listart = db.listaDocRichiestiBando2(bandorif, username);
        for (int i = 0; i < listart.size(); i++) {
            Docbandi dbb = listart.get(i);
            UserBando ub = db.getUserByUsername(username);

            if (ub.getSpid().equals("SI") && dbb.getSpid().equals("SI")) {
                if (dbb.getSpid().equals("NO")) {
                    liout.add(dbb);
                }
            } else {
                liout.add(dbb);
            }

//            if (getSino(username).equals("SI")) {
//                if (listart.get(i).getCodicedoc().equals("DOCR") || listart.get(i).getCodicedoc().equals("DONL")) {
//                    liout.add(dbb);
//                }
//            } else {
//                if (listart.get(i).getCodicedoc().equals("DOCR") 
//                        || listart.get(i).getCodicedoc().equals("DONLA")
//                        || listart.get(i).getCodicedoc().equals("DONLB") 
//                        || listart.get(i).getCodicedoc().equals("ALB1")) {
        }
//                }
//            }

        return liout;
    }

    public static ArrayList<Docbandi> listaDocRichiesti(String bandorif, String username) {
        ArrayList<Docbandi> liout = new ArrayList<>();
        Db_Bando db = new Db_Bando();
        ArrayList<Docbandi> listart = db.listaDocRichiestiBando(bandorif);

        for (int i = 0; i < listart.size(); i++) {
            Docbandi dbb = listart.get(i);
            if (getSino(username).equals("SI")) {
                if (listart.get(i).getCodicedoc().equals("DOCR") || listart.get(i).getCodicedoc().equals("DONL")) {
                    liout.add(dbb);
                }
            } else {
                if (listart.get(i).getCodicedoc().equals("DOCR") || listart.get(i).getCodicedoc().equals("DONLA")
                        || listart.get(i).getCodicedoc().equals("DONLB") || listart.get(i).getCodicedoc().equals("ALB1")) {
                    liout.add(dbb);
                }
            }
        }
        return liout;
    }

    public static List<Docuserbandi> listaDocuserbando(String cod, String username) {
        Db_Bando dbb = new Db_Bando();
        List<Docuserbandi> liout = dbb.listaDocUserBando(cod, username);

        return liout;
    }

    public static ArrayList<Docuserbandi> listaDocUserBando_nofilemcn(String cod, String username) {
        Db_Bando dbb = new Db_Bando();
        ArrayList<Docuserbandi> liout = dbb.listaDocUserBando_nofilemcn(cod, username);

        return liout;
    }

    public static List<Docuserbandi> listaDocuserbando(String cod, String username, String coddoc) {
        Db_Bando dbb = new Db_Bando();
        List<Docuserbandi> liout = dbb.listaDocUserBando(cod, username, coddoc);

        return liout;
    }

    public static Docuserbandi docUserBando(String cod, String username, String codicedoc) {
        Db_Bando dbb = new Db_Bando();
        Docuserbandi du = dbb.docUserBando(cod, username, codicedoc, "-", "-");

        return du;
    }

    public static ArrayList<String[]> listaTipiAll(String bando) {
        Db_Bando dbb = new Db_Bando();
        ArrayList<String[]> li = dbb.getListaAllBando(bando);

        return li;
    }

    public static ArrayList<String[]> listaTipiAllRUP(String bando) {
        Db_Bando dbb = new Db_Bando();
        ArrayList<String[]> li = dbb.getListaAllBandoRUP(bando);

        return li;
    }

    public static List<String[]> occupazione() {
        Db_Bando dbb = new Db_Bando();
        List<String[]> li = dbb.occupazione();

        return li;
    }

    public static ArrayList<Reportistica> getListReports(String bandorif) {
        Db_Bando db = new Db_Bando();
        ArrayList<Reportistica> li = db.listareports(bandorif);

        return li;
    }

    public static boolean domandaAnnullata(String bandorif, String username) {
        Db_Bando db = new Db_Bando();
        boolean is = db.isDomandaAnnullata(bandorif, username);

        return is;
    }

    public static String[] comune(String bandorif, String username) {
        Db_Bando db = new Db_Bando();
        ArrayList<UserValoriReg> lista = db.listaValoriUserbando(bandorif, username);
        ArrayList<String[]> comuni = db.comuni();

        for (int i = 0; i < lista.size(); i++) {
            UserValoriReg uvr = lista.get(i);
            if (uvr.getCampo().equals("comuni")) {
                for (int k = 0; k < comuni.size(); k++) {
                    if (comuni.get(k)[0].equals(uvr.getValore())) {
                        return comuni.get(k);
                    }
                }
            }
        }
        return null;
    }

    public static String getValoreCampo(ArrayList<UserValoriReg> lista, String nomecampo) {
        for (int i = 0; i < lista.size(); i++) {
            UserValoriReg uvr = lista.get(i);
            if (uvr.getCampo().equals(nomecampo)) {
                return uvr.getValore();
            }
        }
        return "";
    }

    public static int getDimMaxFiles() {
        Db_Bando db = new Db_Bando();
        int x = parseIntR(db.getPath("dim"));

        return x;
    }

    public static String getDimMaxFilesEtichetta() {
        Db_Bando db = new Db_Bando();
        String x = (db.getPath("dimetichetta"));

        return x;
    }

    public static boolean esisteusrnamedomande(String username) {
        Db_Bando db = new Db_Bando();
        boolean x = db.esisteusrnamedomande(username);

        return x;
    }

    public static boolean esisteAllegatoA(String username) {
        Db_Bando db = new Db_Bando();
        boolean x = db.esisteAllegatoA(username);

        return x;
    }

    public static boolean esisteAllegatoB(String username) {
        Db_Bando db = new Db_Bando();
        boolean x = db.esisteAllegatoB(username);

        return x;
    }

    public static boolean esisteAllegatoB1(String username) {
        Db_Bando db = new Db_Bando();
        boolean x = db.esisteAllegatoB1(username);

        return x;
    }

    public static boolean esisteAllegatoC2(String username) {
        Db_Bando db = new Db_Bando();
        boolean x = db.esisteAllegatoC2(username);

        return x;
    }

    public static boolean remdatiAllegatoA(String username) {
        Db_Bando db = new Db_Bando();
        boolean x = db.remdatiAllegatoA(username);

        return x;
    }

    public static boolean remdatiAllegatoB(String username) {
        Db_Bando db = new Db_Bando();
        boolean x = db.remdatiAllegatoB(username);

        return x;
    }

    public static boolean remdatiAllegatoC2(String username) {
        Db_Bando db = new Db_Bando();
        boolean x = db.remdatiAllegatoC2(username);

        return x;
    }

    public static boolean invioattivo(String bando) {
        Db_Bando db = new Db_Bando();
        boolean x = db.invioattivo(bando);

        return x;
    }

    public static String getPath(String id) {
        Db_Bando db = new Db_Bando();
        String path = db.getPath(id);

        return path;
    }

    public static ArrayList<String[]> statieur() {
        Db_Bando db = new Db_Bando();
        ArrayList<String[]> desc = db.getAllStatiEur();

        return desc;
    }

    public static ArrayList<String[]> Sesso() {
        Db_Bando db = new Db_Bando();
        ArrayList<String[]> desc = db.getSesso();

        return desc;
    }

    public static ArrayList<String> SiNo() {
        ArrayList<String> desc = new ArrayList<>();
        desc.add("NO");
        desc.add("SI");
        return desc;
    }

    public static List<Domandecomplete> getDomandeComplete(String a, String b, String stato) {
        Db_Bando db = new Db_Bando();
        List<Domandecomplete> desc = db.listaconsegnatestato(a, b, stato);

        return desc;
    }

    public static String[] excelreport() {
        Db_Bando db = new Db_Bando();
        String[] desc = db.excelreport();

        return desc;
    }

    public static String getSino(String username) {
        Db_Bando db = new Db_Bando();
        String var = db.getSiNo(username);

        return var;
    }

    public static String getTipoSoggetto(String username) {
        Db_Bando db = new Db_Bando();
        String var = db.getTipoSoggetto(username);

        return var;
    }

    public static boolean insAllegatoA(
            //PUNTO 1
            String username, String soggettosingolo, String costituenda, String costituita, String rete, String consorzio,
            String accreditata, String iscrizione,
            //PUNTO 2
            String numaule,
            //AULA 1
            String indirizzo1, String citta1,
            String provincia1, String regioneaula1, String titolo1, String estremi1, String accreditamento1,
            String responsabile1, String mailresponsabile1, String telresponsabile1,
            String amministrativo1, String mailamministrativo1, String telamministrativo1,
            //AULA 2
            String indirizzo2, String citta2,
            String provincia2, String regioneaula2, String titolo2, String estremi2, String accreditamento2,
            String responsabile2, String mailresponsabile2, String telresponsabile2,
            String amministrativo2, String mailamministrativo2, String telamministrativo2,
            //AULA 3
            String indirizzo3, String citta3,
            String provincia3, String regioneaula3, String titolo3, String estremi3, String accreditamento3,
            String responsabile3, String mailresponsabile3, String telresponsabile3,
            String amministrativo3, String mailamministrativo3, String telamministrativo3,
            //AULA 4
            String indirizzo4, String citta4,
            String provincia4, String regioneaula4, String titolo4, String estremi4, String accreditamento4,
            String responsabile4, String mailresponsabile4, String telresponsabile4,
            String amministrativo4, String mailamministrativo4, String telamministrativo4,
            //AULA 5
            String indirizzo5, String citta5,
            String provincia5, String regioneaula5, String titolo5, String estremi5, String accreditamento5,
            String responsabile5, String mailresponsabile5, String telresponsabile5,
            String amministrativo5, String mailamministrativo5, String telamministrativo5,
            //ESPERIENZE
            //PUNTO 4
            String pec,
            //PUNTO 5
            String numdocenti,
            //PRIVACY
            String privacy1, String privacy2,
            //ELENCOENTI
            String elencoenti, String numiscrreg
    ) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.insAllegatoA(
                username,
                //PUNTO 1
                soggettosingolo, costituenda, costituita, rete, consorzio,
                accreditata, iscrizione,
                //PUNTO 2
                numaule,
                //AULA 1
                indirizzo1, citta1,
                provincia1, regioneaula1, titolo1, estremi1, accreditamento1,
                responsabile1, mailresponsabile1, telresponsabile1,
                amministrativo1, mailamministrativo1, telamministrativo1,
                //AULA 2
                indirizzo2, citta2,
                provincia2, regioneaula2, titolo3, estremi2, accreditamento2,
                responsabile2, mailresponsabile2, telresponsabile2,
                amministrativo2, mailamministrativo2, telamministrativo2,
                //AULA 3
                indirizzo3, citta3,
                provincia3, regioneaula3, titolo3, estremi3, accreditamento3,
                responsabile3, mailresponsabile3, telresponsabile3,
                amministrativo3, mailamministrativo3, telamministrativo3,
                //AULA 4
                indirizzo4, citta4,
                provincia4, regioneaula4, titolo4, estremi4, accreditamento4,
                responsabile4, mailresponsabile4, telresponsabile4,
                amministrativo4, mailamministrativo4, telamministrativo4,
                //AULA 5
                indirizzo5, citta5,
                provincia5, regioneaula5, titolo5, estremi5, accreditamento5,
                responsabile5, mailresponsabile5, telresponsabile5,
                amministrativo5, mailamministrativo5, telamministrativo5,
                //PUNTO 4
                pec,
                //PUNTO 5
                numdocenti,
                //PRIVACY
                privacy1, privacy2,
                elencoenti, numiscrreg);

        return ctrl;
    }

    public static boolean insertAllegatoC2(AllegatoC2 dainserire) {
        String datetime = curtime();
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.insertAllegatoC2(dainserire, datetime);

        return ctrl;
    }

    public static boolean insAllegatoB(List<AllegatoB> dainserire) {
        String datetime = curtime();
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.insAllegatoB(dainserire, datetime);

        return ctrl;
    }

    public static boolean removeAllDocUserBando(String codbando, String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.removeAllDocUserBando(codbando, username);

        return ctrl;
    }

    public static boolean removeSingleDocUserBando(String codbando, String username, String codicedoc, String tipologia) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.removeSingleDocUserBando(codbando, username, codicedoc, tipologia);

        return ctrl;
    }

    public static boolean verificaDomandaCompleta(String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.verificaDomandaCompleta(username);

        return ctrl;
    }

    public static boolean insAllegatoB1(String idallegato_b1, String username,
            String allegatocv,
            String allegatodr,
            String allegatob1) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.insAllegatoB1(idallegato_b1, username, allegatocv, allegatodr, allegatob1);

        return ctrl;
    }

    public static boolean isPresenzaAllegatoB1(String idallegato_b1, String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.isPresenzaAllegatoB1(idallegato_b1, username);

        return ctrl;
    }

    public static ArrayList<AllegatoB1> getAllegatoB1(String username, String id) {
        Db_Bando db = new Db_Bando();
        ArrayList<AllegatoB1> desc = db.getAllegatoB1(username, id);

        return desc;
    }

    public static boolean delAllegatiDocenti(String username, String id) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.delAllegatiDocenti(username, id);

        return ctrl;
    }

    public static boolean insertDocUserBando(Docuserbandi dub) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.insertDocUserBando(dub);

        return ctrl;
    }

    public static ArrayList<DocumentiDocente> listaDocUserBandoDocenti(String username, boolean withcontent) {
        Db_Bando db = new Db_Bando();
        ArrayList<DocumentiDocente> desc = db.listaDocUserBandoDocenti(username, withcontent);

        return desc;
    }

    public static String listaDocUserBandoDocenti(String username, String cod, String iddocente) {
        Db_Bando db = new Db_Bando();
        String desc = db.listaDocUserBandoDocenti(username, cod, iddocente);

        return desc;
    }

    public static boolean delAllAllegatiDocenti(String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.delAllAllegatiDocenti(username);

        return ctrl;
    }

    public static boolean esisteAllegatoB1Field(String username, int iddocente) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.esisteAllegatoB1Field(username, iddocente);

        return ctrl;
    }

    public static boolean insAllegatoB1Field(String iddocente, String username, String periodo, String durata, String incarico,
            String finanziamento, String attivita, String committente, String rif) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.insAllegatoB1Field(iddocente, username, periodo, durata, incarico, finanziamento, attivita, committente, rif);

        return ctrl;

    }

    public static boolean delAllegatoB1Field(String id, String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.delAllegatoB1Field(id, username);

        return ctrl;
    }

    public static boolean delAllegatoB1Field(String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.delAllegatoB1Field(username);

        return ctrl;
    }

    public static HashMap<String, String> getAllegatoA(String username) {
        Db_Bando db = new Db_Bando();
        HashMap<String, String> a = db.getAllegatoA(username);

        return a;
    }

    public static List<AllegatoB> getAllegatoB(String username) {
        Db_Bando db = new Db_Bando();
        List<AllegatoB> allegatoB = db.getAllegatoB(username);

        return allegatoB;
    }

    public static AllegatoB getAllegatoB(String username, String id) {
        Db_Bando db = new Db_Bando();
        AllegatoB allegatoB = db.getAllegatoB(username, id);

        return allegatoB;
    }

    public static boolean isDomandaPresente(String bandorif, String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.isDomandaPresente(bandorif, username);

        return ctrl;
    }

    public static List<AllegatoB1_field> alb1(String user, String iddoc) {
        Db_Bando db = new Db_Bando();
        List<AllegatoB1_field> al = db.alb1(user, iddoc);

        return al;
    }

    public static boolean presenzaAllB1Field(String user, String iddoc) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.presenzaAllB1Field(user, iddoc);

        return ctrl;
    }

    public static int getDocentiAllegatoA(String username) {
        Db_Bando db = new Db_Bando();
        int x = db.getDocentiAllegatoA(username);

        return x;
    }

    public static boolean isPresenteUsername(String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.isPresenteUsername(username);

        return ctrl;
    }

    public static boolean isPresenzaDocumento(String username, String tipologia) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.isPresenzaDocumento(username, tipologia);

        return ctrl;
    }

    public static boolean setStatoDomandaAccRif(String username, String stato, String protocollo, String motivazione, String decreto, String datadecreto) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.setStatoDomandaAccRif(username, stato, protocollo, motivazione, decreto, datadecreto);

        return ctrl;
    }

    public static boolean getStatoDomanda(String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.getStatoDomanda(username);

        return ctrl;
    }
    public static boolean getDocumentoFirmato(String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.getDocumentoFirmato(username);

        return ctrl;
    }
    public static Docuserbandi getDocumentoFirmato2(String username) {
        Db_Bando db = new Db_Bando();
        Docuserbandi ctrl = db.getDocumentoFirmato2(username);
        return ctrl;
    }

    public static String getStatoDomandaInviata(String username) {
        Db_Bando db = new Db_Bando();
        String ctrl = db.getStatoDomandaInviata(username);

        return ctrl;
    }

    public static String getDataInvioDomanda(String username) {
        Db_Bando db = new Db_Bando();
        String ctrl = db.getDataInvioDomanda(username);

        return ctrl;
    }

    public static String getProtocolloDomandaInviata(String username) {
        Db_Bando db = new Db_Bando();
        String ctrl = db.getProtocolloDomandaInviata(username);

        return ctrl;
    }

    public static String getDecretoDomandaInviata(String username) {
        Db_Bando db = new Db_Bando();
        String ctrl = db.getDecretoDomandaInviata(username);

        return ctrl;
    }

    public static boolean insertDocumentUserConvenzioni(Docuserconvenzioni dub) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.insertDocumentUserConvenzioni(dub);

        return ctrl;
    }

    public static boolean verPresenzaConvenzioni(String username, String coddoc) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.verPresenzaConvenzioni(username, coddoc);

        return ctrl;
    }

    public static String getPathConvenzioni(String username, String coddoc) {
        Db_Bando db = new Db_Bando();
        String path = db.getPathConvenzioni(username, coddoc);

        return path;
    }

    public static boolean remDocConvenzioni(String username, String coddoc) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.remDocConvenzioni(username, coddoc);

        return ctrl;
    }

    public static boolean verificaPresenzaConvenzioni(String username, String coddoc) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.verificaPresenzaConvenzioni(username, coddoc);

        return ctrl;
    }

    public static int countDocumentConvenzioni(String username) {
        Db_Bando db = new Db_Bando();
        int var = db.countDocumentConvenzioni(username);

        return var;
    }

    public static boolean setStatoInvioDocumenti(String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.setStatoInvioDocumenti(username);

        return ctrl;
    }

    public static boolean verificaInvioConvenzione(String username) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.verificaInvioConvenzione(username);

        return ctrl;
    }

    public static String getDataInvioConvenzione(String username) {
        Db_Bando db = new Db_Bando();
        String ctrl = db.getDataInvioConvenzione(username);

        return ctrl;
    }

    public static ArrayList<Docuserconvenzioni> getDocumentiConvenzioni(String username) {
        Db_Bando db = new Db_Bando();
        ArrayList<Docuserconvenzioni> al = db.getDocumentiConvenzioni(username);

        return al;
    }

    public static ArrayList<Prov_rc> query_province_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Prov_rc> al = db.query_province_rc();

        return al;
    }

    public static ArrayList<Prov_rc> query_regione_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Prov_rc> al = db.query_regione_rc();

        return al;
    }

    public static ArrayList<Comuni_rc> query_comuni_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Comuni_rc> al = db.query_comuni_rc();

        return al;
    }

    public static ArrayList<Comuni_rc> query_nazioniecomuni_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Comuni_rc> al1 = db.query_comuni_rc();
        ArrayList<Comuni_rc> al2 = db.query_nazioni_rc();

        ArrayList<Comuni_rc> al = new ArrayList<>();
        al.addAll(al1);
        al.addAll(al2);
        return al;
    }

    public static ArrayList<Nazioni_rc> query_nazioni_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Nazioni_rc> al = db.query_nazioni_rc2();
        return al;
    }

    public static ArrayList<Fontifin_rc> query_fontifin_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Fontifin_rc> al = db.query_fontifin_rc();

        return al;
    }

    public static ArrayList<Attivita_rc> query_aree_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Attivita_rc> al = db.query_aree_rc();

        return al;
    }

    public static ArrayList<Titolistudio_rc> query_titolistudio_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Titolistudio_rc> al = db.query_titolistudio_rc();

        return al;
    }

    public static ArrayList<Qualificazione_rc> query_qualificazione_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Qualificazione_rc> al = db.query_qualificazione_rc();

        return al;
    }

    public static ArrayList<Items> query_unitamisura_rc() {
        ArrayList<Items> al = new ArrayList<>();
        al.add(new Items("gg", "GIORNI"));
        al.add(new Items("mm", "MESI"));
        al.add(new Items("aa", "ANNI"));
        return al;
    }

    public static ArrayList<Items> query_statodomanda_rc() {
        ArrayList<Items> al = new ArrayList<>();

        al.add(new Items("S", "NON PROCESSATA"));
        al.add(new Items("A", "APPROVATA"));
        al.add(new Items("R", "RIGETTATA"));
        al.add(new Items("A1", "CONVENZIONE SA"));
        al.add(new Items("A3", "IN ATTESA FIRMA ENM"));
        al.add(new Items("A2", "SA ATTIVO"));
        return al;
    }

    public static ArrayList<Inquadramento_rc> query_inquadramento_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Inquadramento_rc> al = db.query_inquadramento_rc();

        return al;
    }

    public static List<Faq> elencoFAQ(String stato) {
        Db_Bando db = new Db_Bando();
        List<Faq> al = db.elencoFAQ(stato);

        return al;
    }

    public static Faq getFAQ(String id) {
        Db_Bando db = new Db_Bando();
        Faq al = db.getFAQ(id);

        return al;
    }

    public static ArrayList<Attivita_docenti_rc> query_attivita_docenti_rc() {
        Db_Bando db = new Db_Bando();
        ArrayList<Attivita_docenti_rc> al = db.query_attivita_docenti_rc();

        return al;
    }

    public static boolean settaInvioEmailROMA(String username) {
        Db_Bando db = new Db_Bando();
        //////////////////////////////////////////////////////
        String date = db.curtime();
        boolean ctrl = db.settaInvioEmailROMA(username, date);

        return ctrl;
    }

    public static String getInvioEmailROMA(String username) {
        Db_Bando db = new Db_Bando();
        String ctrl = db.getInvioEmailROMA(username);

        return ctrl;
    }

    public static String curtime() {
        Db_Bando db = new Db_Bando();
        String ctrl = db.curtime();

        return ctrl;
    }

    // ROMA
    public static boolean insertConvenzioneROMA(String username, String path) {
        Db_Bando db = new Db_Bando();
        boolean ctrl = db.insertConvenzioneROMA(username, path);

        return ctrl;
    }

    public static String getConvenzioneROMA(String username) {
        Db_Bando db = new Db_Bando();
        String path = db.getConvenzioneROMA(username);

        return path;
    }

    public static String getDatafirmaConvenzioneROMA(String username) {
        Db_Bando db = new Db_Bando();
        String path = db.getDatafirmaConvenzioneROMA(username);

        return path;
    }

    public static String[] getValoriPerEmail(String coddomanda) {
        Db_Bando db = new Db_Bando();
        String var[] = db.getValoriPerEmail(coddomanda);

        return var;
    }

    public static String getRagioneSociale(String user) {
        Db_Bando db = new Db_Bando();
        String ragsoc = db.getRagioneSociale(user);

        return ragsoc;
    }

    public static void deletesessionid(String sessionid) {
        Db_Bando db = new Db_Bando();
        db.deletesessionid(sessionid);

    }

    public static void newsessionid(String sessionid, String user, String time) {
        Db_Bando db = new Db_Bando();
        db.newsessionid(user, sessionid, time);

    }

    public static String preparefileforupload(File file) {
        try {
            File allowedDir = new File("/mnt/mcn/test/temp/").getCanonicalFile();

            File canonicalFile = file.getCanonicalFile();

            if (!canonicalFile.getPath().startsWith(allowedDir.getPath())) {
                throw new IllegalArgumentException("Invalid file path: not in allowed directory");
            }

            String mimeType = new Tika().detect(canonicalFile);
            String content = Base64.getEncoder().encodeToString(readFileToByteArray(canonicalFile));
            return canonicalFile.getName() + "###" + mimeType + "###" + content;

        } catch (Exception ex) {
            trackingAction("SYSTEM", estraiEccezione(ex));
            return "FILE ERROR";
        }
    }

    public static boolean checkfileuploadmultiplo(String[] file) {
        List<String> sp2 = asList(file);
        if (sp2.size() == 3) {
            List<String> sp_A = on("###").splitToList(sp2.get(0));
            List<String> sp_B = on("###").splitToList(sp2.get(1));
            List<String> sp_C = on("###").splitToList(sp2.get(2));

            if (getExtension(sp_A.get(0)).toLowerCase().contains("pdf")
                    || getExtension(sp_A.get(0)).toLowerCase().contains("p7m")) {
                if (getExtension(sp_B.get(0)).toLowerCase().contains("pdf")
                        || getExtension(sp_B.get(0)).toLowerCase().contains("p7m")) {
                    if (getExtension(sp_C.get(0)).toLowerCase().contains("pdf")
                            || getExtension(sp_C.get(0)).toLowerCase().contains("p7m")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static FileDownload preparefilefordownload(String path) {
        try {
            if (path != null) {
                List<String> spl = on("###").splitToList(path);
                if (spl.size() == 3) {
                    return new FileDownload(spl.get(0), spl.get(1), spl.get(2));
                }
            }
        } catch (Exception e) {
            trackingAction("ERROR SYSTEM", estraiEccezione(e));
        }
        return null;
    }

    public static String encodeB64(File file) {
        try {
            return encodeBase64String(readFileToByteArray(file));
        } catch (IOException ex) {
            return "FILE ERROR";
        }
    }

    public static List<FileDownload> lista_file_Convenzione(String username, String protocollo, String ragsoc) {
        List<FileDownload> out = new ArrayList<>();
        try {
            Db_Bando db = new Db_Bando();
            ArrayList<Docuserconvenzioni> aldocumenti = db.getDocumentiConvenzioni(username);

            Docuserconvenzioni conv = aldocumenti.stream().filter(d1 -> d1.getCodicedoc().contains("CONV")).findAny().orElse(null);
            if (conv != null) {
                FileDownload nullaosta = preparefilefordownload(preparefileforupload(nullaosta(username, protocollo, ragsoc, new DateTime())));
                FileDownload convenzione = preparefilefordownload(conv.getPath());
                out.add(convenzione);
                out.add(nullaosta);
            }
        } catch (Exception ex) {
            trackingAction("ERROR SYSTEM", estraiEccezione(ex));
        }
        return out;
    }

    public static File creaZip_Convenzione(String username, String protocollo, String ragsoc) {
        try {
            ArrayList<FileDownload> ff = new ArrayList<>();
            Db_Bando db = new Db_Bando();
            ArrayList<Docuserconvenzioni> aldocumenti = db.getDocumentiConvenzioni(username);

            File no = nullaosta(username, protocollo, ragsoc, new DateTime());

            for (Docuserconvenzioni doc : aldocumenti) {
                if (!doc.getPath().equals("-")) {
                    if (doc.getCodicedoc().contains("CONV")) {
                        ff.add(preparefilefordownload(sanitizePath(doc.getPath())));
                    }
                }
            }
            if (no != null) {
                ff.add(preparefilefordownload(preparefileforupload(no)));
            }

            Db_Bando dbb = new Db_Bando();
            String pathtemp = dbb.getPath("pathtemp");

            // Sanitize and validate the path
            pathtemp = sanitizePath(pathtemp);
            if (!isPathInDirectory(pathtemp, "/allowed/temp/directory")) {
                throw new IllegalArgumentException("Invalid path");
            }

            createDir(pathtemp);
            String name = "CONV_" + username + new DateTime().toString("yyyyMMddHHmmssSSS") + ".zip";
            File zipout = new File(pathtemp, name); // Use the constructor to handle file separator

            if (zipListFiles(ff, zipout)) {
                return zipout;
            }
        } catch (Exception ex) {
            trackingAction("ERROR SYSTEM", estraiEccezione(ex));
        }
        return null;
    }

    // Helper method to check if a path is within a specified directory
    private static boolean isPathInDirectory(String path, String directory) {
        Path dirPath = Paths.get(directory).toAbsolutePath().normalize();
        Path filePath = Paths.get(path).toAbsolutePath().normalize();
        return filePath.startsWith(dirPath);
    }

    public static List<String> elencoaccreditati() {
        Db_Bando dbb = new Db_Bando();
        List<String> list1 = dbb.elencoaccreditati();

        return list1;

    }

}
