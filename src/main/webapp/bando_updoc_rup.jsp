<%@page import="rc.soop.action.Constant"%>
<%@page import="rc.soop.action.ActionB"%>
<%@page import="rc.soop.util.Utility"%>
<%@page import="org.apache.commons.text.StringEscapeUtils"%>

<!DOCTYPE html>

<!--[if IE 8]> <html lang="en" class="ie8 no-js"> <![endif]-->
<!--[if IE 9]> <html lang="en" class="ie9 no-js"> <![endif]-->
<!--[if !IE]><!-->
<html lang="en" class="no-js">
    <!--<![endif]-->
    <!-- BEGIN HEAD -->
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8" >
        <meta charset="utf-8"/>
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


        <!-- END THEME STYLES -->
        <link rel="shortcut icon" href="favicon.ico"/>
    </head>
    <!-- END HEAD -->
    <!-- BEGIN BODY -->
    <body class="page-full-width page-footer-fixed" style="height: 500px; background-color: white;">
        <%@include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp" %>
        <!-- SETA JAVA -->

        <div id="static" class="modal fade" tabindex="-1" data-backdrop="static" data-keyboard="false">
            <div class="modal-dialog">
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


        <!-- END HEADER -->
        <%
            String username = request.getParameter("userdoc");
        %>

        <!-- END SIDEBAR -->
        <!-- BEGIN CONTENT -->
        <div class="flex-fill">
            <div class="container py-4">
                <div class="row">
                    <div class="col-12">
                        <form action="Upload?action=simpleRUP" method="POST" enctype="multipart/form-data" name="f1" onsubmit="return controlla();" novalidate>
                            <input type="hidden" name="userdoc" value="<%=StringEscapeUtils.escapeHtml4(username)%>"/>

                            <div class="card shadow">
                                <div class="card-header d-flex align-items-center">
                                    <h5 class="mb-0 text-primary">
                                        <svg class="icon icon-primary me-2"><use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use></svg>
                                        <b> Carica allegato alla domanda: </b>
                                    </h5>
                                </div>

                                <div class="card-body p-4">
                                    <div class="row">
                                        <div class="col-12">
                                            <div class="mb-3">
                                                <div class="row">
                                                    <label class="col-sm-3 col-lg-2 form-label active text-primary" for="inputGroupFile01">
                                                        File <strong class="text-danger">*</strong> 
                                                    </label>
                                                    <hr>
                                                    <div class="col-sm-9 col-lg-10">
                                                        <div class="input-group">
                                                            <input type="file" class="form-control" name="file" id="inputGroupFile01" required>
                                                            <label class="form-label active text-primary" for="inputGroupFile01">Scegli file</label>
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                            <hr class="my-4">
                                        </div>

                                        <div class="col-12 d-flex justify-content-end gap-3">

                                            <a class="btn btn-secondary" href="bando_index.jsp">
                                                <svg class="icon icon-sm me-2 icon-white"><use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-left"></use></svg> Indietro
                                            </a>

                                            <button type="submit" class="btn btn-success">
                                                <svg class="icon icon-sm icon-white me-2"><use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use></svg> Carica
                                            </button>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>

        <!-- END PAGE HEADER-->
        <!-- BEGIN PAGE CONTENT-->
        <!-- END PAGE CONTENT-->
        <%
            String es = request.getParameter("esito");
            if (es != null) {
                String msg = "";
                String cl = "";
                if (es.equals("0")) {
                    cl = "alert-success";
                    msg = "Documento caricato con successo";
                }
                if (es.equals("1")) {
                    cl = "alert-danger";
                    msg = "Errore durante il caricamento del file. Riprovare.";
                }
                if (es.equals("2")) {
                    cl = "alert-danger";
                    msg = "File corrotto o non disponibile. Riprovare.";
                }
                if (es.equals("3")) {
                    cl = "alert-danger";
                    msg = "Impossibile careicare il documento. Contattare l'amministratore del sistema.";
                }
        %>
        <br>
        <div class="row">
            <div class="col-md-6">
                <div class="alert <%=cl%>" style="text-align: center;">
                    <button type="button" class="close" data-dismiss="alert" aria-hidden="true"></button>
                    <strong><%=msg%></strong>
                </div>
            </div>
        </div>
        <%}%>
        <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>
        <!-- END FOOTER -->
        <!-- BEGIN JAVASCRIPTS(Load javascripts at bottom, this will reduce page load time) -->
        <!-- BEGIN CORE PLUGINS -->
        <!--[if lt IE 9]>
           <script src="assets/plugins/respond.min.js"></script>
           <script src="assets/plugins/excanvas.min.js"></script> 
           <![endif]-->
        <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"></script>
        <script src='assets/soop/js/utility.js'></script>

        <!-- END CORE PLUGINS -->
        <!-- BEGIN PAGE LEVEL PLUGINS -->
        <!-- END PAGE LEVEL PLUGINS -->
        <!-- BEGIN THEME GLOBAL SCRIPTS -->
        <!-- END THEME GLOBAL SCRIPTS -->
        <!-- BEGIN PAGE LEVEL SCRIPTS -->
        <script src="Bootstrap2024/assets/js/select2.min.js" type="text/javascript"></script>
        <script src="assets/pages/scripts/components-bootstrap-select.min.js" type="text/javascript"></script>
        <script src="assets/pages/scripts/components-date-time-pickers.min.js" type="text/javascript"></script>
        <!-- END PAGE LEVEL SCRIPTS -->
        <script src="assets/pages/scripts/components-bootstrap-select.min.js" type="text/javascript"></script>
        <!-- BEGIN THEME LAYOUT SCRIPTS -->
        <!-- custom js -->
        <script src="assets/pages/scripts/custom/bando_updoc_rup.js" type="text/javascript"></script>
    </body>
    <!-- END BODY -->
</html>
<!-- Localized -->