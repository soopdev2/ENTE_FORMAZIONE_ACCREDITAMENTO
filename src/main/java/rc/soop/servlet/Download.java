/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package rc.soop.servlet;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import rc.soop.action.ActionB;
import static rc.soop.action.ActionB.getAllegatoB1;
import static rc.soop.action.ActionB.getConvenzioneROMA;
import static rc.soop.action.ActionB.getPath;
import static rc.soop.action.ActionB.getPathConvenzioni;
import static rc.soop.action.ActionB.listaDocUserBando_nofilemcn;
import static rc.soop.action.ActionB.listaDocuserbando;
import static rc.soop.action.ActionB.preparefilefordownload;
import static rc.soop.action.ActionB.trackingAction;
import static rc.soop.action.Pdf_new.allegatoA_fase1;
import static rc.soop.action.Pdf_new.allegatoB1;
import static rc.soop.action.Pdf_new.allegatoB_fase1;
import static rc.soop.action.Pdf_new.allegatoC;
import rc.soop.db.Db_Bando;
import rc.soop.entity.AllegatoB1;
import rc.soop.entity.Docuserbandi;
import rc.soop.entity.FileDownload;
import rc.soop.util.Utility;
import static rc.soop.util.Utility.createDir;
import static rc.soop.util.Utility.estraiEccezione;
import static rc.soop.util.Utility.getRequestValue;
import static rc.soop.util.Utility.redirect;
import static rc.soop.util.Utility.sanitizeInput;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import static java.lang.String.format;
import static java.nio.file.Files.probeContentType;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.apache.commons.codec.binary.Base64;
import static org.apache.commons.codec.binary.Base64.decodeBase64;
import org.apache.commons.io.FileUtils;
import org.joda.time.DateTime;
import rc.soop.Enum.FirmaEnum;
import static rc.soop.action.Constant.bando;
import static rc.soop.action.Constant.extdocx;
import static rc.soop.action.Constant.extpdf;
import rc.soop.entity.Docbandi;
import rc.soop.entity.UserBando;
import static rc.soop.util.EncryptionUtil.decrypt;
import static rc.soop.util.EncryptionUtil.encrypt;
import static rc.soop.util.Utility.mergeFilesToPdf;

/**
 *
 * @author raffaele
 */
@SuppressWarnings("serial")
public class Download extends HttpServlet {

    protected void guidabando(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String b64 = getPath("pdf.guida");
        if (b64 != null) {
            response.setContentType("application/pdf");
            String headerKey = "Content-Disposition";
            String headerValue = format("attachment; filename=\"%s\"", "Manuale Candidato.pdf");
            response.setHeader(headerKey, headerValue);
            try (OutputStream outStream = response.getOutputStream()) {
                outStream.write(decodeBase64(b64));
            }
        } else {
            redirect(request, response, "page_fnf.html");
        }
    }

    protected void guidaConvenzioni(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String b64 = getPath("pdf.guidaconvenzione");
        if (b64 != null) {
            trackingAction(request.getSession().getAttribute("username").toString(), "Download File Manuale Gestione Convenzioni");
            response.setContentType("application/pdf");
            String headerKey = "Content-Disposition";
            String headerValue = format("attachment; filename=\"%s\"", "Manuale Gestione Convenzioni.pdf");
            response.setHeader(headerKey, headerValue);
            try (OutputStream outStream = response.getOutputStream()) {
                outStream.write(decodeBase64(b64));
            }
        } else {
            redirect(request, response, "page_fnf.html");
        }
    }

    protected void avvisobando(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String b64 = getPath("pdf.avviso");
        if (b64 != null) {
            trackingAction(request.getSession().getAttribute("username").toString(), "Download File Avviso");
            response.setContentType("application/pdf");
            String headerKey = "Content-Disposition";
            String headerValue = format("attachment; filename=\"%s\"", "Avviso YISU 2122.pdf");
            response.setHeader(headerKey, headerValue);
            try (OutputStream outStream = response.getOutputStream()) {
                outStream.write(decodeBase64(b64));
            }
        } else {
            redirect(request, response, "page_fnf.html");
        }
    }

    protected void viewFileConvenzioniRUP(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String codicedoc = request.getParameter("tipologia").replaceAll("'", "''");
        String username = request.getParameter("userdoc").replaceAll("'", "''");
        String b64 = getPathConvenzioni(username, codicedoc);
        if (b64 != null) {
            FileDownload fw = preparefilefordownload(b64);
            if (fw != null) {
                trackingAction(request.getSession().getAttribute("username").toString(), "Download File " + fw.getName());
                String mimeType = fw.getMimeType();
                if (mimeType == null) {
                    mimeType = "application/octet-stream";
                }
                response.setContentType(mimeType);
                String headerKey = "Content-Disposition";
                String headerValue = format("attachment; filename=\"%s\"", Utility.sanitizeInput(fw.getName()));
                response.setHeader(Utility.sanitizeInput(headerKey), headerValue);
                try (OutputStream outStream = response.getOutputStream()) {
                    outStream.write(decodeBase64(fw.getContent()));
                }
            } else {
                redirect(request, response, "page_fnf.html");
            }
        } else {
            redirect(request, response, "page_fnf.html");
        }
    }

