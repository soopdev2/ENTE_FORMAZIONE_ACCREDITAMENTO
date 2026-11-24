<%-- 
    Document   : bando_index2
    Created on : 28-lug-2017, 15.43.51
    Author     : rcosco
--%>

<%@page import="rc.soop.entity.Domandecomplete"%>
<%@page import="rc.soop.entity.Docbandi"%>
<%@page import="rc.soop.entity.Docuserbandi"%>
<%@page import="java.util.ArrayList"%>
<%@page import="rc.soop.action.Liste"%>
<%@page import="rc.soop.action.ActionB"%>
<%@page import="rc.soop.action.Constant"%>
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
            int dim = ActionB.getDimMaxFiles();
            String dimetichetta = ActionB.getDimMaxFilesEtichetta();

        %>

    </head>
    <body class="d-flex flex-column min-vh-100" page-sidebar-closed">    
        <%@ include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp"%>
        <nav class="navbar navbar-expand-lg has-megamenu" aria-label="Menu principale">
            <button type="button" aria-label="Mostra o nascondi il menu" class="custom-navbar-toggler" aria-controls="menu" aria-expanded="false" data-bs-toggle="navbarcollapsible" data-bs-target="#navbar-E">
                <span>
                    <svg role="img" class="icon"><use href="../../Bootstrap2024/assets/svg/sprites.svg#it-burger"></use></svg>
                </span>
            </button>
            <div class="navbar-collapsable" id="navbar-E">
                <div class="overlay fade"></div>
                <div class="close-div">
                    <button type="button" aria-label="Chiudi il menu" class="btn close-menu">
                        <span><svg role="img" class="icon"><use href="../../Bootstrap2024/assets/svg/sprites.svg#it-close-big"></use></svg></span>
                    </button>
                </div>
                <div class="menu-wrapper justify-content-lg-between">
                    <ul class="navbar-nav">
                        <li class="nav-item active">
                            <a class="nav-link active " href="bando_index.jsp"><span>HOME</span></a>
                        </li>
                        <li class="nav-item active">
                            <a class="nav-link  " href="faq.jsp"><span>FAQ</span></a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>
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

                    <div id="static" class="modal fade" tabindex="-1" data-backdrop="static" data-keyboard="false">
                        <div class="modal-dialog modal-lg">
                            <div class="modal-content">
                                <div class="modal-header">
                                    <h4 class="modal-title">Errore</h4>
                                </div>
                                <div class="modal-body">
                                    <p id="valoretxt">

                                    </p>
                                </div>
                                <div class="modal-footer" id="groupbtn2">
                                    <button type="button" data-dismiss="modal" class="btn red" onclick="return dismiss('static');">Chiudi</button>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div id="confirm" class="modal fade" tabindex="-1" data-backdrop="confirm" data-keyboard="false">
                        <div class="modal-dialog modal-lg">
                            <div class="modal-content">
                                <div class="modal-header">
                                    <h4 class="modal-title">Verifica Compilazione</h4>
                                </div>
                                <div class="modal-body">
                                    <p>
                                        Verificare che tutti i campi siano compilati correttamente.
                                    </p>
                                    <p id="msgcompil">

                                    </p>
                                </div>
                                <div class="modal-footer" id="groupbtn2">
                                    <!--<button type="button" class="btn green" onclick="return submitfor();">SI</button>-->
                                    <button type="button" data-dismiss="modal" class="btn red" onclick="return dismiss('confirm');">Chiudi</button>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div id="confirm2" class="modal fade" tabindex="-1" data-backdrop="confirm" data-keyboard="false">
                        <div class="modal-dialog modal-lg">
                            <div class="modal-content">
                                <div class="modal-header">
                                    <h4 class="modal-title">Conferma Eliminazione</h4>
                                </div>
                                <div class="modal-body">
                                    <p>
                                        Sei sicuro di voler procedere alla cancellazione del file?
                                    </p>
                                    <p id="msgcompil">

                                    </p>
                                </div>
                                <div class="modal-footer" id="groupbtn2">
                                    <form action="Operazioni?action=remdocAltri" method="post">
                                        <input type="hidden" name="tipologia" id="tipologia">
                                        <input type="hidden" name="tipodoc" id="tipodoc">
                                        <input type="hidden" name="notemodal" id="notemodal">                        
                                        <button type="submit" class="btn green"><i class="fa fa-check"></i> SI</button>                       
                                        <button type="button" data-dismiss="modal" class="btn red" onclick="return dismiss('confirm2');"><i class="fa fa-times"></i> NO</button>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- BEGIN PAGE HEADER-->
                    <!-- BEGIN THEME PANEL -->
                    <!--    VUOTO RAF  -->
                    <!-- END THEME PANEL -->
                    <!-- BEGIN PAGE BAR -->
                    <!-- END PAGE BAR -->
                    <!-- BEGIN PAGE TITLE-->
                    <div class="row">
                        <div class="col-md-9">
                            <h3 class="page-title">Carica documenti</h3>
                        </div>
                        <div class="col-md-3" style="text-align: right;">
