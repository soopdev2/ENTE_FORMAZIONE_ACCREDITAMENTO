<%@page import="rc.soop.entity.Docuserconvenzioni"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="rc.soop.entity.Reportistica"%>
<%@page import="rc.soop.entity.Domandecomplete"%>
<%@page import="rc.soop.entity.Docbandi"%>
<%@page import="java.util.ArrayList"%>
<%@page import="rc.soop.action.Liste"%>
<%@page import="rc.soop.action.Constant"%>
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

        <%
            String bandorif = Utility.checkAttribute(session, "bandorif");
            String username = request.getParameter("userdoc");
            if (username != null) {
                username = username.replaceAll("'", "''");
            }
            ArrayList<Docuserconvenzioni> listadoc = ActionB.getDocumentiConvenzioni(username);
            String ragsoc = ActionB.getRagioneSociale(username);
        %>

    </head>
    <%
        String es = request.getParameter("esito");
        String msg = "";
        String inte = "";
        if (es != null) {
            if (es.equals("ok")) {
                inte = "Operazione Completata";
                msg = "Convenzione inviata correttamente.";
            } else {
                es = "";
            }
        } else {
            es = "";
        }
        if (!es.equals("")) {
    %>
    <div class="modal fade" role="dialog">
        <button type="button" class="btn btn-info btn-lg" data-toggle="modal" id="myModal4but" data-target="#myModal4"></button>

    </div>
    <%
        }
    %>
    <div id="myModal4" class="modal fade" role="dialog">
        <div class="modal-dialog modal-lg">
            <!-- Modal content-->
            <div class="modal-content">
                <div class="modal-header">
                    <h4 class="modal-title"><%=inte%></h4>
                </div>
                <div class="modal-body">
                    <%=msg%>
                </div>
                <div class="modal-footer">
                    <button type="button" data-dismiss="modal" class="btn blue" onclick="return dismiss('myModal4');">OK</button>
                </div>
            </div>

        </div>
    </div>
    <div class="modal fade bs-modal-lg" id="invioemail" tabindex="-1" role="dialog" aria-hidden="true">
        <div class="modal-dialog modal-lg">
            <div class="modal-content ">
                <div class="modal-header  bg-red-thunderbird " style="color:white;">
                    <h4 class="modal-title">Invio convenzione per approvazione - Indicare gli indirizzi email:</h4>
                </div>
                <div class="modal-body">                       
                    <div class="form-group">
                        <div class="col-md-12">
                            <span class="help-block">
                                Email Destinatario: <span class="font-red popovers" data-trigger="hover" 
                                                          data-container="body" data-placement="bottom"
                                                          data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                            </span>
                            <div class="input-icon right">
                                <i id="check_email" class="fa"></i>
                                <input type="text" class="form-control" 
                                       name="email" placeholder="..." id="email"
                                       onchange="return fieldNoEuroMail(this.id);" maxlength="50" required /></div>
                        </div>
                    </div>
                    <div class="form-group">
                        <div class="col-md-12">
                            <span class="help-block">
                                Email CC: <span class="font-red popovers" data-trigger="hover" 
                                                data-container="body" data-placement="bottom"
                                                data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                            </span>
                            <div class="input-icon right">
                                <i id="check_emailcc" class="fa"></i>
                                <input type="text" class="form-control" 
                                       name="emailcc" placeholder="..." id="emailcc"
                                       onchange="return fieldNoEuroMail(this.id);"
                                       maxlength="50" required />
                            </div>
                        </div>
                    </div>

                    <br>
                    <div class="form-group">
                        <div class="col-md-12">
                            <div class="alert alert-danger fade" id="msgerr">Tutti i campi sono obbligatori.</div>
                        </div>
                    </div>
                </div>
                <div class="modal-footer">
                    <div class="form-group">                             
                        <div class="col-md-12"> 
                            <button type="button" class="btn btn-danger large " data-dismiss="modal" onclick="return dismiss('invioemail');"><i class="fa fa-remove"></i> CHIUDI</button>                    
                            <a class="btn btn-success large " id="invioemailSI" ><i class="fa fa-envelope-o"></i> INVIA</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <body class= "page-full-width page-content-white ">
        <%@include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp" %>
        <!-- BEGIN HEADER -->
        <!-- END HEADER -->
        <!-- BEGIN HEADER & CONTENT DIVIDER -->
        <div class="clearfix"> </div>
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
                    <div class="row">
                        <div class="col-md-9">
                            <h3 class="page-title text-primary">Visualizza <small class="text-primary">Documenti</small></h3>
                        </div>
                        <div class="col-md-3" style="text-align: right;">
                            <!--                            <img src="assets/soop/img/logo_blue_1.png" alt="logo" height="70px"/>-->
                        </div>
                    </div>


                    <%if (!listadoc.isEmpty()) {

                            Liste li = new Liste(bandorif, username);
                            ArrayList<Docbandi> lidCONV = li.getLid2();
                            String varsendMailRoma = ActionB.getConvenzioneROMA(username);
                            boolean mailinviataroma = !ActionB.getInvioEmailROMA(username).equals("0");
                            Docbandi doc_fase1 = Utility.estraidaLista(lidCONV, "CONV");
                            Docbandi doc_fase2 = Utility.estraidaLista(lidCONV, "MOD1");
                            Docbandi doc_fase3 = Utility.estraidaLista(lidCONV, "MOD2");

                    %>


                    <div class="it-row">
                        <div class="it-col-12">
                            <div class="it-card">
                                <div class="it-card-header">
                                    <div class="it-card-title text-primary"> 
                                        <i class="fa fa-reorder text-primary"></i> Documenti Convenzione - Soggetto Attuatore: <%= StringEscapeUtils.escapeHtml4(ragsoc)%>
                                    </div>
                                </div>
                                <div class="it-card-body" id="dvData">
                                    <table class="it-table it-table-striped it-table-bordered it-table-hover" id="sample_1">
                                        <thead class="text-primary">
                                            <tr>
                                                <th><b>Codice documento</b></th>
                                                <th><b>Titolo documento</b></th>
                                                <th><b>Note</b></th>
                                                <th><b>Data caricamento</b></th>
                                                <th><b>Scarica</b></th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <%
                                                for (int i = 0; i < listadoc.size(); i++) {
                                                    Docuserconvenzioni docuser = listadoc.get(i);
                                                    String codicedoc = docuser.getCodicedoc();
                                                    String desc = "";
                                                    if (codicedoc.equals("CONV")) {
                                                        desc = doc_fase1.getTitolo();
                                                    }
                                                    if (codicedoc.equals("MOD1")) {
                                                        desc = doc_fase2.getTitolo();
                                                    }
                                                    if (codicedoc.equals("MOD2")) {
                                                        desc = doc_fase3.getTitolo();
                                                    }
                                                    String note = docuser.getNote();
                                                    if (note == null || note.equals("-")) {
                                                        note = ragsoc;
                                                    }
                                            %>
                                            <tr>
                                                <td><%= StringEscapeUtils.escapeHtml4(docuser.getCodicedoc())%></td>
                                                <td><%= StringEscapeUtils.escapeHtml4(desc)%></td>
                                                <td><%= StringEscapeUtils.escapeHtml4(note)%></td>
                                                <td><%= Utility.formatStringtoStringDate(StringEscapeUtils.escapeHtml4(docuser.getDatacar()))%></td>
                                                <td>
                                                    <% if (!docuser.getPath().equals("-")) {%>
                                                    <div class="it-clearfix">
                                                        <form role="form" action="<%= request.getContextPath() + "/Download?action=viewFileConvenzioniRUP"%>" method="post" target="_blank">
                                                            <input type="hidden" name="tipologia" value="<%= StringEscapeUtils.escapeHtml4(docuser.getCodicedoc())%>"/>
                                                            <input type="hidden" name="userdoc" value="<%= StringEscapeUtils.escapeHtml4(docuser.getUsername())%>"/>
                                                            <button class="it-btn it-btn-sm it-btn-outline-primary" type="submit">
                                                                <i class="fa fa-file-o"></i>
                                                            </button>
                                                        </form>
                                                    </div>
                                                    <% } %>
                                                </td>
                                            </tr>
                                            <%
                                                }
                                            %>
                                        </tbody>
                                    </table>
                                    <%
                                        if (varsendMailRoma.equals("")) {
                                            if (!mailinviataroma) {
                                    %>
                                    <button type="button" class="it-btn it-btn-outline-danger" onclick="return invioEmail();"> 
                                        <i class="fa fa-envelope"></i> Invio ad Ente Nazionale Microcredito
                                    </button>
                                    <%
                                    } else {
                                    %>
                                    <div class="it-alert it-alert-info">
                                        <i class="fa fa-angle-double-up"></i>&nbsp;&nbsp;Email già inviata
                                    </div>
                                    <%
                                            }
                                        }
                                    %>
                                    <% if (request.getParameter("esito") != null) {
                                            String esi = request.getParameter("esito");
                                            if (esi.equals("ko1")) { %>
                                    <br>
                                    <% }
                                        }
                                    %>

                                </div>
                            </div>
                        </div>
                    </div>

                    <%
                        if (!varsendMailRoma.equals("")) {


                    %>
                    <div class="it-row">
                        <div class="it-col-12">
                            <div class="it-card">
                                <div class="it-card-header">
                                    <div class="it-card-title text-primary">
                                        <i class="fa fa-reorder text-primary"></i> Convenzione controfirmata da Ente Nazionale Microcredito
                                    </div>
                                </div>
                                <div class="it-card-body" id="dvData">
                                    <table class="it-table it-table-striped it-table-bordered it-table-hover" id="sample_1">
                                        <thead class="text-primary">
                                            <tr>
                                                <th><b>Codice documento</b></th>
                                                <th><b>Titolo documento</b></th>
                                                <th><b>Note</b></th>
                                                <th><b>Scarica</b></th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <tr>
                                                <td>CONVROMA</td>
                                                <td>Convenzione controfirmata da Ente Nazionale Microcredito</td>
                                                <td><%= StringEscapeUtils.escapeHtml4(ragsoc)%></td>
                                                <td>
                                                    <div class="it-clearfix">
                                                        <form role="form" action="<%= StringEscapeUtils.escapeHtml4(request.getContextPath()) + "/Download?action=docbandoconsConv"%>" method="post" target="_blank">
                                                            <input type="hidden" name="userdoc" value="<%= StringEscapeUtils.escapeHtml4(username)%>"/>
                                                            <button class="it-btn it-btn-sm it-btn-outline-success" type="submit">
                                                                <i class='fa fa-file-o'></i>
                                                            </button>
                                                        </form>
                                                    </div>
                                                </td>
                                            </tr>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>

                    <%
                        }
                    %>
                </div>
            </div>
        </div>
        <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>


        <%}%>
    </div>
</div>
<!-- END CONTENT -->
<!-- BEGIN QUICK SIDEBAR -->
<!-- END QUICK SIDEBAR -->
</div>
<!-- END CONTAINER -->
<!-- BEGIN FOOTER -->




<script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"</script>
<script src="assets/soop/js/utility.js"></script>

<!-- END CORE PLUGINS -->
<!-- BEGIN PAGE LEVEL PLUGINS -->
<!-- END PAGE LEVEL PLUGINS -->
<!-- BEGIN THEME GLOBAL SCRIPTS -->
<!-- END THEME GLOBAL SCRIPTS -->
<!-- BEGIN PAGE LEVEL SCRIPTS -->
<script src="Bootstrap2024/assets/js/select2.min.js" type="text/javascript"></script>
<!-- END PAGE LEVEL SCRIPTS -->
<!-- BEGIN THEME LAYOUT SCRIPTS -->

<script src="Bootstrap2024/assets/js/dataTables.js" type="text/javascript"></script>
<script src="Bootstrap2024/assets/js/dataTables.bootstrap5.js" type="text/javascript"></script>

<!-- custom js -->
<script type="text/javascript" src="assets/pages/scripts/custom/bando_conv.js"></script>

</body>
</html>
<%}%>