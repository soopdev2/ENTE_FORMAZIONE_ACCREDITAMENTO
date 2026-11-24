<%@page import="rc.soop.db.Db_Bando"%>
<%@page import="rc.soop.action.Constant"%>
<%@page import="rc.soop.entity.DocumentiDocente"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="rc.soop.entity.Reportistica"%>
<%@page import="rc.soop.entity.Domandecomplete"%>
<%@page import="rc.soop.entity.Docbandi"%>
<%@page import="rc.soop.entity.Docuserbandi"%>
<%@page import="java.util.ArrayList"%>
<%@page import="rc.soop.action.Liste"%>
<%@page import="rc.soop.action.ActionB"%>
<%@page import="rc.soop.util.Utility"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="org.apache.commons.text.StringEscapeUtils"%>

<!DOCTYPE html>
<%
    if (session.getAttribute("username") == null) {
        Utility.redirect(request, response, "home.jsp");
    } else {
%>
<html>
    <head>
        <meta charset="utf-8" />
        <title><%=Constant.nomevisual%></title>
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta content="width=device-width, initial-scale=1" name="viewport" />
        <meta content="" name="description" />
        <meta content="" name="author" />

        <!-- BOOTSTRAP COMUNI E FONT TITILLIUM WEB -->
        <link rel="stylesheet" href="Bootstrap2024/assets/css/bootstrap-italia.min.css"/>
        <link rel="stylesheet" href="Bootstrap2024/assets/css/global.css"/>
        <link rel="stylesheet" href="Bootstrap2024/assets/css/ita.min.css"/>
        <link href='https://fonts.googleapis.com/css?family=Titillium+Web' rel='stylesheet'>
    </head>
    <body class= "page-full-width page-content-white ">
        <%@include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp" %>
        <!-- BEGIN HEADER -->
        <!-- END HEADER -->
        <!-- BEGIN HEADER & CONTENT DIVIDER -->
        <!-- END HEADER & CONTENT DIVIDER -->
        <!-- BEGIN CONTAINER -->
        <div class="container">
            <!-- BEGIN MENU -->
            <!-- END MENU -->

            <!-- BEGIN CONTENT -->
            <div class="flex-fill">
                <!-- BEGIN CONTENT BODY -->
                <div class="container py-4">

                    <!-- BEGIN PAGE HEADER-->
                    <!-- BEGIN THEME PANEL -->
                    <!--    VUOTO RAF  -->
                    <!-- END THEME PANEL -->
                    <!-- BEGIN PAGE BAR -->
                    <!-- END PAGE BAR -->
                    <!-- BEGIN PAGE TITLE-->
                    <%
                        String bandorif = Utility.checkAttribute(session, "bandorif");
                        String username = request.getParameter("userdoc");
                        if (username != null) {
                            username = username.replaceAll("'", "''");
                        }
                        Db_Bando db1 = new Db_Bando();
                        ArrayList<String[]> richiesti = ActionB.listacodDocRichiesti(db1, bandorif, username);
                        ArrayList<Docuserbandi> listadoc = db1.listaDocUserBandoNocontent(bandorif, username);
                        db1.closeDB();
                        if (!listadoc.isEmpty()) {
                            String ragsoc = ActionB.getRagioneSociale(username);
                    %>
                    <div class="row">
                        <div class="col-12">
                            <div class="it-card">
                                <div class="it-card-header">
                                    <h5 class="it-card-title">
                                        <svg class="icon icon-primary me-2">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-reorder"></use>
                                        </svg>
                                        Documenti Domanda - Soggetto Attuatore: <%= StringEscapeUtils.escapeHtml4(ragsoc)%>
                                    </h5>
                                </div>
                                <div class="it-card-body" id="dvData">
                                    <table class="table table-striped table-bordered table-hover" id="sample_1">
                                        <thead class="bg-primary text-white">
                                            <tr>
                                                <th><b>Codice documento</b></th>
                                                <th><b>Titolo documento</b></th>
                                                <th><b>Note</b></th>
                                                <th><b>Data caricamento</b></th>
                                                <th><b>Scarica</b></th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <% for (int i = 0; i < listadoc.size(); i++) {
                                                    Docuserbandi docuser = listadoc.get(i);
                                                    if (docuser.getCodicedoc().equals("ALB1")) {
                                                        continue;
                                                    }
                                                    String note = docuser.getNote();
                                                    if (note == null || note.equals("-"))
                                                        note = ragsoc;
                                            %>
                                            <tr>
                                                <td><%= StringEscapeUtils.escapeHtml4(docuser.getCodicedoc())%></td>
                                                <td><%= Liste.formatTipoDoc2(docuser.getCodicedoc(), richiesti).toUpperCase()%></td>
                                                <td><%= StringEscapeUtils.escapeHtml4(note)%></td>
                                                <td><%= Utility.formatStringtoStringDate(StringEscapeUtils.escapeHtml4(docuser.getDatacar()))%></td>
                                                <td>
                                                    <form action="<%= request.getContextPath() + "/Download?action=docbandoconsrup"%>" method="post" target="_blank">
                                                        <input type="hidden" name="tipodoc" value="<%= StringEscapeUtils.escapeHtml4(docuser.getCodicedoc())%>"/>
                                                        <input type="hidden" name="tipologia" value="<%= StringEscapeUtils.escapeHtml4(docuser.getTipodoc())%>"/>
                                                        <input type="hidden" name="userdoc" value="<%= StringEscapeUtils.escapeHtml4(docuser.getUsername())%>"/>
                                                        <input type="hidden" name="note" value="<%= StringEscapeUtils.escapeHtml4(docuser.getNote())%>"/>
                                                        <button class="btn btn-primary btn-sm" type="submit">
                                                            <svg class="icon icon-primary me-1">
                                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-file"></use>
                                                            </svg>
                                                        </button>
                                                    </form>
                                                </td>
                                            </tr>
                                            <% } %>

                                            <% ArrayList<DocumentiDocente> dubd = ActionB.listaDocUserBandoDocenti(username, false);
                                                for (int i = 0; i < dubd.size(); i++) {%>
                                            <tr>
                                                <td>CVD_<%= StringEscapeUtils.escapeHtml4(dubd.get(i).getCoddoc())%></td>
                                                <td class="text-uppercase">Curriculum Vitae, sottoscritto con firma leggibile</td>
                                                <td>Docente: <%= StringEscapeUtils.escapeHtml4(dubd.get(i).getNomecognome())%></td>
                                                <td><%= Utility.formatStringtoStringDate(StringEscapeUtils.escapeHtml4(dubd.get(i).getData()))%></td>
                                                <td>
                                                    <form action="<%= request.getContextPath() + "/Download?action=docbandoconsrupB1"%>" method="post" target="_blank">
                                                        <input type="hidden" name="username" value="<%= StringEscapeUtils.escapeHtml4(username)%>"/>
                                                        <input type="hidden" name="indice" value="<%= StringEscapeUtils.escapeHtml4(dubd.get(i).getCoddoc())%>"/>
                                                        <input type="hidden" name="cod" value="CV"/>
                                                        <button class="btn btn-primary btn-sm" type="submit">
                                                            <svg class="icon icon-primary me-1">
                                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-file"></use>
                                                            </svg>
                                                        </button>
                                                    </form>
                                                </td>
                                            </tr>

                                            <tr>
                                                <td>ALB1_<%= StringEscapeUtils.escapeHtml4(dubd.get(i).getCoddoc())%></td>
                                                <td>TABELLA RIEPILOGATIVA DELLE ATTIVITÀ SVOLTE</td>
                                                <td>Docente: <%= StringEscapeUtils.escapeHtml4(dubd.get(i).getNomecognome())%></td>
                                                <td><%= Utility.formatStringtoStringDate(StringEscapeUtils.escapeHtml4(dubd.get(i).getData()))%></td>
                                                <td>
                                                    <form action="<%= request.getContextPath() + "/Download?action=docbandoconsrupB1"%>" method="post" target="_blank">
                                                        <input type="hidden" name="username" value="<%= StringEscapeUtils.escapeHtml4(username)%>"/>
                                                        <input type="hidden" name="indice" value="<%= StringEscapeUtils.escapeHtml4(dubd.get(i).getCoddoc())%>"/>
                                                        <input type="hidden" name="cod" value="ALB1"/>
                                                        <button class="btn btn-primary btn-sm" type="submit">
                                                            <svg class="icon icon-primary me-1">
                                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-file"></use>
                                                            </svg>
                                                        </button>
                                                    </form>
                                                </td>
                                            </tr>

                                            <tr>
                                                <td>DRDC_<%= StringEscapeUtils.escapeHtml4(dubd.get(i).getCoddoc())%></td>
                                                <td class="text-uppercase">Documento di identità, in corso di validità</td>
                                                <td>Docente: <%= StringEscapeUtils.escapeHtml4(dubd.get(i).getNomecognome())%></td>
                                                <td><%= Utility.formatStringtoStringDate(StringEscapeUtils.escapeHtml4(dubd.get(i).getData()))%></td>
                                                <td>
                                                    <form action="<%= request.getContextPath() + "/Download?action=docbandoconsrupB1"%>" method="post" target="_blank">
                                                        <input type="hidden" name="username" value="<%= StringEscapeUtils.escapeHtml4(username)%>"/>
                                                        <input type="hidden" name="indice" value="<%= StringEscapeUtils.escapeHtml4(dubd.get(i).getCoddoc())%>"/>
                                                        <input type="hidden" name="cod" value="DR"/>
                                                        <button class="btn btn-primary btn-sm" type="submit">
                                                            <svg class="icon icon-primary me-1">
                                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-file"></use>
                                                            </svg>
                                                        </button>
                                                    </form>
                                                </td>
                                            </tr>
                                            <% }%>
                                        </tbody>
                                    </table>

                                    <form action="<%= request.getContextPath() + "/Download?action=zipdomanda"%>" method="post" target="_blank">
                                        <input type="hidden" name="userdoc" value="<%= StringEscapeUtils.escapeHtml4(username)%>"/>
                                        <button type="submit" class="btn btn-danger btn-sm">
                                            <svg class="icon icon-primary me-1">
                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-download"></use>
                                            </svg>
                                            Scarica ZIP
                                        </button>
                                    </form>

                                    <% if (request.getParameter("esito") != null) {
                                            String esi = request.getParameter("esito");
                                            if (esi.equals("ko1")) { %>
                                    <div class="alert alert-danger mt-3">
                                        <svg class="icon icon-primary me-2">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-warning-circle"></use>
                                        </svg>
                                        <strong>Errore!</strong> Impossibile creare file .zip degli allegati. Riprovare.
                                    </div>
                                    <% }
                                        } %>
                                </div>
                            </div>
                        </div>
                    </div>

                    <%}%>
                </div>
            </div>
            <!-- END CONTENT -->
            <!-- BEGIN QUICK SIDEBAR -->
            <!-- END QUICK SIDEBAR -->
            <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>
        </div>
        <!-- END CONTAINER -->
        <!-- BEGIN FOOTER -->



        <script type="text/javascript" src="</script>
        <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js
        <script src='assets/soop/js/utility.js'></script>" type="text/javascript"></script>
        <script src="</script>
        <script src="</script>
        <script src="</script>
        <script src="</script>
        <script src="</script>
        <script src="</script>
        <script src="</script>
        <script src="</script>
        <script src="</script>
        <script src="</script>
        <!-- END CORE PLUGINS -->
        <!-- BEGIN PAGE LEVEL PLUGINS -->
        <script src="assets/soop/js/select2.full.min.js" type="text/javascript"></script>
        <script src="</script>
        <!-- END PAGE LEVEL PLUGINS -->
        <!-- BEGIN THEME GLOBAL SCRIPTS -->
        <!-- END THEME GLOBAL SCRIPTS -->
        <!-- BEGIN PAGE LEVEL SCRIPTS -->
        <!-- END PAGE LEVEL SCRIPTS -->
        <!-- BEGIN THEME LAYOUT SCRIPTS -->

        <script src="Bootstrap2024/assets/js/dataTables.js" type="text/javascript"></script>
        <script src="Bootstrap2024/assets/js/dataTables.bootstrap5.js" type="text/javascript"></script>
        <script src="</script>

        <!-- custom js -->
        <script type="text/javascript" src="assets/pages/scripts/custom/bando_visdocall.js"></script>

    </body>
</html>
<%}%>