    protected void viewFileConvenzioni(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getSession().getAttribute("username").toString();
        String codicedoc = getRequestValue(request, "codicedoc");
        String b64 = getPathConvenzioni(username, codicedoc);
        if (b64 != null) {
            FileDownload fw = preparefilefordownload(b64);
            if (fw != null) {
                trackingAction(request.getSession().getAttribute("username").toString(), "Download File " + fw.getName());
                String mimeType = fw.getMimeType();
                if (mimeType == null) {
                    mimeType = "application/octet-stream";
                }
                response.setContentType(mimeType);
                String headerKey = "Content-Disposition";
                String headerValue = format("attachment; filename=\"%s\"", Utility.sanitizeInput(fw.getName()));
                response.setHeader(Utility.sanitizeInput(headerKey), headerValue);
                try (OutputStream outStream = response.getOutputStream()) {
                    outStream.write(decodeBase64(fw.getContent()));
                }
            } else {
                redirect(request, response, "page_fnf.html");
            }
        } else {
            redirect(request, response, "page_fnf.html");
        }
    }

    //download docmento del bando
    protected void docbando(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String tipodoc = request.getParameter("tipodoc");
        String bandorif = request.getSession().getAttribute("bandorif").toString();
        String username = request.getSession().getAttribute("username").toString();

        Db_Bando dbb = new Db_Bando();
        String b64 = decrypt(dbb.getPathDocUserBando(bandorif, username, tipodoc));

        if (b64 != null) {
            FileDownload fw = preparefilefordownload(b64);
            if (fw != null) {
                trackingAction(request.getSession().getAttribute("username").toString(), "Download File " + fw.getName());
                String mimeType = fw.getMimeType();
                if (mimeType == null) {
                    mimeType = "application/octet-stream";
                }
                response.setContentType(mimeType);
                String headerKey = "Content-Disposition";
                String headerValue = format("attachment; filename=\"%s\"", sanitizeInput(fw.getName()));
                response.setHeader(Utility.sanitize(headerKey), headerValue);
                try (OutputStream outStream = response.getOutputStream()) {
                    outStream.write(decodeBase64(fw.getContent()));
                }
            } else {
                redirect(request, response, "page_fnf.html");
            }
        } else {
            redirect(request, response, "page_fnf.html");
        }
    }

    protected void docbandoconsrup(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String tipodoc = request.getParameter("tipodoc");
        String tipologia = request.getParameter("tipologia");
        String username = request.getParameter("userdoc");
        String note = request.getParameter("note");
        String bandorif = request.getSession().getAttribute("bandorif").toString();
        String path = request.getParameter("path");
        String filePath = "";

        if (path == null || path.trim().equals("")) {
            Db_Bando dbb = new Db_Bando();
            filePath = dbb.getPathDocUserBando(bandorif, username, tipodoc, tipologia, note);

        } else {
            filePath = path;
        }

        FileDownload fw = preparefilefordownload(decrypt(filePath));

        if (fw != null) {
            trackingAction(request.getSession().getAttribute("username").toString(), "Download File " + fw.getName());
            String mimeType = fw.getMimeType();
            if (mimeType == null) {
                mimeType = "application/octet-stream";
            }
            response.setContentType(mimeType);
            String headerKey = "Content-Disposition";
            String headerValue = format("attachment; filename=\"%s\"", fw.getName());
            response.setHeader(Utility.sanitizeInput(headerKey), Utility.sanitizeInput(headerValue));
            try (OutputStream outStream = response.getOutputStream()) {
                outStream.write(decodeBase64(fw.getContent()));
            }
        } else {
            redirect(request, response, "page_fnf.html");
        }

    }

    protected void docbandoconsConv(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = getRequestValue(request, "userdoc");
        if (username.equals("")) {
            username = request.getSession().getAttribute("username").toString();
        }
        String path = getRequestValue(request, "path");

        String filePath = "";
        if (path == null || path.trim().equals("")) {
            filePath = getConvenzioneROMA(username);
        } else {
            filePath = path;
        }

        FileDownload fw = preparefilefordownload(decrypt(filePath));

        if (fw != null) {
            trackingAction(request.getSession().getAttribute("username").toString(), "Download File " + fw.getName());
            String mimeType = fw.getMimeType();
            if (mimeType == null) {
                mimeType = "application/octet-stream";
            }
            response.setContentType(mimeType);
            String headerKey = "Content-Disposition";
            String headerValue = format("attachment; filename=\"%s\"", fw.getName());
            response.setHeader(Utility.sanitizeInput(headerKey), Utility.sanitizeInput(headerValue));
            try (OutputStream outStream = response.getOutputStream()) {
                outStream.write(decodeBase64(fw.getContent()));
            }
        } else {
            redirect(request, response, "page_fnf.html");
        }
    }

