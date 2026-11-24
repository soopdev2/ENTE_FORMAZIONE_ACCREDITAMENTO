/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package rc.soop.servlet;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import rc.soop.action.ActionB;
import static rc.soop.action.ActionB.getDomandeComplete;
import static rc.soop.action.ActionB.getRagioneSociale;
import static rc.soop.action.ActionB.trackingAction;
import static rc.soop.action.Constant.timestampITA;
import static rc.soop.action.Constant.timestampSQL;
import rc.soop.db.Db_Bando;
import rc.soop.entity.Ateco;
import rc.soop.entity.Comuni_rc;
import rc.soop.entity.Domandecomplete;
import static rc.soop.util.Utility.estraiEccezione;
import static rc.soop.util.Utility.formatStringtoStringDate;
import static rc.soop.util.Utility.formatUTFtoLatin;
import static rc.soop.util.Utility.getRequestValue;
import static rc.soop.util.Utility.redirect;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.text.StringEscapeUtils;

/**
 *
 * @author fplacanica
 */
@SuppressWarnings("serial")
public class Query extends HttpServlet {

    private static String correggi(String ing) {
        if (ing != null) {
            ing = ing.replaceAll("\\\\", "");
            ing = ing.replaceAll("\n", "");
            ing = ing.replaceAll("\r", "");
            ing = ing.replaceAll("\t", "");
            ing = ing.replaceAll("'", "\'");
            ing = ing.replaceAll("“", "\'");
            ing = ing.replaceAll("‘", "\'");
            ing = ing.replaceAll("”", "\'");
            return ing.replaceAll("\"", "\'");
        } else {
            return "-";
        }
    }

    protected void query1(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new GsonBuilder().disableHtmlEscaping().create();

        try {
            response.setContentType("application/json; charset=UTF-8");
            response.setCharacterEncoding("UTF-8");

            String data_da = getRequestValue(request, "data_da");
            String data_a = getRequestValue(request, "data_a");
            String stato = getRequestValue(request, "stato");

            SimpleDateFormat sdf_in = new SimpleDateFormat("dd/MM/yyyy");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            String dt_a = "";
            String dt_da = "";

            if (!data_a.trim().isEmpty()) {
                Date a = sdf_in.parse(data_a);
                dt_a = sdf.format(a);
            }
            if (!data_da.trim().isEmpty()) {
                Date da = sdf_in.parse(data_da);
                dt_da = sdf.format(da);
            }

            List<Domandecomplete> lista = getDomandeComplete(dt_da, dt_a, stato);

            Map<String, List<Object[]>> dataTableMap = new HashMap<>();
            List<Object[]> aaData = new ArrayList<>();

            for (Domandecomplete d : lista) {

                String azioni = createActionsString(d);

                String az2 = "<div class='clearfix'><div class='task-config'>"
                        + "<div class='task-config-btn btn-group' style='text-align:left;'>"
                        + "<a class='btn btn-default btn-xs' href='#' data-toggle='dropdown' data-hover='dropdown' data-close-others='true'><i class='fa fa-cog'>"
                        + "</i><i class='fa fa-angle-down'></i></a><ul class='dropdown-menu pull-right'>"
                        + "<li><a href='bando_visdocall.jsp?userdoc=" + d.getUsername() + "' "
                        + "class='btn btn-sm white popovers fancyBoxRaf' container='body' data-trigger='hover' data-container='body' data-placement='top' "
                        + "data-content='Visualizza Documenti'>"
                        + "<i class='fa fa-file'></i> Visualizza documenti</a></li>"
                        + azioni
                        + "</ul></div></div></div>";

                aaData.add(new Object[]{
                    correggi(d.getId().toString()),
                    correggi(d.getRagsoc()).toUpperCase(),
                    correggi(d.getPiva()).toUpperCase(),
                    correggi(d.getCodfissog()).toUpperCase(),
                    formatStringtoStringDate(d.getDatainvio(), timestampSQL, timestampITA, false),
                    d.formatStatoDomanda(),
                    correggi(d.getProtocollo()).toUpperCase(),
                    correggi(d.getDecreto()).toUpperCase(),
                    az2
                });
            }

            dataTableMap.put("aaData", aaData);

            String x = gson.toJson(dataTableMap);

            try (PrintWriter out = response.getWriter()) {
                out.print(x);
            }

        } catch (Exception ex) {
            trackingAction("ERROR SYSTEM", estraiEccezione(ex));
            try (PrintWriter out = response.getWriter()) {
                out.print("{ \"aaData\": [] }");
            }
        }
    }

    private String createActionsString(Domandecomplete d) {
        String azioni = "";

        if (d.getStatoDomanda().equals("S")) {
            azioni = "<li><a class='btn btn-sm white popovers' data-toggle='modal' onclick='return setAccettaDomanda(\"" + d.getUsername() + "\")' href='#accettamodal' data-trigger='hover' data-placement='top' data-content='Accetta'><i class='fa fa-check-circle'></i> Accetta domanda</a></li>"
                    + "<li><a class='btn btn-sm white popovers' data-toggle='modal' onclick='return setRigettaDomanda(\"" + d.getUsername() + "\")' href='#scartamodal2' data-trigger='hover' data-placement='top' data-content='Rigetta'><i class='fa fa-times-circle'></i> Rigetta domanda</a></li>";
        }

        if (d.isConvenzionedainviare()) {
            azioni = "<li><a class='btn btn-sm white popovers fancyBoxRafreload' data-toggle='modal' href='bando_conv.jsp?userdoc=" + d.getUsername() + "' data-trigger='hover' data-placement='top' data-content='Visualizza'><i class='fa fa-eye'></i> Visualizza Convenzione</a></li>";
        }

        if (d.isConvenzioneinviataROMA()) {
            if (!d.isConvenzionecaricatacontrofirmata()) {
                azioni = "<li><a class='btn btn-sm white popovers' data-toggle='modal' onclick='return setCaricaDocumento(\"" + d.getUsername() + "\")' href='#caricadocumento' data-trigger='hover' data-placement='top' data-content='Carica'><i class='fa fa-check-circle'></i> Carica Convenzione controfirmata</a></li>";
            }
        }

        azioni += "<li><a class='btn btn-sm white fancyBoxRaf' " + "href='bando_updoc_rup.jsp?userdoc=" + d.getUsername() + "'><i class='fa fa-upload'></i> Carica Allegati Domanda</a></li>";

        return azioni;
    }