<!--                            <img src="assets/soop/img/logo_blue_1.png" alt="logo" height="70px"/>-->
                        </div>
                    </div>

                    <%                        String coddoc = Utility.getRequestValue(request, "tipodoc");
                        String tipiFile[] = {"CONV", "MOD1", "MOD2", "MOD3"};
                        boolean var = false;
                        for (int i = 0; i < tipiFile.length; i++) {
                            if (tipiFile[i].equals(coddoc)) {
                                var = true;
                                break;
                            }
                        }
                        if (var == false) {
                            response.sendRedirect("bando_index.jsp?esito=koest");
                        }
                        if (ActionB.verificaPresenzaConvenzioni(Utility.checkAttribute(session, "username"), coddoc)) {
                            response.sendRedirect("bando_index.jsp?esito=kodop");
                        }

                        String titolo = "";
                        if (coddoc.equals("CONV")) {
                            titolo = "CONVENZIONE";
                        } else if (coddoc.equals("MOD1")) {
                            titolo = "ALLEGATO G1 - DICHIARAZIONE SOSTITUTIVA &#34;TRACCIABILIT&#192; DEI FLUSSI FINANZIARI&#34;";
                        } else if (coddoc.equals("MOD2")) {
                            titolo = "ALLEGATO G2 - MODELLO DI PERCORSO FORMATIVO";
                        } else if (coddoc.equals("MOD3")) {
                            titolo = "ALLEGATO G3 - ATTO COSTITUTIVO";
                        }
                    %>

                    <div class="portlet-body">
                        <div class="row">
                            <div class="col-md-12">
                                <div class="col-md-12">
                                    <form action="Upload?action=simpleConvenzioniSA" method="POST" enctype="multipart/form-data" name="f1">
                                        <input type="hidden" name="tipodoc" value="<%=StringEscapeUtils.escapeHtml4(coddoc)%>" />
                                        <div class="portlet light bordered">
                                            <div class="portlet-title">
                                                <div class="caption font-blue"><i class="fa fa-upload font-blue"></i>Carica documento: <%=titolo%></div>
                                            </div>
                                            <div class="portlet-body">
                                                <div class="row">
                                                    <div class="col-md-12">
                                                        <div class="form-group">
                                                            <label class="control-label col-md-1">File <b style="color: red;">*</b> </label>
                                                            <div class="col-md-11">
                                                                <div class="fileinput fileinput-new" data-provides="fileinput">
                                                                    <div class="input-group input-large">
                                                                        <div class="form-control uneditable-input input-fixed input-medium" data-trigger="fileinput">
                                                                            <i class="fa fa-file fileinput-exists"></i>&nbsp;
                                                                            <span class="fileinput-filename"> </span>
                                                                        </div>
                                                                        <span class="input-group-addon btn default btn-file">
                                                                            <span class="fileinput-new"> Select file </span>
                                                                            <span class="fileinput-exists"> Change </span>
                                                                            <input type="file" name="file" required> </span>
                                                                        <a href="javascript:;" class="input-group-addon btn red fileinput-exists" data-dismiss="fileinput"> Remove </a>

                                                                    </div>

                                                                </div>

                                                            </div>
                                                        </div>
                                                        <br>
                                                        <hr>
                                                    </div>
                                                    <div class="col-md-2">
                                                        <a class="btn btn btn-lg btn-block red" href="bando_index.jsp"><i class="fa fa-arrow-left"></i> Indietro</a>
                                                    </div>
                                                    <div class="col-md-10">
                                                        <button type="submit" class="btn btn-lg green-jungle btn-block">
                                                            <i class="fa fa-upload"></i> Carica</button>
                                                    </div>                            
                                                </div>
                                            </div>
                                        </div>
                                    </form>
                                </div> 
                            </div>
                        </div>
                    </div>


                    <%
                        String es = request.getParameter("esito");
                        if (es != null) {
                            String msg = "";
                            String cl = "";
                            if (es.equals("0")) {
                                cl = "alert-success";
                                msg = "Documento eliminato con successo.";
                            }
                            if (es.equals("ok")) {
                                cl = "alert-success";
                                msg = "Documento caricato con successo.";
                            }
                            if (es.equals("1")) {
                                cl = "alert-danger";
                                msg = "Errore durante il caricamento del file. File corrotto o non conforme (verificare dimensione del File). Riprovare.";
                            }
                            if (es.equals("2A")) {
                                cl = "alert-danger";
                                msg = "Errore. Il file caricato non contiene field leggibili, accertarsi di aver caricato il file corretto.";
                            }
                            if (es.equals("2B")) {
                                cl = "alert-danger";
                                msg = "Errore. Il file caricato non contiene il barcode valido, accertarsi di aver caricato il file corretto.";
                            }
                            if (es.equals("3A")) {
                                cl = "alert-danger";
                                msg = "Impossibile caricare il documento. Contattare l'amministratore del sistema. <u>hdpllcalabria@gmail.com</u>";
                            }
                            if (es.equals("3B")) {
                                cl = "alert-danger";
                                msg = "Impossibile caricare il documento. Allegato gi&#224; presente, &#232; necessario eliminare il documento prima di caricarne uno nuovo dello stesso tipo.";
                            }
                            if (es.equals("4")) {
                                cl = "alert-danger";
                                msg = "Impossibile caricare il documento. Contattare l'amministratore del sistema. <u>hdpllcalabria@gmail.com</u>";
                            }
                            if (es.equals("2")) {
                                cl = "alert-danger";
                                msg = "File corrotto/i o non disponibile/i. Riprovare nuovamente.";
                            }
                            if (es.equals("10")) {
                                cl = "alert-danger";
                                msg = "Errore durante il caricamento del file. Allegato già presente, modificare.";
                            }
                            if (es.equals("11")) {
                                cl = "alert-danger";
                                msg = "Errore durante il caricamento del file. La dimensione del File è maggiore di quella consentita (4 MB).";
                            }
                            if (es.equals("90")) {
                                cl = "alert-danger";
                                msg = "Errore durante il caricamento del file. Il file (.pdf) non contiene firme valide.";
                            }
                            if (es.equals("91")) {
                                cl = "alert-danger";
                                msg = "Errore durante il caricamento del file. Il file non è conforme ad un PDF/A.";
                            }
                            if (es.equals("KOO")) {
                                cl = "alert-danger";
                                msg = "Impossibile salvare il cronoprogramma. Riprovare.";
                            }
                    %>
                    <br>
                    <div class="col-md-12">
                        <br>
                        <div class="alert <%=cl%>" style="text-align: center;">
                            <strong><%=msg%></strong>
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




        <script src="</script>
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
        <script src="assets/pages/scripts/dashboard.min.js" type="text/javascript"></script>
        <!-- END THEME GLOBAL SCRIPTS -->
        <!-- BEGIN PAGE LEVEL SCRIPTS -->
        <script src="assets/pages/scripts/components-select2.min.js" type="text/javascript"></script>
        <script src="</script>
        <script src="assets/pages/scripts/components-bootstrap-select.min.js" type="text/javascript"></script>
        <script src="assets/pages/scripts/components-date-time-pickers.min.js" type="text/javascript"></script>
        <script src="assets/soop/js/form-input-mask.min.js" type="text/javascript"></script>
        <!-- END PAGE LEVEL SCRIPTS -->
        <script src="assets/pages/scripts/components-bootstrap-select.min.js" type="text/javascript"></script>
        <!-- BEGIN THEME LAYOUT SCRIPTS -->
        <script src="assets/layouts/global/scripts/quick-sidebar.min.js" type="text/javascript"></script>
        <!-- custom js -->
        <input type="hidden" name="dimmax" id="dimmax" value="<%=Utility.sanitizeInput(String.valueOf(dim))%>">
        <input type="hidden" name="dimmaxetich" id="dimmaxetich" value="<%=Utility.sanitizeInput(dimetichetta)%>">
        <script src="assets/pages/scripts/custom/bando_updocacc.js" type="text/javascript"></script>

    </body>
</html>
<%}%>