    protected void docbandoconsrupB1(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String username = getRequestValue(request, "username");
        String cod = getRequestValue(request, "cod");
        String indice = getRequestValue(request, "indice");

//        ArrayList<DocumentiDocente> dubd = ActionB.listaDocUserBandoDocenti(username, true);
        String content = ActionB.listaDocUserBandoDocenti(username, cod, indice);
//        if (cod.equals("ALB1")) {
//            content = dubd.get(indice).getB1();
//        } else if (cod.equals("CV")) {
//            content = dubd.get(indice).getCv();
//        } else if (cod.equals("DR")) {
//            content = dubd.get(indice).getDr();
//        }

        FileDownload fw = preparefilefordownload(content);
        if (fw != null) {
            trackingAction(request.getSession().getAttribute("username").toString(), "Download File " + fw.getName());
            String mimeType = fw.getMimeType();
            if (mimeType == null) {
                mimeType = "application/octet-stream";
            }
            response.setContentType(mimeType);
            String headerKey = "Content-Disposition";
            String headerValue = format("attachment; filename=\"%s\"", fw.getName());
            response.setHeader(Utility.sanitizeInput(headerKey), Utility.sanitizeInput(headerValue));
            try (OutputStream outStream = response.getOutputStream()) {
                outStream.write(decodeBase64(fw.getContent()));
            }
        } else {
            redirect(request, response, "page_fnf.html");
        }

    }

    protected void modellodoc(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (request.getSession().getAttribute("username") == null) {
            redirect(request, response, "home.jsp");
        } else {
            String tipodoc = sanitizeInput(request.getParameter("tipodoc").replaceAll("'", "''"));
            String username = request.getSession().getAttribute("username").toString();
            String bandorif = request.getSession().getAttribute("bandorif").toString();
            Db_Bando dbb = new Db_Bando();
            String pathtemp = dbb.getPath("pathtemp");
            String filePath = decrypt(dbb.getPathDocModello(bandorif, tipodoc));
            File downloadFile = null;
            String tiposoggetto = dbb.getTipoSoggetto(username);

            boolean pdf = true;
            switch (tipodoc) {
                case "DONLA": {
                    File f1 = allegatoA_fase1(username);
                    if (f1 != null) {
                        downloadFile = f1;
                    }
                    break;
                }
                case "DONLB": {
                    File f1 = allegatoB_fase1(username);
                    if (f1 != null) {
                        downloadFile = f1;
                    }
                    break;
                }
                case "DONLC": {
                    switch (tiposoggetto) {
                        case "soggettosingolo": {
                            downloadFile = new File(pathtemp + File.separator + tipodoc + "_" + Utility.generaId(50) + extdocx);
                            FileUtils.writeByteArrayToFile(Utility.sanitizeFile(downloadFile), Base64.decodeBase64(ActionB.getPath("allegatoc.1.soggettosingolo")));
                            break;
                        }
                        case "costituenda": {
                            downloadFile = new File(pathtemp + File.separator + tipodoc + "_" + Utility.generaId(50) + extdocx);
                            FileUtils.writeByteArrayToFile(Utility.sanitizeFile(downloadFile), Base64.decodeBase64(ActionB.getPath("allegatoc.2.costituenda")));
                            break;
                        }
                        case "costituita": {
                            downloadFile = new File(pathtemp + File.separator + tipodoc + "_" + Utility.generaId(50) + extdocx);
                            FileUtils.writeByteArrayToFile(Utility.sanitizeFile(downloadFile), Base64.decodeBase64(ActionB.getPath("allegatoc.3.costituita")));
                            break;
                        }
                        case "rete": {
                            downloadFile = new File(pathtemp + File.separator + tipodoc + "_" + Utility.generaId(50) + extdocx);
                            FileUtils.writeByteArrayToFile(Utility.sanitizeFile(downloadFile), Base64.decodeBase64(ActionB.getPath("allegatoc.4.rete")));
                            break;
                        }
                        case "consorzio": {
                            downloadFile = new File(pathtemp + File.separator + tipodoc + "_" + Utility.generaId(50) + extdocx);
                            FileUtils.writeByteArrayToFile(Utility.sanitizeFile(downloadFile), Base64.decodeBase64(ActionB.getPath("allegatoc.5.consorzio")));
                            break;
                        }
                        default:
                            downloadFile = null;
                            break;
                    }
                    break;
                }
                case "DONLD":
                case "DONLE":
                case "DONLF": {
                    if (filePath.startsWith("/")) {
                        downloadFile = new File(filePath);
                    } else {
                        downloadFile = new File(pathtemp + File.separator + tipodoc + "_" + Utility.generaId(50) + extdocx);
                        FileUtils.writeByteArrayToFile(Utility.sanitizeFile(downloadFile), Base64.decodeBase64(filePath));
                    }
                    break;
                }
                default: {
                    if (filePath.startsWith("/")) {
                        downloadFile = new File(filePath);
                    } else {
                        downloadFile = new File(pathtemp + File.separator + tipodoc + "_" + Utility.generaId(50) + ".pdf");
                        FileUtils.writeByteArrayToFile(Utility.sanitizeFile(downloadFile), Base64.decodeBase64(filePath));
                    }
                    break;
                }
            }

            if (downloadFile != null && Utility.sanitizeFile(downloadFile).exists()) {
                trackingAction(request.getSession().getAttribute("username").toString(), "Download File (con modello) " + downloadFile.getName());
                OutputStream outStream;
                try (FileInputStream inStream = new FileInputStream(Utility.sanitizeFile(downloadFile))) {
                    String mimeType = probeContentType(downloadFile.toPath());
                    if (mimeType == null) {
                        mimeType = "application/octet-stream";
                    }

                    response.setContentType(mimeType);
                    String headerKey = "Content-Disposition";
                    String headerValue = format("attachment; filename=\"%s\"", downloadFile.getName());
                    response.setHeader(Utility.sanitizeInput(headerKey), Utility.sanitizeInput(headerValue));
                    outStream = response.getOutputStream();
                    byte[] buffer = new byte[4096 * 4096];
                    int bytesRead = -1;
                    while ((bytesRead = inStream.read(buffer)) != -1) {
                        outStream.write(buffer, 0, bytesRead);
                    }
                }
                outStream.close();
            } else {
                redirect(request, response, "page_fnf.html");
            }
        }
    }