    protected void comuninazioni(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String q = request.getParameter("q");
        Db_Bando db = new Db_Bando();
        ArrayList<Comuni_rc> result = db.query_comuninazioni_rc(q);

        try (PrintWriter out = response.getWriter()) {
            String inizio = "{ \"items\": [ ";
            String fine = "]}";
            String valore = "";
            if (result.size() > 0) {
                for (int i = 0; i < result.size(); i++) {
                    valore = valore + "{"
                            + "      \"id\": \"" + result.get(i).getId() + "\","
                            + "      \"name\": \"" + formatUTFtoLatin(result.get(i).getNome()) + "\","
                            + "      \"prov\": \"" + formatUTFtoLatin(result.get(i).getCodiceprovincia()) + "\","
                            + "      \"reg\": \"" + formatUTFtoLatin(result.get(i).getCodiceregione()) + "\","
                            + "      \"cf\": \"" + result.get(i).getCodicefiscale() + "\","
                            + "      \"full_name\": \"" + formatUTFtoLatin(result.get(i).getNome()) + "\""
                            + "},";
                }
                String x = inizio + valore.substring(0, valore.length() - 1) + fine;
                out.print(StringEscapeUtils.escapeHtml4(x));
            } else {
                out.print(inizio + fine);
            }
        }

    }

    protected void comune(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String q = request.getParameter("q");
        Db_Bando db = new Db_Bando();
        ArrayList<Comuni_rc> result = db.query_comuni_rc(q);

        response.setContentType("application/json;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            String inizio = "{ \"items\": [ ";
            String fine = "]}";
            String valore = "";
            if (result.size() > 0) {
                for (int i = 0; i < result.size(); i++) {
                    valore += "{"
                            + "\"id\": \"" + result.get(i).getId() + "\","
                            + "\"name\": \"" + formatUTFtoLatin(result.get(i).getNome()) + "\","
                            + "\"prov\": \"" + formatUTFtoLatin(result.get(i).getCodiceprovincia()) + "\","
                            + "\"reg\": \"" + formatUTFtoLatin(result.get(i).getCodiceregione()) + "\","
                            + "\"full_name\": \"" + formatUTFtoLatin(result.get(i).getNome()) + "\""
                            + "},";
                }
                String x = inizio + valore.substring(0, valore.length() - 1) + fine;
                out.print(x);
            } else {
                out.print(inizio + fine);
            }
        }
    }

    protected void ateco(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String q = request.getParameter("q");
        Db_Bando db = new Db_Bando();
        ArrayList<Ateco> result = db.query_ateco(q);

        try (PrintWriter out = response.getWriter()) {
            String inizio = "{ \"items\": [ ";
            String fine = "]}";
            String valore = "";
            if (!result.isEmpty()) {
                for (int i = 0; i < result.size(); i++) {
                    valore = valore + "{"
                            + "      \"id\": \"" + result.get(i).getCodice() + "\","
                            + "      \"name\": \"" + formatUTFtoLatin(result.get(i).getDescrizione()) + "\","
                            + "      \"full_name\": \"" + result.get(i).getCodice()
                            + " - " + formatUTFtoLatin(result.get(i).getDescrizione()) + "\""
                            + "},";
                }
                String x = inizio + valore.substring(0, valore.length() - 1) + fine;
                out.print(StringEscapeUtils.escapeHtml4(x));
            } else {
                out.print(inizio + fine);
            }
        }
    }

    protected void verificaok(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String value = getRequestValue(request, "value");
        List<String> ok = ActionB.elencoaccreditati();
        try (PrintWriter out = response.getWriter()) {
            if (ok.contains(value)) {
                out.print("KO");
            } else {
                out.print("OK");
            }
        }
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String type = getRequestValue(request, "tipo");
        if (request.getSession().getAttribute("username") == null) {
            switch (type) {
                case "ateco":
                    ateco(request, response);
                    break;
                case "comune":
                    comune(request, response);
                    break;
                case "verificaok":
                    verificaok(request, response);
                    break;
                default:
                    redirect(request, response, "home.jsp");
                    break;
            }
        } else {
            response.setContentType("text/plain; charset=ISO-8859-1");
            response.setCharacterEncoding("ISO-8859-1");
            switch (type) {
                case "ateco":
                    ateco(request, response);
                    break;
                case "comune":
                    comune(request, response);
                    break;
                case "1":
                    query1(request, response);
                    break;
                case "getRagSoc":
                    getRagSoc(request, response);
                    break;
                case "comuninazioni":
                    comuninazioni(request, response);
                    break;
                default:
                    redirect(request, response, "home.jsp");
                    break;
            }

        }

    }

    protected void getRagSoc(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String user = request.getParameter("user").replaceAll("'", "''");
        String regSoc = getRagioneSociale(user);
        response.getWriter().print(StringEscapeUtils.escapeHtml4(regSoc));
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

}