    protected void zipdomanda(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String bandorif = request.getSession().getAttribute("bandorif").toString();
        String username = sanitizeInput(request.getParameter("userdoc").replaceAll("'", "''"));
        String tipo = request.getSession().getAttribute("tipo").toString();

        Db_Bando dbb = new Db_Bando();
        String pathtemp = dbb.getPath("pathtemp");
        createDir(pathtemp);

        ArrayList<FileDownload> ff = new ArrayList<>();

        File pdfAnagrafica = null;
        try {
            UserBando user = dbb.getUserByUsername(username);

            if (user != null) {
                String nameAnagrafica = "RIEPILOGO_ANAGRAFICA_" + username + ".pdf";
                pdfAnagrafica = new File(pathtemp, "temp_anag_" + new DateTime().toString("yyyyMMddHHmmssSSS") + ".pdf");

                Document document = new Document();
                PdfWriter.getInstance(document, new FileOutputStream(pdfAnagrafica));
                document.open();

                Font fontTitolo = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
                Font fontSottoTitolo = new Font(Font.FontFamily.HELVETICA, 13, Font.BOLD);
                Font fontBold = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD);
                Font fontNormale = new Font(Font.FontFamily.HELVETICA, 11, Font.NORMAL);

                document.add(new Paragraph("RIEPILOGO DATI DOMANDA", fontTitolo));
                document.add(new Paragraph("Codice Bando: " + decrypt(user.getCodiceBando()), fontNormale));
                document.add(new Paragraph("Generato il: " + new DateTime().toString("dd/MM/yyyy HH:mm"), fontNormale));
                document.add(new Paragraph("-----------------------------------------------------------------------"));
                document.add(new Paragraph(" "));

                document.add(new Paragraph("DATI DEL RICHIEDENTE", fontSottoTitolo));
                document.add(new Paragraph(" "));

                document.add(new Paragraph("Nominativo: " + user.getNome() + " " + user.getCognome(), fontNormale));
                document.add(new Paragraph("Codice Fiscale: " + user.getCf(), fontNormale));
                document.add(new Paragraph("Sesso: " + user.getSesso() + " | Data di Nascita: " + user.getDataNascita(), fontNormale));
                document.add(new Paragraph("Luogo di Nascita: " + user.getLuogoNascita(), fontNormale));

                document.add(new Paragraph("Cellulare: " + user.getCell(), fontNormale));
                document.add(new Paragraph("Email: " + user.getMail(), fontNormale));
                document.add(new Paragraph("PEC: " + (user.getPec() != null ? user.getPec() : "N/D"), fontNormale));

                document.add(new Paragraph("Indirizzo: " + user.getIndirizzo() + ", " + user.getCap() + " " + user.getComune() + " (" + user.getProvincia() + ")", fontNormale));
                document.add(new Paragraph("Regione: " + user.getRegione(), fontNormale));

                document.add(new Paragraph("SPID ID: " + (user.getSpid() != null ? user.getSpid() : "N/D"), fontNormale));
                document.add(new Paragraph("Data Registrazione: " + user.getDatareg(), fontNormale));

                document.add(new Paragraph(" "));

                document.close();

                byte[] fileContent = FileUtils.readFileToByteArray(pdfAnagrafica);
                String encodedContent = new String(org.apache.commons.codec.binary.Base64.encodeBase64(fileContent));

                ff.add(new FileDownload(nameAnagrafica, "application/pdf", encodedContent));
            }
        } catch (Exception e) {
            trackingAction("ERROR PDF GEN", "Errore generazione PDF anagrafica: " + e.getMessage());
        }

        ArrayList<Docuserbandi> lid1 = new ArrayList<>();
        if (tipo.equals("0")) {
            lid1 = listaDocUserBando_nofilemcn(bandorif, username);
        } else if (tipo.equals("1")) {
            lid1 = (ArrayList<Docuserbandi>) listaDocuserbando(bandorif, username);
        }

        for (int i = 0; i < lid1.size(); i++) {
            String pathDecriptato = decrypt(lid1.get(i).getPath());
            if (!pathDecriptato.equals("-")) {
                ff.add(preparefilefordownload(pathDecriptato));
            }
        }

        String nameFinal = bandorif + username + new DateTime().toString("yyyyMMddHHmmssSSS") + ".pdf";
        File pdfOutput = new File(pathtemp, "DOCUMENTO_RIEPILOGATIVO_" + nameFinal);

        try {
            if (mergeFilesToPdf(ff, pdfOutput)) {
                if (pdfOutput.exists() && pdfOutput.length() > 0) {
                    savePdfRiepilogativo(pdfOutput.getPath(), pdfOutput.getName(), username, bandorif);

                    response.setContentType("application/pdf");
                    response.setHeader("Content-Disposition", "attachment; filename=\"" + pdfOutput.getName() + "\"");
                    response.setContentLength((int) pdfOutput.length());

                    try (FileInputStream inStream = new FileInputStream(pdfOutput); OutputStream outStream = response.getOutputStream()) {
                        byte[] buffer = new byte[8192];
                        int bytesRead;
                        while ((bytesRead = inStream.read(buffer)) != -1) {
                            outStream.write(buffer, 0, bytesRead);
                        }
                        outStream.flush();
                    }
                    return;
                }
            }
            response.sendRedirect("page_fnf.html");
        } catch (Exception e) {
            trackingAction("ERROR SYSTEM", estraiEccezione(e));
            if (!response.isCommitted()) {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }
        } finally {
            if (pdfAnagrafica != null && pdfAnagrafica.exists()) {
                pdfAnagrafica.delete();
            }
            if (pdfOutput != null && pdfOutput.exists()) {
                pdfOutput.delete();
            }
        }
    }

    public boolean savePdfRiepilogativo(String path, String filename, String username, String bandorif) {
        if (path != null && filename != null && username != null) {
            try {
                byte[] fileContent = Files.readAllBytes(Paths.get(path));
                String fileb64 = Base64.encodeBase64String(fileContent);
                String tipodoc = "PDF_RIEP";
                DateTime el = new DateTime();
                String dateReg = el.toString("yyyy-MM-dd HH:mm:ss");

                Db_Bando db = new Db_Bando();
                UserBando ub = db.getUserByUsername(username);
                boolean es1 = false;

                if (!db.getDocumentoFirmato(username)) {

                    if (ub.getSpid().equals("SI")) {

                        Docuserbandi dub = new Docuserbandi(
                                Utility.sanitizeInput(bandorif),
                                Utility.sanitizeInput(username),
                                Utility.sanitizeInput(tipodoc),
                                Utility.sanitizeInput("1"),
                                encrypt(fileb64),
                                Utility.sanitizeInput(dateReg),
                                Utility.sanitizeInput("pdf_riepilogativo"),
                                Utility.sanitizeInput("Pdf riepilogativo"),
                                Utility.sanitizeInput("1"),
                                FirmaEnum.FIRMATO_SPID);
                        es1 = db.insertDocUserBandoPdfRiepilogativo(dub);

                    } else {
                        Docuserbandi dub = new Docuserbandi(
                                Utility.sanitizeInput(bandorif),
                                Utility.sanitizeInput(username),
                                Utility.sanitizeInput(tipodoc),
                                Utility.sanitizeInput("1"),
                                encrypt(fileb64),
                                Utility.sanitizeInput(dateReg),
                                Utility.sanitizeInput("pdf_riepilogativo"),
                                Utility.sanitizeInput("Pdf riepilogativo"),
                                Utility.sanitizeInput("0"),
                                FirmaEnum.DA_FIRMARE);
                        es1 = db.insertDocUserBandoPdfRiepilogativo(dub);

                    }

                    return es1;
                } else {
                    trackingAction(username, ("Documento riepilogativo già presente"));
                }

            } catch (Exception e) {
                trackingAction(username, estraiEccezione(e));
            }
        } else {
            trackingAction(username, "Valori non validi");
        }
        return false;
    }

    protected void excelcom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }

    protected void excelcomParziale(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String data_da = request.getParameter("data_da");
            String data_a = request.getParameter("data_a");
            SimpleDateFormat sdf_in = new SimpleDateFormat("dd/MM/yyyy");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // creo l'oggetto
            String dt_a = "";
            String dt_da = "";
            if (!data_a.trim().equals("")) {
                Date a = sdf_in.parse(data_a);
                dt_a = sdf.format(a);
            }
            if (!data_da.trim().equals("")) {
                Date da = sdf_in.parse(data_da);
                dt_da = sdf.format(da);
            }
            Db_Bando db = new Db_Bando();
            String path = db.expexcel_ricerca(dt_da, dt_a);

            File downloadFile = new File(path);
            if (downloadFile.exists()) {
                OutputStream outStream;
                try (FileInputStream inStream = new FileInputStream(downloadFile)) {
                    String mimeType = probeContentType(downloadFile.toPath());
                    if (mimeType == null) {
                        mimeType = "application/octet-stream";
                    }
                    response.setContentType(mimeType);
                    String headerKey = "Content-Disposition";
                    String headerValue = format("attachment; filename=\"%s\"", downloadFile.getName());
                    response.setHeader(headerKey, headerValue);
                    outStream = response.getOutputStream();
                    byte[] buffer = new byte[4096 * 4096];
                    int bytesRead = -1;
                    while ((bytesRead = inStream.read(buffer)) != -1) {
                        outStream.write(buffer, 0, bytesRead);
                    }
                }
                outStream.close();
            } else {
                redirect(request, response, "page_fnf.html");
            }
        } catch (Exception e) {
            trackingAction("ERROR SYSTEM", estraiEccezione(e));
        }
    }

    protected void downconv(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String username = request.getSession().getAttribute("username").toString();
        File downloadFile = null;
        String var = request.getParameter("ctrl");
        Db_Bando dbb = new Db_Bando();
        String pathtemp = dbb.getPath("pathtemp");
        ArrayList<Docbandi> lidCONV = dbb.listaDocRichiestiBando(bando + "_A");
        Docbandi doc_fase2 = Utility.estraidaLista(lidCONV, "MOD1");
        Docbandi doc_fase3 = Utility.estraidaLista(lidCONV, "MOD2");
        Docbandi doc_fase4 = Utility.estraidaLista(lidCONV, "MOD3");

        if (var.equals("1")) {
            File f1 = allegatoC(username);
            if (f1 != null) {
                downloadFile = f1;
            }
        }

        if (var.equals("2")) {
            downloadFile = new File(pathtemp + File.separator + "G1_" + Utility.generaId(50) + extdocx);
            FileUtils.writeByteArrayToFile(Utility.sanitizeFile(downloadFile), Base64.decodeBase64(doc_fase2.getDownload()));
        }

        if (var.equals("3")) {
            downloadFile = new File(pathtemp + File.separator + "G2_" + Utility.generaId(50) + extpdf);
            FileUtils.writeByteArrayToFile(Utility.sanitizeFile(downloadFile), Base64.decodeBase64(doc_fase3.getDownload()));
        }

        if (var.equals("4")) {
            downloadFile = new File(pathtemp + File.separator + "G3_" + Utility.generaId(50) + extpdf);
            FileUtils.writeByteArrayToFile(Utility.sanitizeFile(downloadFile), Base64.decodeBase64(doc_fase4.getDownload()));
        }

        if (downloadFile != null) {
            OutputStream outStream;
            try (FileInputStream inStream = new FileInputStream(Utility.sanitizeFile(downloadFile))) {
                String mimeType = probeContentType(downloadFile.toPath());
                if (mimeType == null) {
                    mimeType = "application/octet-stream";
                }
                response.setContentType(mimeType);
                String headerKey = "Content-Disposition";
                String headerValue = format("attachment; filename=\"%s\"", downloadFile.getName());
                response.setHeader(Utility.sanitizeInput(headerKey), Utility.sanitizeInput(headerValue));
                outStream = response.getOutputStream();
                byte[] buffer = new byte[4096 * 4096];
                int bytesRead = -1;
                while ((bytesRead = inStream.read(buffer)) != -1) {
                    outStream.write(buffer, 0, bytesRead);
                }
            }
            outStream.close();
        } else {
            //redirect(request, response, "page_fnf.html");
        }
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response) {

        try {

            response.setContentType("text/html;charset=UTF-8");
            String action = request.getParameter("action");
            if (action.equals("guida")) {
                guidabando(request, response);
            }
            if (action.equals("guidaConvenzioni")) {
                guidaConvenzioni(request, response);
            }
            if (action.equals("avviso")) {
                avvisobando(request, response);
            }
            if (request.getSession().getAttribute("username") == null) {
                redirect(request, response, "home.jsp");
            } else {
                if (action.equals("docbando")) {
                    docbando(request, response);
                }
                if (action.equals("viewFileConvenzioniRUP")) {
                    viewFileConvenzioniRUP(request, response);
                }
                if (action.equals("docbandoconsrup")) {
                    docbandoconsrup(request, response);
                }
                if (action.equals("docbandoconsrupB1")) {
                    docbandoconsrupB1(request, response);
                }
                if (action.equals("modellodoc")) {
                    modellodoc(request, response);
                }
                if ("zipdomanda".equals(action)) {
                    gestionePdfRiepilogativo(request, response, false);
                } else if ("uploadPDF".equals(action)) {
                    gestionePdfRiepilogativo(request, response, true);
                }
                if (action.equals("docbandoDocente")) {
                    docbandoDocenti(request, response);
                }
                if (action.equals("docAllegatoB1")) {
                    docAllegatoB1(request, response);
                }
                if (action.equals("excelcom")) {
                    excelcom(request, response);
                }
                if (action.equals("excelcomParziale")) {
                    excelcomParziale(request, response);
                }
                if (action.equals("viewFileConvenzioni")) {
                    viewFileConvenzioni(request, response);
                }
                if (action.equals("docbandoconsConv")) {
                    docbandoconsConv(request, response);
                }
                if (action.equals("downconv")) {
                    downconv(request, response);
                }
            }
        } catch (ServletException | IOException ex) {
            trackingAction("service", "Error:processRequestDownload: " + ex.getMessage());
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

    private void gestionePdfRiepilogativo(HttpServletRequest request, HttpServletResponse response, boolean salvaSuDb) throws ServletException, IOException {
        String bandorif = request.getSession().getAttribute("bandorif").toString();
        String username = sanitizeInput(request.getParameter("userdoc").replaceAll("'", "''"));
        String tipo = request.getSession().getAttribute("tipo").toString();

        Db_Bando dbb = new Db_Bando();
        String pathtemp = dbb.getPath("pathtemp");
        createDir(pathtemp);

        ArrayList<FileDownload> ff = new ArrayList<>();
        File pdfAnagrafica = null;
        File pdfOutput = null;

        try {
            UserBando user = dbb.getUserByUsername(username);
            if (user != null) {
                String nameAnagrafica = "RIEPILOGO_ANAGRAFICA_" + username + ".pdf";
                pdfAnagrafica = new File(pathtemp, "temp_anag_" + new org.joda.time.DateTime().toString("yyyyMMddHHmmssSSS") + ".pdf");

                Document document = new Document();
                PdfWriter.getInstance(document, new FileOutputStream(pdfAnagrafica));
                document.open();

                Font fontTitolo = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
                Font fontSottoTitolo = new Font(Font.FontFamily.HELVETICA, 13, Font.BOLD);
                Font fontBold = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD);
                Font fontNormale = new Font(Font.FontFamily.HELVETICA, 11, Font.NORMAL);
                
                System.out.println("regione,pec " + decrypt(user.getCap()) + " " +  decrypt(user.getRegione()) + " " +  decrypt(user.getComune()) + " " + decrypt(user.getProvincia()));

                document.add(new Paragraph("RIEPILOGO DATI DOMANDA", fontTitolo));
                document.add(new Paragraph(" "));
                document.add(new Paragraph("Codice Bando: " + decrypt(user.getCodiceBando()), fontNormale));
                document.add(new Paragraph("Generato il: " + new org.joda.time.DateTime().toString("dd/MM/yyyy HH:mm"), fontNormale));
                document.add(new Paragraph("-----------------------------------------------------------------------"));

                document.add(new Paragraph(" "));
                document.add(new Paragraph("DATI DEL RICHIEDENTE", fontSottoTitolo));
                document.add(new Paragraph("Nominativo: " + decrypt(user.getNome()) + " " + decrypt(user.getCognome()), fontNormale));
                document.add(new Paragraph("Codice Fiscale: " + user.getCf(), fontNormale));
                document.add(new Paragraph("Sesso: " + decrypt(user.getSesso()) + " | Data di Nascita: " + decrypt(user.getDataNascita()), fontNormale));
                document.add(new Paragraph("Luogo di Nascita: " + decrypt(user.getLuogoNascita()), fontNormale));
                document.add(new Paragraph("Cellulare: " + decrypt(user.getCell()), fontNormale));
                document.add(new Paragraph("Email: " + decrypt(user.getMail()), fontNormale));
                document.add(new Paragraph("PEC: " + (decrypt(user.getPec()) != null ? decrypt(user.getPec()) : "N/D"), fontNormale));
                document.add(new Paragraph("Indirizzo: " + decrypt(user.getIndirizzo()) + ", " + decrypt(user.getCap()) + " " + decrypt(user.getComune()) + " (" + decrypt(user.getProvincia()) + ")", fontNormale));
                document.add(new Paragraph("Regione: " + decrypt(user.getRegione()), fontNormale));
                document.add(new Paragraph("Data Registrazione: " + user.getDatareg(), fontNormale));
                document.add(new Paragraph(" "));

                document.add(new Paragraph(" "));
                document.add(new Paragraph("-----------------------------------------------------------------------"));
                document.add(new Paragraph(" "));

                if (user.getSpid().equals("NO")) {
                    Paragraph clausola = new Paragraph(
                            "Il sottoscritto, consapevole delle sanzioni penali previste dall'art. 76 del D.P.R. 28 dicembre 2000, n. 445 "
                            + "per le ipotesi di falsità in atti e dichiarazioni mendaci, dichiara che i dati sopra riportati "
                            + "corrispondono a verità.", fontNormale);
                    clausola.setAlignment(Element.ALIGN_JUSTIFIED);
                    document.add(clausola);
                }

                document.add(new Paragraph(" "));
                document.add(new Paragraph(" "));

                PdfPTable tableFirma = new PdfPTable(2);
                tableFirma.setWidthPercentage(100);
                tableFirma.setSpacingBefore(20f);

                PdfPCell cellaSinistra = new PdfPCell();
                cellaSinistra.setBorder(Rectangle.NO_BORDER);
                cellaSinistra.addElement(new Paragraph("Luogo e Data", fontBold));
                cellaSinistra.addElement(new Paragraph("__________________________", fontNormale));
                cellaSinistra.addElement(new Paragraph(new org.joda.time.DateTime().toString("dd/MM/yyyy"), fontNormale));

                PdfPCell cellaDestra = new PdfPCell();
                cellaDestra.setBorder(Rectangle.NO_BORDER);
                cellaDestra.setHorizontalAlignment(Element.ALIGN_CENTER);

                if (user.getSpid().equals("SI")) {
                    cellaDestra.addElement(new Paragraph("Documento firmato digitalmente tramite SPID", fontBold));
                } else {
                    cellaDestra.addElement(new Paragraph("Firma del richiedente (per esteso)", fontBold));
                    cellaDestra.addElement(new Paragraph(" ", fontNormale));
                    cellaDestra.addElement(new Paragraph("__________________________________", fontNormale));
                    cellaDestra.addElement(new Paragraph("(Firma autografa)", new Font(Font.FontFamily.HELVETICA, 8, Font.ITALIC)));
                }

                tableFirma.addCell(cellaSinistra);
                tableFirma.addCell(cellaDestra);

                document.add(tableFirma);

                document.close();

                byte[] fileContent = FileUtils.readFileToByteArray(pdfAnagrafica);
                String encodedContent = new String(org.apache.commons.codec.binary.Base64.encodeBase64(fileContent));
                ff.add(new FileDownload(nameAnagrafica, "application/pdf", encodedContent));
            }

            ArrayList<Docuserbandi> lid1 = tipo.equals("0") ? listaDocUserBando_nofilemcn(bandorif, username) : (ArrayList<Docuserbandi>) listaDocuserbando(bandorif, username);
            for (Docuserbandi doc : lid1) {
                String pathDecriptato = decrypt(doc.getPath());
                if (!"-".equals(pathDecriptato)) {
                    ff.add(preparefilefordownload(pathDecriptato));
                }
            }

            String nameFinal = bandorif + username + new org.joda.time.DateTime().toString("yyyyMMddHHmmssSSS") + ".pdf";
            pdfOutput = new File(pathtemp, "DOCUMENTO_RIEPILOGATIVO_" + nameFinal);

            if (mergeFilesToPdf(ff, pdfOutput) && pdfOutput.exists()) {
                if (salvaSuDb) {
                    boolean esito = savePdfRiepilogativo(pdfOutput.getPath(), pdfOutput.getName(), username, bandorif);
                    if (esito) {
                        response.sendRedirect("bando_index.jsp?esito=ok_pdf");
                    } else {
                        response.sendRedirect("bando_index.jsp?esito=ko_pdf");
                    }
                } else {
                    response.setContentType("application/pdf");
                    response.setHeader("Content-Disposition", "attachment; filename=\"" + pdfOutput.getName() + "\"");
                    response.setContentLength((int) pdfOutput.length());
                    try (FileInputStream inStream = new FileInputStream(pdfOutput); OutputStream outStream = response.getOutputStream()) {
                        byte[] buffer = new byte[8192];
                        int bytesRead;
                        while ((bytesRead = inStream.read(buffer)) != -1) {
                            outStream.write(buffer, 0, bytesRead);
                        }
                        outStream.flush();
                    }
                }
            } else {
                response.sendRedirect("page_fnf.html");
            }

        } catch (Exception e) {
            trackingAction("ERROR SYSTEM", "Errore gestione PDF: " + e.getMessage());
            if (!response.isCommitted()) {
                response.sendError(500);
            }
        } finally {
            if (pdfAnagrafica != null && pdfAnagrafica.exists()) {
                pdfAnagrafica.delete();
            }
            if (pdfOutput != null && pdfOutput.exists()) {
                pdfOutput.delete();
            }
        }
    }

    //download docmento del bando
    protected void docbandoDocenti(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String tipodoc = request.getParameter("tipodoc");
        String indice = request.getParameter("indice");
        String username = request.getSession().getAttribute("username").toString();
        String pathing = "";
        ArrayList<AllegatoB1> al = getAllegatoB1(username, indice);
        for (int i = 0; i < al.size(); i++) {

            if (tipodoc.equals("cv")) {
                pathing = al.get(i).getAllegatocv();
            } else if (tipodoc.equals("b1")) {
                pathing = al.get(i).getAllegatob1();
            } else if (tipodoc.equals("ci")) {
                pathing = al.get(i).getAllegatodr();
            }
        }

        //new
        FileDownload fw = preparefilefordownload(pathing);

        if (fw != null) {
            trackingAction(request.getSession().getAttribute("username").toString(), "Download File " + fw.getName());
            String mimeType = fw.getMimeType();
            if (mimeType == null) {
                mimeType = "application/octet-stream";
            }
            response.setContentType(mimeType);
            String headerKey = "Content-Disposition";
            String headerValue = format("attachment; filename=\"%s\"", fw.getName());
            response.setHeader(headerKey, headerValue);
            try (OutputStream outStream = response.getOutputStream()) {
                outStream.write(decodeBase64(fw.getContent()));
            }
        } else {
            redirect(request, response, "page_fnf.html");
        }

    }

    protected void docAllegatoB1(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //     Utility.printRequest(request);
        String username = request.getSession().getAttribute("username").toString();
        String iddocente = sanitizeInput(request.getParameter("iddocente").replaceAll("'", "''"));
//        String pathing = "";
//        String nomeDocente = request.getParameter("nomeDocente");
        File downloadFile = allegatoB1(Utility.sanitizeInput(username), Utility.sanitizeInput(iddocente));
        try {
            trackingAction(request.getSession().getAttribute("username").toString(), "Download File " + downloadFile.getName());
            if (downloadFile != null && Utility.sanitizeFile(downloadFile).exists()) {
                trackingAction(request.getSession().getAttribute("username").toString(), "Download File (con modello) " + downloadFile.getName());
                OutputStream outStream;
                try (FileInputStream inStream = new FileInputStream(Utility.sanitizeFile(downloadFile))) {
                    String mimeType = probeContentType(downloadFile.toPath());
                    if (mimeType == null) {
                        mimeType = "application/octet-stream";
                    }
                    response.setContentType(mimeType);
                    String headerKey = "Content-Disposition";
                    String headerValue = format("attachment; filename=\"%s\"", downloadFile.getName());
                    response.setHeader(Utility.sanitizeInput(headerKey), Utility.sanitizeInput(headerValue));
                    outStream = response.getOutputStream();
                    byte[] buffer = new byte[4096 * 4096];
                    int bytesRead = -1;
                    while ((bytesRead = inStream.read(buffer)) != -1) {
                        outStream.write(buffer, 0, bytesRead);
                    }
                }
                outStream.close();
            } else {
                redirect(request, response, "page_fnf.html");
            }
        } catch (Exception e) {
            trackingAction("ERROR SYSTEM", estraiEccezione(e));
        }
    }

}
