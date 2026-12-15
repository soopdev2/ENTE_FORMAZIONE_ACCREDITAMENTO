<%-- 
    Document   : bando_index2
    Created on : 28-lug-2017, 15.43.51
    Author     : rcosco
--%>

<%@page import="rc.soop.entity.Disponibilita_rc"%>
<%@page import="rc.soop.entity.Inquadramento_rc"%>
<%@page import="rc.soop.entity.Qualificazione_rc"%>
<%@page import="rc.soop.entity.Titolistudio_rc"%>
<%@page import="java.util.List"%>
<%@page import="rc.soop.entity.AllegatoB"%>
<%@page import="rc.soop.entity.Items"%>
<%@page import="rc.soop.entity.Prov_rc"%>
<%@page import="rc.soop.entity.Docenti"%>
<%@page import="rc.soop.entity.Domandecomplete"%>
<%@page import="rc.soop.entity.Docbandi"%>
<%@page import="rc.soop.entity.Docuserbandi"%>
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
        <script type="text/javascript">
            <%
                String bandorif = Utility.checkAttribute(session, "bandorif");
                String username = Utility.checkAttribute(session, "username");
                String allegato_A_B = request.getParameter("allegato_A_B");
                Liste li = new Liste(bandorif, username);

                ArrayList<Prov_rc> province = li.getProvince();
                ArrayList<Prov_rc> reg = li.getReg();
                ArrayList<Titolistudio_rc> titolistudio = li.getTitolistudio();
                ArrayList<Qualificazione_rc> qualifiche = li.getQualifiche();
                ArrayList<Inquadramento_rc> inquadr = li.getInquadr();
                ArrayList<Disponibilita_rc> disponibilita = li.getDisponibilita();
                boolean statoDomanda = ActionB.getStatoDomanda(username);
                int totaledocenti = 0;
            %>


        </script>

        <link rel="stylesheet" type="text/css" href="assets/soop/css/daterangepicker.css" />

        <link href="assets/layouts/layout/css/custom.min.css" rel="stylesheet" type="text/css" />

    </head>

    <body class="d-flex flex-column min-vh-100" page-sidebar-closed" onload="mostraAuleFx();">

        <%@include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp" %>
        <nav class="navbar navbar-expand-lg has-megamenu" aria-label="Menu principale">
            <button type="button" aria-label="Mostra o nascondi il menu" class="custom-navbar-toggler" aria-controls="menu" aria-expanded="false" data-bs-toggle="navbarcollapsible" data-bs-target="#navbar-E">
                <span>
                    <svg role="img" class="icon"><use href="Bootstrap2024/assets/svg/sprites.svg#it-burger"></use></svg>
                </span>
            </button>
            <div class="navbar-collapsable" id="navbar-E">
                <div class="overlay fade"></div>
                <div class="close-div">
                    <button type="button" aria-label="Chiudi il menu" class="btn close-menu">
                        <span><svg role="img" class="icon"><use href="Bootstrap2024/assets/svg/sprites.svg#it-close-big"></use></svg></span>
                    </button>
                </div>
                <div class="menu-wrapper justify-content-lg-between">
                    <ul class="navbar-nav">
                        <li class="nav-item active">
                            <a class="nav-link " href="bando_index.jsp"><span>HOME</span></a>
                        </li>
                        <li class="nav-item active">
                            <a class="nav-link  " href="faq.jsp"><span>FAQ</span></a>
                        </li>
                        <li class="nav-item active">
                            <a class="nav-link active" href="#"><span> COMPILAZIONE DICHIARAZIONI</span></a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>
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

                    <div id="confirm" class="modal fade" tabindex="-1" data-backdrop="confirm" data-keyboard="false">
                        <div class="modal-dialog modal-lg">
                            <div class="modal-content">
                                <div class="modal-header">
                                    <h4 class="modal-title">Verifica Compilazione</h4>
                                </div>
                                <div class="modal-body">
                                    <p id="primariga">
                                        Verificare che tutti i campi siano compilati correttamente.
                                    </p>
                                    <p id="msgcompil">

                                    </p>
                                </div>
                                <div class="modal-footer" id="groupbtn2">
                                    <button type="button" data-dismiss="modal" class="btn red" onclick="return dismiss('confirm');">CHIUDI</button>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div id="confirm2" class="modal fade" tabindex="-1" data-backdrop="confirm2" data-keyboard="false">
                        <div class="modal-dialog modal-lg">
                            <div class="modal-content">
                                <div class="modal-header">
                                    <h4 class="modal-title">Verifica Compilazione</h4>
                                </div>
                                <div class="modal-body">
                                    <p>
                                        Sei sicuro di voler procedere nella compilazione della domanda?
                                    </p>
                                    <p id="msgcompil2">

                                    </p>
                                </div>
                                <div class="modal-footer" id="groupbtn2">
                                    <button type="button" class="btn green" onclick="return submitfor();">SI</button>
                                    <button type="button" data-dismiss="modal" class="btn red" onclick="return dismiss('confirm2');">NO</button>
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
                            <h3 class="page-title text-primary"><b>Inserimento dati</b></h3>
                        </div>
                        <div class="col-md-3" style="text-align: right;">
                            <!--                            <img src="assets/soop/img/logo_blue_1.png" alt="logo" height="70px"/>-->
                        </div>
                    </div>
                    <%                        boolean esisteAllegatoA = ActionB.esisteAllegatoA(username);
                        boolean esisteAllegatoB = ActionB.esisteAllegatoB(username);
                        boolean esisteAllegatoC2 = ActionB.esisteAllegatoC2(username);

                        boolean verificaDomandaCompleta = ActionB.verificaDomandaCompleta(username);

                        String es = request.getParameter("esito");
                        String msg = "";
                        String inte = "";
                        if (es != null) {
                            if (es.equals("ok")) {
                                inte = "<i class='icon text-success'></i> Operazione Completata";
                                msg = "Documenti docente caricati con successo.";
                            } else if (es.equals("ok1")) {
                                inte = "<i class='icon text-success'></i> Operazione Completata";
                                msg = "Documenti docente eliminato con successo.";
                            } else if (es.equals("ok2")) {
                                inte = "<i class='icon text-success'></i> Operazione Completata";
                                msg = "Sezione compilata con successo.";
                            } else if (es.equals("ok3")) {
                                inte = "<i class='icon text-success'></i> Operazione Completata";
                                msg = "Eliminazione dati allegato B1 completata con successo.";
                            } else if (es.equals("okb1")) {
                                inte = "<i class='icon text-success'></i> Operazione Completata";
                                msg = "Puoi ora tornare alla Home per caricare gli eventuali documenti rimanenti.";
                            } else if (es.equals("ko")) {
                                inte = "<i class='icon text-danger'></i> Errore inserimento";
                                msg = "Impossibile salvare i file, riprovare.";
                            } else if (es.equals("ko1")) {
                                inte = "<i class='icon text-danger'></i> Errore durante la fase di eliminazione";
                                msg = "Impossibile eliminare il fascicolo del docente, riprovare.";
                            } else if (es.equals("ko2")) {
                                inte = "<i class='icon text-danger'></i> Errore durante la fase di compilazione";
                                msg = "Impossibile completare tale operazione, riprovare.";
                            } else if (es.equals("ko3")) {
                                inte = "<i class='icon text-danger'></i> Errore durante la fase di cancellazione";
                                msg = "Impossibile completare tale operazione, riprovare.";
                            } else if (es.equals("ko4")) {
                                inte = "<i class='icon text-danger'></i> Impossibile caricare i files. Verificare che l'estensione sia corretta";
                                msg = "Impossibile completare tale operazione, riprovare.";
                            }
                    %>
                    <br>
                    <div class="modal fade" role="dialog" >
                        <button type="button" class="btn btn-info btn-lg" data-toggle="modal" id="myModal4but" data-target="#myModal4"></button>

                    </div>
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
                    <%}%>
                    <div class="row">
                        <div class="col-md-12"> 
                            <div class="alert alert-info uppercase text-justify">
                                Controlla con attenzione i dati inseriti in questa sezione prima di salvare, completata la procedura non sar&#224; possibile modificare i dati ma solo eliminare l'intera sezione e compilare nuovamente la sezione.
                                <%if (allegato_A_B.equals("C2")) {%>
                                <br><b>NELLA SEZIONE "DATI RICHIEDENTE" VANNO INSERITI I DATI DEL FIRMATARIO DELLA DOMANDA DI ACCREDITAMENTO.</b>  
                                <%} else if (allegato_A_B.equals("C")) {%>
                                <br><b>N.B. ciascun CV, pena esclusione, deve essere debitamente firmato dal docente (firma leggibile e per esteso nell'ultima pagina), 
                                    contenere l'autorizzazione al trattamento dei dati personali ai sensi del GDPR 2016/679,
                                    contenere la dichiarazione ai sensi della 445/2000 sulla veridicit&#192; dei dati dichiarati.</b>
                                    <%}%>
                            </div>
                            <% if (allegato_A_B.equals("A") && !esisteAllegatoA) {%>

                            <div class="it-card">
                                <div class="it-card-header d-flex justify-content-between align-items-center bg-warning">
                                    <h4 class="it-card-title text-white">
                                        <svg class="icon icon-sm icon-white" style="margin-left: 5px;"><use href="Bootstrap2024/assets/svg/sprites.svg#it-pencil"></use></svg>
                                        Compilazione dichiarazioni
                                    </h4>
                                    <button class="btn btn-sm btn-outline-light" type="button" data-bs-toggle="collapse" data-bs-target="#formCompilazione" aria-expanded="true" aria-controls="formCompilazione">
                                        <span class="visually-hidden">Mostra/Nascondi</span>
                                        <svg class="icon icon-white" ><use href="Bootstrap2024/assets/svg/sprites.svg#it-expand"></use></svg>
                                    </button>
                                </div>
                                <div class="it-card-body collapse show" id="formCompilazione">

                                    <form name="formregist" role="form" action="Operazioni?action=allegato_A" method="post" class="form-horizontal" id="formModelloA">
                                        <input type="hidden" name="username" value="<%=username%>"/>
                                        <!--Operazioni?action=complinea1-->
                                        <div class="mb-5">
                                            <p>
                                                Ai sensi degli articoli 46 e 47 del DPR 28.12.2000 n. 445, consapevole delle sanzioni penali previste dall’articolo 76 del medesimo D.P.R., per le ipotesi di falsità in atti e dichiarazioni mendaci ivi indicate:
                                            </p>

                                            <h5 class="mt-4">
                                                <strong>PUNTO 1)</strong> di essere (selezionare le caselle di interesse):
                                                <span class="text-danger" data-bs-toggle="tooltip" data-bs-placement="bottom" title="CAMPO OBBLIGATORIO">*</span>
                                            </h5>

                                            <div class="form-check">
                                                <input class="form-check-input" type="checkbox" value="" id="ch1" name="ch1">
                                                <label class="form-label active" for="ch1">Soggetto Singolo</label>
                                            </div>

                                            <div class="form-check">
                                                <input class="form-check-input" type="checkbox" value="" id="ch2" name="ch2">
                                                <label class="form-label active" for="ch2">Costituenda ATI/ATS o costituenda rete di imprese</label>
                                            </div>

                                            <div class="form-check">
                                                <input class="form-check-input" type="checkbox" value="" id="ch3" name="ch3">
                                                <label class="form-label active" for="ch3">Costituita ATI/ATS con mandato di rappresentanza specifico al capofila</label>
                                            </div>

                                            <div class="form-check">
                                                <input class="form-check-input" type="checkbox" value="" id="ch4" name="ch4">
                                                <label class="form-label active" for="ch4">Costituita rete contratto con organo comune con potere di rappresentanza</label>
                                            </div>

                                            <div class="form-check">
                                                <input class="form-check-input" type="checkbox" value="" id="ch5" name="ch5">
                                                <label class="form-label active" for="ch5">Consorzio / Fondazione / Rete soggetto con soggettività giuridica</label>
                                            </div>

                                            <hr class="my-4">

                                            <p class="mb-2">Con il seguente requisito:</p>

                                            <div class="form-check mb-3">
                                                <input class="form-check-input" type="checkbox" id="ch6" name="ch6">
                                                <label class="form-label active" for="ch6">
                                                    Agenzia Formativa accreditata presso la Regione Sicilia ai sensi della Delibera n.1407/2016
                                                </label>
                                            </div>

                                            <div class="mb-3 d-flex align-items-center gap-2">
                                                <label for="iscrizione" class="form-label mb-0">N. di iscrizione</label>
                                                <input type="text" id="iscrizione" name="iscrizione" class="form-control text-uppercase" placeholder="...." maxlength="20" readonly style="width: 200px;">
                                                <i class="bi bi-info-circle" data-bs-toggle="tooltip" data-bs-placement="bottom"
                                                   title="In caso di costituenda/costituita ATI/ATS o di costituenda/costituita rete di imprese – Rete contratto, indicare il n° di iscrizione della Mandataria"></i>
                                            </div>

                                            <div id="tabati" class="mt-4" style="display: none;">
                                                <hr>
                                                <label for="elencoenti" class="form-label">In caso di ATI/ATS o rete di imprese, elencare gli Enti/Società mandanti:</label>
                                                <div class="mb-2">
                                                    <input type="text" id="elencoenti" name="elencoenti" class="form-control text-uppercase" placeholder="....">
                                                </div>
                                                <label for="numiscrreg" class="form-label">Numero di iscrizione</label>
                                                <div>
                                                    <input type="text" id="numiscrreg" name="numiscrreg" class="form-control text-uppercase" placeholder="....">
                                                </div>
                                            </div>

                                            <hr class="my-4">

                                            <h5 class="mb-3">
                                                <strong>PUNTO 2)</strong> di disporre, secondo quanto riportato nella sottostante tabella/e, di n.&nbsp;
                                                <select id="aule" name="aule" class="form-control select2" onchange="mostraaule(this.id);">
                                                    <option value="1">01</option>
                                                    <option value="2">02</option>
                                                    <option value="3">03</option>
                                                    <option value="4">04</option>
                                                    <option value="5">05</option>
                                                </select>
                                                <br>
                                                &nbsp;aula/e da destinare alle attività formative oggetto dell’Avviso
                                            </h5>

                                            <p class="small">
                                                Qualora, tra le sedi sottoindicate, ci siano locali non registrati ai sensi della DGR 1407/2016 e ss.mm.ii., è necessario redigere l’Allegato F.
                                            </p>
                                        </div>
                                        <div class="clearfix"></div>
                                        <hr>
                                        <table style="width: 100%;">
                                            <thead>
                                                <tr>
                                                    <th colspan="2" style="text-align: center;" class="bg-primary text-white"><h4><b>Compilazione aule</b> 
                                                        </h4>
                                                    </th>
                                                </tr>
                                            </thead>
                                        </table>
                                        <hr>
                                        <div class="row g-3">
                                            <% for (int i = 1; i <= 5; i++) {
                                                    String indicet1 = (i > 1) ? String.valueOf(i) : "";
                                            %>
                                            <div class="col-12">
                                                <div class="it-card it-card-bg it-card-bg-light">
                                                    <div class="it-card-header">
                                                        <h5 class="it-card-title text-center text-primary"><b>Aula <%=i%></b></h5>
                                                        <hr style="border: 2px solid;">
                                                    </div>
                                                    <br>
                                                    <div class="it-card-body">
                                                        <div class="row g-3">
                                                            <div class="col-md-6">
                                                                <label for="indirizzo<%=indicet1%>" class="form-label active">Indirizzo <span class="text-danger">*</span></label>
                                                                <input type="text" class="form-control text-uppercase" id="indirizzo<%=indicet1%>" name="indirizzo<%=indicet1%>" data-index="<%= indicet1%>" maxlength="100" placeholder="...">

                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="citta<%=indicet1%>" class="form-label active">Città <span class="text-danger">*</span></label>
                                                                <select id="citta<%=indicet1%>" name="citta<%=indicet1%>" class="form-control border select2" data-index="<%= indicet1%>">
                                                                    <option value="">...</option>
                                                                </select>
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="provincia<%=indicet1%>" class="form-label active">Provincia <span class="text-danger">*</span></label>
                                                                <select id="provincia<%=indicet1%>" name="provincia<%=indicet1%>" class="form-control border select2" data-index="<%= indicet1%>">
                                                                    <option value="">...</option>
                                                                    <% for (int p = 0; p < province.size(); p++) {%>
                                                                    <option value="<%=StringEscapeUtils.escapeHtml4(province.get(p).getCodiceprovincia())%>">
                                                                        <%=StringEscapeUtils.escapeHtml4(province.get(p).getProvincia()).toUpperCase()%>
                                                                    </option>
                                                                    <% }%>
                                                                </select>
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="regioneaula<%=indicet1%>" class="form-label active">Regione <span class="text-danger">*</span></label>
                                                                <select id="regioneaula<%=indicet1%>" name="regioneaula<%=indicet1%>" class="form-control border select2" data-index="<%= indicet1%>">
                                                                    <option value="">...</option>
                                                                    <% for (int p = 0; p < reg.size(); p++) {%>
                                                                    <option value="<%=StringEscapeUtils.escapeHtml4(reg.get(p).getCodiceprovincia())%>">
                                                                        <%=StringEscapeUtils.escapeHtml4(reg.get(p).getProvincia()).toUpperCase()%>
                                                                    </option>3333
                                                                    <% }%>
                                                                </select>
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="titolo<%=indicet1%>" class="form-label active">Titolo di disponibilità <span class="text-danger">*</span></label>
                                                                <select id="titolo<%=indicet1%>" name="titolo<%=indicet1%>" class="form-control select2">
                                                                    <option value="">...</option>
                                                                    <% for (int p = 0; p < disponibilita.size(); p++) {%>
                                                                    <option value="<%=Utility.sanitizeInput(String.valueOf(disponibilita.get(p).getCodice()))%>">
                                                                        <%=StringEscapeUtils.escapeHtml4(disponibilita.get(p).getDescrizione()).toUpperCase()%>
                                                                    </option>
                                                                    <% }%>
                                                                </select>
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="estremi<%=indicet1%>" class="form-label active">Estremi - Mq aula <span class="text-danger">*</span></label>
                                                                <input type="text" class="form-control decimalvalue" id="estremi<%=indicet1%>" name="estremi<%=indicet1%>" placeholder="..." maxlength="10">
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="accreditamento<%=indicet1%>" class="form-label active">Accr. Regionale <span class="text-danger">*</span></label>
                                                                <select id="accreditamento<%=indicet1%>" name="accreditamento<%=indicet1%>" class="form-control border select2">
                                                                    <option value="">...</option>
                                                                    <option value="SI">SI</option>
                                                                    <option value="NO">NO</option>
                                                                </select>
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="responsabile<%=indicet1%>" class="form-label active">Nominativo Responsabile <span class="text-danger">*</span></label>
                                                                <input type="text" class="form-control text-uppercase" id="responsabile<%=indicet1%>" name="responsabile<%=indicet1%>" data-index="<%=indicet1%>" maxlength="50" placeholder="...">
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="mailresponsabile<%=indicet1%>" class="form-label active">Mail Responsabile <span class="text-danger">*</span></label>
                                                                <input type="email" class="form-control" id="mailresponsabile<%=indicet1%>" name="mailresponsabile<%=indicet1%>" data-index="<%=indicet1%>" maxlength="50" placeholder="..." onchange="return fieldNoEuroMail(this.id);" required>
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="telresponsabile<%=indicet1%>" class="form-label active">Telefono Responsabile <span class="text-danger">*</span></label>
                                                                <input type="text" class="form-control" id="telresponsabile<%=indicet1%>" name="telresponsabile<%=indicet1%>" data-index="<%=indicet1%>" maxlength="20" placeholder="..." onchange="return fieldOnlyNumber(this.id);">
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="responsabileAmm<%=indicet1%>" class="form-label active">Nominativo Ref. Amministrativo <span class="text-danger">*</span></label>
                                                                <input type="text" class="form-control text-uppercase" id="responsabileAmm<%=indicet1%>" name="responsabileAmm<%=indicet1%>" data-index="<%=indicet1%>" maxlength="50" placeholder="...">
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="mailresponsabileAmm<%=indicet1%>" class="form-label active">Mail Ref. Amministrativo <span class="text-danger">*</span></label>
                                                                <input type="email" class="form-control" id="mailresponsabileAmm<%=indicet1%>" name="mailresponsabileAmm<%=indicet1%>" data-index="<%=indicet1%>" maxlength="50" placeholder="..." onchange="return fieldNoEuroMail(this.id);" required>
                                                            </div>
                                                            <div class="col-md-6">
                                                                <label for="telresponsabileAmm<%=indicet1%>" class="form-label active">Telefono Ref. Amministrativo <span class="text-danger">*</span></label>
                                                                <input type="text" class="form-control" id="telresponsabileAmm<%=indicet1%>" name="telresponsabileAmm<%=indicet1%>" data-index="<%=indicet1%>" maxlength="20" placeholder="..." onchange="return fieldOnlyNumber(this.id);">
                                                            </div>
                                                        </div>
                                                    </div>

                                                </div>
                                            </div>
                                            <% } %>
                                        </div>

                                        <div class="clearfix"></div>
                                        <hr>
                                        <div class="row g-3">

                                            <!-- PUNTO 3 -->
                                            <div class="col-12">
                                                <h6><strong>PUNTO 3)</strong></h6>
                                                <p>
                                                    Che la PEC, ove potranno essere inviate le comunicazioni relative al presente procedimento, 
                                                    anche ai fini del controllo sui requisiti richiesti, è <span class="text-danger">*</span>
                                                </p>
                                                <div class="input-group">
                                                    <span class="input-icon">
                                                        <i id="check_pec" class="fa"></i>
                                                    </span>
                                                    <input type="email" class="form-control" id="pec" name="pec" placeholder="pec@..." 
                                                           onchange="return fieldNoEuroMail(this.id);" required maxlength="50">
                                                </div>
                                                <hr>
                                            </div>

                                            <!-- PUNTO 4 -->
                                            <div class="col-12">
                                                <h6><strong>PUNTO 4)</strong></h6>
                                                <p>
                                                    Saranno allegati
                                                    <select id="numeroDocenti" name="numeroDocenti" class="form-control border select2">
                                                        <option value="1">1</option>
                                                        <option value="2">2</option>
                                                        <option value="3">3</option>
                                                        <option value="4">4</option>
                                                        <option value="5">5</option>
                                                    </select>
                                                    Fascicolo/i Docente, comprensivi di:
                                                </p>
                                                <ul>
                                                    <li>Allegato B1 per ciascun docente inserito nell'elenco docenti di cui all’Allegato B.</li>
                                                    <li>Curriculum Vitae docente, sottoscritto dal docente con firma leggibile, con allegato relativo documento di identità fronte/retro in corso di validità.</li>
                                                </ul>
                                                <hr>
                                            </div>

                                            <!-- PUNTO 5 -->
                                            <div class="col-12">
                                                <h6><strong>PUNTO 5)</strong> Consenso al trattamento dei dati:</h6>

                                                <div class="form-check mb-2">
                                                    <input class="form-check-input" type="checkbox" name="privacy1" id="privacy1">
                                                    <label class="form-label active" for="privacy1">
                                                        Autorizzo, ai sensi dell’art. 13 del Regolamento (UE) 2016/679, al trattamento dei propri dati, anche personali, 
                                                        per l’invio di newsletter ed eventi organizzati dall’Ente Nazionale Per il Microcredito.
                                                    </label>
                                                </div>

                                                <div class="form-check">
                                                    <input class="form-check-input" type="checkbox" name="privacy2" id="privacy2">
                                                    <label class="form-label active" for="privacy2">
                                                        Autorizzo l'analisi delle mie preferenze e degli interessi desunti, ad esempio, dai click online su articoli/sezioni 
                                                        del sito web dell’Ente Nazionale per il Microcredito per l’invio di comunicazioni personalizzate e per effettuare azioni 
                                                        mirate di business intelligence.
                                                    </label>
                                                </div>
                                                <hr>
                                            </div>

                                        </div>

                                    </form>
                                    <div class="row">
                                        <div class="col-md-2">
                                            <a class="btn btn-block btn-secondary" href="bando_index.jsp"><svg class="icon icon-white"><use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-left"></use></svg> Indietro</a>
                                        </div>
                                        <div class="col-md-10">
                                            <button type="button" class="btn btn-success btn-block" onclick="return controllaReg1();"><svg class="icon icon-white"><use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use></svg> Salva dati</button>
                                        </div>                            
                                    </div>
                                </div>
                            </div>
                            <%} else if (allegato_A_B.equals("B") && !esisteAllegatoB) {
                                totaledocenti = ActionB.getDocentiAllegatoA(username);
                                //String tiposoggetto = ActionB.getTipoSoggetto(username);
%>
                            <div class="portlet-body">
                                <form name="formregist" role="form" action="Operazioni?action=allegato_B" method="post"  class="form-horizontal" id="formModelloB">
                                    <input type="hidden" name="username" value="<%=username%>"/>
                                    <input type="hidden" name="totaledocenti" value="<%=totaledocenti%>"/>

                                    <table style="width: 100%;">
                                        <thead>
                                            <tr>
                                                <th colspan="2" style="text-align: center; background-color: silver;">
                                                    <h4><b>ELENCO DOCENTI</b></h4>
                                                </th>
                                            </tr>
                                        </thead>
                                    </table>
                                    <hr>
                                    <table style="width: 100%;">
                                        <%for (int s = 1; s < 6; s++) {%>
                                        <tr style="border-bottom: 3px;" class="docenteclasse<%=s%>" id="docenteclasse<%=s%>">
                                            <th colspan="4" style="text-align: center;" ><span class="help-block bordered">
                                                    Docente <%=s%> 
                                                </span> <hr>
                                            </th>
                                        </tr>
                                        <tr class="docenteclasse<%=s%>">
                                            <td>
                                                <div class="row">
                                                    <div class="col-md-12">
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Nome<span class="text-danger popovers" data-trigger="hover" 
                                                                                  data-container="body" data-placement="bottom"
                                                                                  data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <input class="form-control uppercase" id="docNome<%=s%>" name="docNome<%=s%>" required
                                                                           placeholder="...." type="text" onchange="return fieldNoEuro(this.id);" maxlength="50" />
                                                                </div>
                                                            </div>
                                                        </div>
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Cognome<span class="text-danger popovers" data-trigger="hover" 
                                                                                     data-container="body" data-placement="bottom"
                                                                                     data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <input class="form-control uppercase" id="docCognome<%=s%>" name="docCognome<%=s%>" required
                                                                           placeholder="...." type="text"  onchange="return fieldNoEuro(this.id);" maxlength="50" />
                                                                </div>
                                                            </div>
                                                        </div>
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Codice Fiscale<span class="text-danger popovers" data-trigger="hover" 
                                                                                            data-container="body" data-placement="bottom"
                                                                                            data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <input class="form-control uppercase" id="docCF<%=s%>" 
                                                                           name="docCF<%=s%>" required
                                                                           placeholder="...." type="text"  onchange="return fieldNoEuro(this.id);" maxlength="16"/>
                                                                </div>
                                                            </div>
                                                        </div>
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Comune di Nascita <span class="text-danger popovers" data-trigger="hover" 
                                                                                                data-container="body" data-placement="bottom"
                                                                                                data-content="CAMPO OBBLIGATORIO"> &#42;</span><small>(per stranieri indicare la NAZIONE)</small>
                                                                    </span>
                                                                    <input type="hidden" id="comunecf<%=s%>" name="comunecf<%=s%>" />
                                                                    <select id="doccomune<%=s%>" name="doccomune<%=s%>" class="form-control border select2" data-placeholder="..." required></select>

                                                                </div>
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-12">
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Data di Nascita<span class="text-danger popovers" data-trigger="hover" 
                                                                                             data-container="body" data-placement="bottom"
                                                                                             data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <input class="form-control form-control-inline date-picker_r" 
                                                                           size="16" type="text" id="docdatanascita<%=s%>" required
                                                                           name="docdatanascita<%=s%>" maxlength="10"/>
                                                                </div>
                                                            </div>
                                                        </div>
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Sesso<span class="text-danger popovers" data-trigger="hover" 
                                                                                   data-container="body" data-placement="bottom"
                                                                                   data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <select id="docsesso<%=s%>" name="docsesso<%=s%>" class="form-control border select2" data-placeholder="..." required>
                                                                        <option value="">...</option>
                                                                        <option value="M">MASCHILE</option>
                                                                        <option value="F">FEMMINILE</option>
                                                                    </select>

                                                                </div>
                                                            </div>
                                                        </div>
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Regione di Residenza<span class="text-danger popovers" data-trigger="hover" 
                                                                                                  data-container="body" data-placement="bottom"
                                                                                                  data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <select id="docregione<%=s%>" name="docregione<%=s%>" class="form-control border select2" data-placeholder="..." required>
                                                                        <option value="">...</option>
                                                                        <%for (int p = 0; p < reg.size(); p++) {%>
                                                                        <option value="<%=StringEscapeUtils.escapeHtml4(reg.get(p).getCodiceprovincia())%>"><%=StringEscapeUtils.escapeHtml4(reg.get(p).getProvincia()).toUpperCase()%></option>
                                                                        <%}%>
                                                                        <option value="EE">ESTERO</option>
                                                                    </select>


                                                                </div>
                                                            </div>
                                                        </div>
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Indirizzo Email<span class="text-danger popovers" data-trigger="hover" 
                                                                                             data-container="body" data-placement="bottom"
                                                                                             data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <div class="input-icon right">
                                                                        <i id="check_docmail<%=s%>" class="fa"></i>
                                                                        <input type="text" class="form-control" 
                                                                               name="docmail<%=s%>" placeholder="..." id="docmail<%=s%>"
                                                                               onchange="return fieldNoEuroMail(this.id);" data-index="<%= s%>" maxlength="50" required /></div>
                                                                </div>
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-12">
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Indirizzo PEC<span class="text-danger popovers" data-trigger="hover" 
                                                                                           data-container="body" data-placement="bottom"
                                                                                           data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>

                                                                    <div class="input-icon right">
                                                                        <i id="check_docpec<%=s%>" class="fa"></i>
                                                                        <input type="text" class="form-control" 
                                                                               name="docpec<%=s%>" placeholder="..." 
                                                                               id="docpec<%=s%>" data-index="<%= s%>"
                                                                               onchange="return fieldNoEuroMail(this.id);" 
                                                                               maxlength="50" required />
                                                                    </div>
                                                                </div>
                                                            </div>
                                                        </div>

                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Numero di cellulare (Senza +39)<span class="text-danger popovers" data-trigger="hover" 
                                                                                                             data-container="body" data-placement="bottom"
                                                                                                             data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <input type="text" class="form-control" name="doctel<%=s%>"
                                                                           placeholder="..." id="doctel<%=s%>" onchange="return fieldOnlyNumber(this.id);" maxlength="20" required />
                                                                </div>
                                                            </div>
                                                        </div>
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Titolo di Studio pi&#249; Elevato<span class="text-danger popovers" data-trigger="hover" 
                                                                                                               data-container="body" data-placement="bottom"
                                                                                                               data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <select id="doctitolistudio<%=s%>" data-index="<%= s%>" name="doctitolistudio<%=s%>" class="form-control border select2" data-placeholder="..." required>
                                                                        <option value="">...</option>
                                                                        <%for (int p = 0; p < titolistudio.size(); p++) {%>
                                                                        <option value="<%=Utility.sanitizeInput((String.valueOf(titolistudio.get(p).getCodice())))%>"><%=StringEscapeUtils.escapeHtml4(titolistudio.get(p).getDescrizione()).toUpperCase()%></option>
                                                                        <%}%>
                                                                    </select>

                                                                </div>
                                                            </div>
                                                        </div>

                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Area prevalente di qualificazione<span class="text-danger popovers" data-trigger="hover" 
                                                                                                               data-container="body" data-placement="bottom"
                                                                                                               data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <select id="docqualifiche<%=s%>" data-index="<%= s%>" name="docqualifiche<%=s%>" class="form-control border select2" data-placeholder="..." required >
                                                                        <option value="">...</option>
                                                                        <%for (int p = 0; p < qualifiche.size(); p++) {%>
                                                                        <option value="<%=Utility.sanitizeInput(String.valueOf(qualifiche.get(p).getId()))%>"><%=StringEscapeUtils.escapeHtml4(qualifiche.get(p).getDescrizione()).toUpperCase()%></option>
                                                                        <%}%>
                                                                    </select>

                                                                </div>
                                                            </div>
                                                        </div>
                                                    </div>

                                                    <div class="col-md-12">
                                                        <div class="col-md-3">
                                                            <div class="form-group">
                                                                <label class="control-label col-md-1"></label>
                                                                <div class="col-md-11">
                                                                    <span class="help-block">
                                                                        Inquadramento<span class="text-danger popovers" data-trigger="hover" 
                                                                                           data-container="body" data-placement="bottom"
                                                                                           data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                    </span>
                                                                    <select id="docinquadr<%=s%>" data-index="<%= s%>" name="docinquadr<%=s%>" class="form-control border select2" data-placeholder="..." required >
                                                                        <option value="">...</option>
                                                                        <%for (int p = 0; p < inquadr.size(); p++) {%>
                                                                        <option value="<%=Utility.sanitizeInput((String.valueOf(inquadr.get(p).getId())))%>"><%=StringEscapeUtils.escapeHtml4(inquadr.get(p).getDescrizione()).toUpperCase()%></option>
                                                                        <%}%>
                                                                    </select>

                                                                </div>
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </td>
                                        </tr>
                                        <%}%>




                                    </table>
                                </form>
                                <hr>
                                <div class="row">
                                    <div class="col-md-12">
                                        <div class="col-md-2">
                                            <a class="btn btn-block btn-secondary" href="bando_index.jsp"><svg class="icon icon-white"><use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-left"></use></svg> Indietro</a>
                                        </div>
                                        <div class="col-md-10">
                                            <button type="button" class="btn btn-lg btn-success btn-block"   onclick="return controllaReg1();"><i class="icon-save"></i> Salva dati</button>
                                        </div>                            
                                    </div>                            
                                </div>
                            </div>
                            <%} else if (allegato_A_B.equals("C") && esisteAllegatoA && esisteAllegatoB) {%>



                            <div class="portlet-title">
                                <table style="width: 100%;">
                                    <thead>
                                        <tr>
                                            <th colspan="2" style="text-align: center; background-color: silver;">
                                                <h4><i class="icon-pencil-square-o"></i> Allegato/i B1 - Caricamento documenti docente/i</h4>
                                            </th>
                                        </tr>
                                    </thead>
                                </table>
                            </div>
                            <br/>
                            <%
                                List<AllegatoB> al = ActionB.getAllegatoB(username);
                                for (int x = 0; x < al.size(); x++) {
                                    AllegatoB docente = al.get(x);

                            %>
                            <blockquote class="blockquote col-md-12">
                                <div class="row">
                                    <p class="mb-0 col-md-12 uppercase"><u><b>Docente:</b> <%=StringEscapeUtils.escapeHtml4(docente.getNome())%>&nbsp;<%=StringEscapeUtils.escapeHtml4(docente.getCognome())%> - <b>CF:</b> <%=StringEscapeUtils.escapeHtml4(docente.getCF())%></u></p>
                                </div>
                                <br>
                                <div class="row">
                                    <%
                                        boolean isPresenzaAllegatoB1 = ActionB.isPresenzaAllegatoB1(String.valueOf(docente.getId()), username);
                                        boolean presenzaFieldB1 = ActionB.esisteAllegatoB1Field(username, docente.getId());
                                    %>

                                    <%if (isPresenzaAllegatoB1) {%>
                                    <div class="col-md-12">
                                        <div class="col-md-12">
                                            <div class="form-group">
                                                <div class="col-md-6">
                                                    <label class="control-label">
                                                        <i class="icon-check text-success"></i>
                                                        TABELLA RIEPILOGATIVA DELLE ATTIVIT&#192; SVOLTE
                                                    </label>
                                                </div>
                                                <div class="col-md-6">
                                                    <button class="btn btn-success" type="button" 
                                                            onclick="return submitfor('f4<%=docente.getId()%>');">
                                                        Scarica <i class="icon-download"></i>
                                                    </button>
                                                </div>
                                            </div>
                                        </div> 
                                        <div class="col-md-12"><hr></div>
                                        <div class="col-md-12">
                                            <div class="form-group">
                                                <div class="col-md-6">
                                                    <label class="control-label uppercase">
                                                        <i class="icon-check text-success"></i> Curriculum Vitae, sottoscritto con firma leggibile 
                                                    </label>
                                                </div>
                                                <div class="col-md-6">
                                                    <button class="btn btn-success" type="button" 
                                                            onclick="return submitfor('f1<%=docente.getId()%>');">
                                                        Scarica <i class="icon-download"></i>
                                                    </button>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="col-md-12"><hr></div>
                                        <div class="col-md-12">
                                            <div class="form-group">
                                                <div class="col-md-6">
                                                    <label class="control-label uppercase"><i class="icon-check text-success-jungle"></i>
                                                        Documento di identit&#224;, in corso di validit&#224;</label>
                                                </div>
                                                <div class="col-md-6">
                                                    <button class="btn btn-success" type="button" 
                                                            onclick="return submitfor('f5<%=docente.getId()%>');">
                                                        Scarica <i class="icon-download"></i>
                                                    </button>
                                                </div>

                                            </div>
                                        </div>
                                        <div class="col-md-12"><hr></div>
                                            <%if (!verificaDomandaCompleta) {%>
                                        <div class="col-md-2 col-md-offset-5">
                                            <button type="button" class="btn btn-lg red btn-block"
                                                    onclick="return submitfor('eiliminaDoc<%=docente.getId()%>');">
                                                <i class="icon-trash-o"></i> Elimina dati
                                            </button>
                                        </div>
                                        <%}%>
                                    </div>

                                    <form name="f0<%=docente.getId()%>" role="form" action="Download?action=docbandoDocente" method="post" target="_blank">
                                    </form>
                                    <form name="f1<%=docente.getId()%>" role="form" action="Download?action=docbandoDocente" method="post" target="_blank">
                                        <input type="hidden" name="tipodoc" value="cv"/>
                                        <input type="hidden" name="username" value="<%=username%>"/>
                                        <input type="hidden" name="indice" value="<%=docente.getId()%>"/>
                                    </form>
                                    <form name="f4<%=docente.getId()%>" role="form" action="Download?action=docbandoDocente" method="post" target="_blank">
                                        <input type="hidden" name="tipodoc" value="b1"/>
                                        <input type="hidden" name="username" value="<%=username%>"/>
                                        <input type="hidden" name="indice" value="<%=docente.getId()%>"/>
                                    </form>
                                    <form name="f5<%=docente.getId()%>" role="form" action="Download?action=docbandoDocente" method="post" target="_blank">
                                        <input type="hidden" name="tipodoc" value="ci"/>
                                        <input type="hidden" name="username" value="<%=username%>"/>
                                        <input type="hidden" name="indice" value="<%=docente.getId()%>"/>
                                    </form>
                                    <form name="eiliminaDoc<%=docente.getId()%>" role="form" action="Operazioni?action=delDocDocenti" method="post">
                                        <input type="hidden" name="id_doc" value="<%=docente.getId()%>"/>
                                        <input type="hidden" name="username" value="<%=username%>"/>
                                    </form>


                                    <%} else {%>
                                    <form 
                                        id="formregist<%=docente.getId()%>" role="form" action="Operazioni?action=UploadMultiplo" method="post"  
                                        id="doc<%=docente.getId()%>" 
                                        enctype="multipart/form-data" 
                                        onsubmit="return controllamultiplo('<%=docente.getId()%>');">   
                                        <%if (!presenzaFieldB1) {%>  
                                        <div class="col-md-12">
                                            <div class="col-md-6">
                                                <div class="form-group">
                                                    <label class="control-label"><i class="icon-dot-circle-o text-danger"></i> TABELLA RIEPILOGATIVA DELLE ATTIVIT&#192; SVOLTE</label>
                                                    <a href='allegatoB1.jsp?iddocente=<%=docente.getId()%>'
                                                       type="submit" class="btn btn-outline red"> Compila <i class="icon-pencil-square-o"></i></a>
                                                </div>
                                            </div>

                                        </div>
                                        <%} else {%>
                                        <div class="col-md-12">
                                            <div class="col-md-6">
                                                <div class="form-group">
                                                    <label class="control-label uppercase"><i class="icon-check text-success"></i> TABELLA RIEPILOGATIVA DELLE ATTIVIT&#192; SVOLTE</label>
                                                </div>
                                            </div>
                                            <!--
                                            <div class="col-md-6">
                                                <div class="form-group">
                                                    <label class="control-label uppercase"><i class="icon-dot-circle-o text-danger"></i> UPLOAD TABELLA RIEPILOGATIVA FIRMATA DAL SOGGETTO ATTUATORE IN FORMATO .P7M</label>
                                                </div>
                                            </div>-->
                                            <div class="col-md-6">
                                                <div class="form-group">
                                                    <button class="btn btn-outline green" type="button"
                                                            onclick="scaricaFile('Download', {
                                                                        'iddocente': '<%=docente.getId()%>',
                                                                        'username': '<%=username%>',
                                                                        'action': 'docAllegatoB1'
                                                                    });">
                                                        Scarica <i class="icon-download"></i>
                                                    </button>
                                                    <button class="btn btn-outline red" type="button" 
                                                            onclick="scaricaFile('Operazioni', {'iddocente': '<%=docente.getId()%>',
                                                                        'username': '<%=username%>', 'action': 'delDocAllegatoB1'});">
                                                        Elimina <i class="icon-trash-o"></i>
                                                    </button>
                                                </div>
                                            </div>
                                            <%if (false) {%>
                                            <!--
                                <div class="col-md-6">
                                    <div class="form-group">
                                        <div class="fileinput fileinput-new" data-provides="fileinput">
                                            <div class="input-group input-large">
                                                <div class="form-control uneditable-input input-fixed input-medium" data-trigger="fileinput">
                                                    <i class="icon-file fileinput-exists"></i>&nbsp;
                                                    <span class="fileinput-filename"> </span>
                                                </div>
                                                <span class="input-group-addon btn default btn-file">
                                                    <span class="fileinput-new"> Select file </span>
                                                    <span class="fileinput-exists"> Change </span>
                                                    <input required type="file" name="b1_<%=docente.getId()%>" id="b1_<%=docente.getId()%>" class="upmc1"> 
                                                </span>
                                                <a href="javascript:;" class="input-group-addon btn red fileinput-exists" data-dismiss="fileinput"> Remove </a>
                                            </div>
                                        </div>
                                    </div>
                                </div>--><%}%>
                                        </div>
                                        <%}%>
                                        <div class="col-md-12">
                                            <hr>
                                        </div>
                                        <div class="col-md-12">
                                            <div class="col-md-6">
                                                <%if (presenzaFieldB1) {%>
                                                <div class="form-group">
                                                    <label class="control-label uppercase"><i class="icon-dot-circle-o text-danger"></i> Curriculum Vitae, sottoscritto con firma leggibile 
                                                    </label>
                                                    <div class="row separator"></div>
                                                    <div class="fileinput fileinput-new" data-provides="fileinput">
                                                        <div class="input-group input-large">
                                                            <div class="form-control uneditable-input input-fixed input-medium" data-trigger="fileinput">
                                                                <i class="icon-file fileinput-exists"></i>&nbsp;
                                                                <span class="fileinput-filename"> </span>
                                                            </div>
                                                            <span class="input-group-addon btn default btn-file">
                                                                <span class="fileinput-new"> Select file </span>
                                                                <span class="fileinput-exists"> Change </span>
                                                                <input required type="file" name="cv_<%=docente.getId()%>" id="cv_<%=docente.getId()%>" class="upmc2"> </span>
                                                            <a href="javascript:;" class="input-group-addon btn red fileinput-exists" data-dismiss="fileinput"> Remove </a>
                                                        </div>
                                                    </div>
                                                </div>
                                                <%} else {%>
                                                <div class="form-group">
                                                    <label class="control-label uppercase"><i class="icon-dot-circle-o text-danger"></i> Curriculum Vitae, sottoscritto con firma leggibile 
                                                    </label>
                                                    <div class="alert alert-info" style="font-size: 14px;"><i class="icon-info-circle"></i> PRIMA DI CARICARE QUESTO DOCUMENTO &#200; NECESSARIO COMPILARE LA TABELLA RIEPILOGATIVA DELLE ATTIVIT&#192; SVOLTE.</div>
                                                </div>
                                                <%}%>            
                                            </div>
                                            <div class="col-md-6">   
                                                <%if (presenzaFieldB1) {%>
                                                <div class="form-group">
                                                    <label class="control-label uppercase"><i class="icon-dot-circle-o text-danger"></i> Documento di identit&#224;, in corso di validit&#224; 
                                                    </label>
                                                    <div class="row separator"></div>
                                                    <div class="fileinput fileinput-new" data-provides="fileinput">
                                                        <div class="input-group input-large">
                                                            <div class="form-control uneditable-input input-fixed input-medium" data-trigger="fileinput">
                                                                <i class="icon-file fileinput-exists"></i>&nbsp;
                                                                <span class="fileinput-filename"> </span>
                                                            </div>
                                                            <span class="input-group-addon btn default btn-file">
                                                                <span class="fileinput-new"> Select file </span>
                                                                <span class="fileinput-exists"> Change </span>
                                                                <input required type="file" name="di_<%=docente.getId()%>" id="di_<%=docente.getId()%>" class="upmc2"> </span>
                                                            <a href="javascript:;" class="input-group-addon btn red fileinput-exists" data-dismiss="fileinput"> Remove </a>
                                                        </div>
                                                    </div>

                                                </div>
                                                <%} else {%>
                                                <div class="form-group">
                                                    <label class="control-label uppercase"><i class="icon-dot-circle-o text-danger"></i> Documento di identit&#224;, in corso di validit&#224; 
                                                    </label>
                                                    <div class="alert alert-info" style="font-size: 14px;"><i class="icon-info-circle"></i> PRIMA DI CARICARE QUESTO DOCUMENTO &#200; NECESSARIO COMPILARE LA TABELLA RIEPILOGATIVA DELLE ATTIVIT&#192; SVOLTE.</div>
                                                </div>
                                                <%}%>
                                            </div>

                                        </div>

                                        <%if (presenzaFieldB1) {%>
                                        <div class="col-md-2 col-md-offset-5">
                                            <input type="hidden" name="username" value="<%=username%>"/>
                                            <input type="hidden" name="id" value="<%=docente.getId()%>"/>
                                            <button type="submit" class="btn btn-lg btn-success btn-block"><i class="icon-save"></i>
                                                Salva dati</button>
                                        </div>    

                                        <%}%>
                                    </form>
                                    <%}%>    
                                    <div class="form-group col-12">
                                        <hr>
                                    </div>
                            </blockquote>
                            <div class="row">
                                <div class="col-md-12">
                                    <hr>
                                </div>
                                <div class="col-md-12">
                                    <div class="col-md-2">
                                        <a class="btn btn-block btn-secondary" href="bando_index.jsp"><svg class="icon icon-white"><use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-left"></use></svg> Indietro</a>
                                    </div>                                                   
                                </div>                                                   
                            </div>       
                            <%}%>
                            <%} else if (allegato_A_B.equals("C2") && statoDomanda && !esisteAllegatoC2) {%>
                            <div class="portlet-title">
                                <table style="width: 100%;">
                                    <thead>
                                        <tr>
                                            <th colspan="2" style="text-align: center; background-color: silver;">
                                                <h4><i class="icon-pencil-square-o"></i> ALLEGATO 2 - DICHIARAZIONE SOSTITUTIVA &#34;TRACCIABILIT&#192; DEI FLUSSI FINANZIARI&#34;</h4>
                                            </th>
                                        </tr>
                                    </thead>
                                </table>
                            </div>
                            <br/>

                            <div class="portlet-body">
                                <form name="formregist" role="form" action="Operazioni?action=allegato_C2" method="post" 
                                      class="form-horizontal" id="formModelloC2" onsubmit="return controllac2();">
                                    <input type="hidden" name="username" value="<%=username%>"/>

                                    <div class="form-body">
                                        <h3 class="form-section">Dati Richiedente 
                                            <small>
                                                <i class="icon-info-circle popovers" data-trigger="hover" data-container="body" data-placement="bottom"
                                                   data-content="NELLA SEZIONE 'DATI RICHIEDENTE' VANNO INSERITI I DATI DEL FIRMATARIO DELLA DOMANDA DI ACCREDITAMENTO." 
                                                   data-original-title="INFO"></i>
                                            </small>
                                        </h3>

                                        <div class="row">
                                            <div class="col-md-12">
                                                <div class="col-md-3">
                                                    <div class="form-group">
                                                        <div class="col-md-12">
                                                            <span class="help-block">
                                                                Provincia di Nascita<span class="text-danger popovers" data-trigger="hover" 
                                                                                          data-container="body" data-placement="bottom"
                                                                                          data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                            </span>
                                                            <select id="provincia1" name="provincia1" class="form-control border select2" data-placeholder="..." required>
                                                                <option value="">...</option>
                                                                <%for (int p = 0; p < province.size(); p++) {%>
                                                                <option value="<%=StringEscapeUtils.escapeHtml4(province.get(p).getCodiceprovincia())%>"><%=StringEscapeUtils.escapeHtml4(province.get(p).getProvincia()).toUpperCase()%></option>
                                                                <%}%>
                                                            </select>


                                                        </div>
                                                    </div>
                                                </div>
                                                <div class="col-md-3">
                                                    <div class="form-group">
                                                        <div class="col-md-12">
                                                            <span class="help-block">
                                                                Indirizzo di Residenza<span class="text-danger popovers" data-trigger="hover" 
                                                                                            data-container="body" data-placement="bottom"
                                                                                            data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                            </span>
                                                            <input type="text" class="form-control uppercase" 
                                                                   name="indirizzo1" placeholder="..." 
                                                                   id="indirizzo1" maxlength="100" required />
                                                        </div>
                                                    </div>
                                                </div>
                                                <div class="col-md-3">
                                                    <div class="form-group">
                                                        <div class="col-md-12">
                                                            <span class="help-block">
                                                                CAP di Residenza<span class="text-danger popovers" data-trigger="hover" 
                                                                                      data-container="body" data-placement="bottom"
                                                                                      data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                            </span>
                                                            <input type="text" class="form-control uppercase" 
                                                                   name="cap1" placeholder="..." 
                                                                   id="cap1" maxlength="6" onchange="return fieldOnlyNumber(this.id);" required />
                                                        </div>
                                                    </div>
                                                </div>
                                                <div class="col-md-3">
                                                    <div class="form-group">
                                                        <div class="col-md-12">
                                                            <span class="help-block">
                                                                Citt&#224; di Residenza<span class="text-danger popovers" data-trigger="hover" 
                                                                                             data-container="body" data-placement="bottom"
                                                                                             data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                            </span>
                                                            <input type="text" class="form-control uppercase" 
                                                                   name="citta1" placeholder="..." 
                                                                   id="citta1" maxlength="100" required />
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="row"><hr></div>
                                        <h3 class="form-section">Dati Bancari</h3>
                                        <div class="row">
                                            <div class="col-md-12">
                                                <div class="col-md-3">
                                                    <div class="form-group">
                                                        <div class="col-md-12">
                                                            <span class="help-block">
                                                                Nome Banca<span class="text-danger popovers" data-trigger="hover" 
                                                                                data-container="body" data-placement="bottom"
                                                                                data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                            </span>
                                                            <input type="text" class="form-control uppercase" 
                                                                   name="nomebanca1" placeholder="..." 
                                                                   id="nomebanca1" maxlength="100" required />
                                                        </div>
                                                    </div>
                                                </div>
                                                <div class="col-md-3">
                                                    <div class="form-group">
                                                        <div class="col-md-12">
                                                            <span class="help-block">
                                                                Nome Agenzia<span class="text-danger popovers" data-trigger="hover" 
                                                                                  data-container="body" data-placement="bottom"
                                                                                  data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                            </span>
                                                            <input type="text" class="form-control uppercase" 
                                                                   name="nomeagenzia1" placeholder="..." 
                                                                   id="nomeagenzia1" maxlength="100" required />
                                                        </div>
                                                    </div>
                                                </div>
                                                <div class="col-md-3">
                                                    <div class="form-group">
                                                        <div class="col-md-12">
                                                            <span class="help-block">
                                                                Intestatario<span class="text-danger popovers" data-trigger="hover" 
                                                                                  data-container="body" data-placement="bottom"
                                                                                  data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                            </span>
                                                            <input type="text" 
                                                                   class="form-control uppercase" 
                                                                   name="intest1" placeholder="..." 
                                                                   id="intest1" maxlength="100" required />
                                                        </div>
                                                    </div>
                                                </div>
                                                <div class="col-md-3">
                                                    <div class="form-group">
                                                        <div class="col-md-12">
                                                            <span class="help-block">
                                                                IBAN<span class="text-danger popovers" data-trigger="hover" 
                                                                          data-container="body" data-placement="bottom"
                                                                          data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                            </span>
                                                            <div class="input-icon right">
                                                                <i id="check_iban1" class="fa"></i>
                                                                <input type="text" class="form-control" 
                                                                       name="iban1" placeholder="..." 
                                                                       id="iban1"
                                                                       maxlength="30" required />
                                                            </div>

                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-12">
                                                <div class="col-md-6">
                                                    <div class="form-group">
                                                        <div class="col-md-12">
                                                            <span class="help-block">
                                                                Unico soggetto titolato ad operare sul conto:<span class="text-danger popovers" data-trigger="hover" 
                                                                                                                   data-container="body" data-placement="bottom"
                                                                                                                   data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                            </span>
                                                            <select id="unico1" name="unico1" class="form-control border select2" data-placeholder="..." required>
                                                                <option value="">...</option>
                                                                <option value="SI">SI</option>
                                                                <option value="NO">NO</option>
                                                            </select>

                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>

                                        <div id="delegatosino" style="display:none;">
                                            <h4 class="form-section">Soggetto Delegato 1</h4>
                                            <div class="row" id="delegatouno">
                                                <div class="col-md-12">
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Nome<span class="text-danger popovers" data-trigger="hover" 
                                                                              data-container="body" data-placement="bottom"
                                                                              data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input type="text" class="form-control uppercase" 
                                                                       name="nomesogg1" placeholder="..." 
                                                                       id="nomesogg1" maxlength="100" />
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Cognome<span class="text-danger popovers" data-trigger="hover" 
                                                                                 data-container="body" data-placement="bottom"
                                                                                 data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input type="text" class="form-control uppercase" 
                                                                       name="cognomesogg1" placeholder="..." 
                                                                       id="cognomesogg1" maxlength="100" />
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Codice Fiscale<span class="text-danger popovers" data-trigger="hover" 
                                                                                        data-container="body" data-placement="bottom"
                                                                                        data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input type="text" class="form-control uppercase" 
                                                                       name="cfsogg1" placeholder="..." 
                                                                       id="cfsogg1" maxlength="100" />
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Comune di Nascita <span class="text-danger popovers" data-trigger="hover" 
                                                                                            data-container="body" data-placement="bottom"
                                                                                            data-content="CAMPO OBBLIGATORIO"> &#42;</span><small>(per stranieri indicare la NAZIONE)</small>
                                                                </span>
                                                                <input type="hidden" id="comunecfsogg1" name="comunecfsogg1" />
                                                                <select id="comunesogg1" name="comunesogg1" class="form-control border select2" data-placeholder="..." style="width:100%"></select>

                                                            </div>
                                                        </div>
                                                    </div>

                                                </div>
                                                <div class="col-md-12">
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Data di Nascita<span class="text-danger popovers" data-trigger="hover" 
                                                                                         data-container="body" data-placement="bottom"
                                                                                         data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input class="form-control form-control-inline date-picker_rtop" 
                                                                       size="16" type="text" id="datanascitasogg1" name="datanascitasogg1" maxlength="10"/>
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Sesso<span class="text-danger popovers" data-trigger="hover" 
                                                                               data-container="body" data-placement="bottom"
                                                                               data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <select id="sessosogg1" name="sessosogg1" class="form-control border select2" 
                                                                        data-placeholder="..." style="width:100%">
                                                                    <option value="">...</option>
                                                                    <option value="M">MASCHILE</option>
                                                                    <option value="F">FEMMINILE</option>
                                                                </select>

                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Indirizzo di residenza<span class="text-danger popovers" data-trigger="hover" 
                                                                                                data-container="body" data-placement="bottom"
                                                                                                data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input type="text" class="form-control uppercase" 
                                                                       name="indirizzosogg1" placeholder="..." 
                                                                       id="indirizzosogg1" maxlength="100" />
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Citt&#224; di Residenza<span class="text-danger popovers" data-trigger="hover" 
                                                                                                 data-container="body" data-placement="bottom"
                                                                                                 data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input type="text" class="form-control uppercase" 
                                                                       name="cittasogg1" placeholder="..." 
                                                                       id="cittasogg1" maxlength="100" />
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                            <h4 class="form-section">Soggetto Delegato 2</h4>
                                            <div class="row">
                                                <div class="col-md-12">
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Nome<span class="text-danger popovers" data-trigger="hover" 
                                                                              data-container="body" data-placement="bottom"
                                                                              data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input type="text" class="form-control uppercase" 
                                                                       name="nomesogg2" placeholder="..." 
                                                                       id="nomesogg2" maxlength="100" />
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Cognome<span class="text-danger popovers" data-trigger="hover" 
                                                                                 data-container="body" data-placement="bottom"
                                                                                 data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input type="text" class="form-control uppercase" 
                                                                       name="cognomesogg2" placeholder="..." 
                                                                       id="cognomesogg2" maxlength="100" />
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Codice Fiscale<span class="text-danger popovers" data-trigger="hover" 
                                                                                        data-container="body" data-placement="bottom"
                                                                                        data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input type="text" class="form-control uppercase" 
                                                                       name="cfsogg2" placeholder="..." 
                                                                       id="cfsogg2" maxlength="100" />
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Comune di Nascita <span class="text-danger popovers" data-trigger="hover" 
                                                                                            data-container="body" data-placement="bottom"
                                                                                            data-content="CAMPO OBBLIGATORIO"> &#42;</span><small>(per stranieri indicare la NAZIONE)</small>
                                                                </span>
                                                                <input type="hidden" id="comunecfsogg2" name="comunecfsogg2" />
                                                                <select id="comunesogg2" name="comunesogg2" class="form-control border select2" data-placeholder="..." style="width:100%"></select>

                                                            </div>
                                                        </div>
                                                    </div>

                                                </div>
                                                <div class="col-md-12">
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Data di Nascita<span class="text-danger popovers" data-trigger="hover" 
                                                                                         data-container="body" data-placement="bottom"
                                                                                         data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input class="form-control form-control-inline date-picker_rtop" 
                                                                       size="16" type="text" id="datanascitasogg2" name="datanascitasogg2" maxlength="10"/>
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Sesso<span class="text-danger popovers" data-trigger="hover" 
                                                                               data-container="body" data-placement="bottom"
                                                                               data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <select id="sessosogg2" name="sessosogg2" class="form-control border select2" 
                                                                        data-placeholder="..." style="width:100%">
                                                                    <option value="">...</option>
                                                                    <option value="M">MASCHILE</option>
                                                                    <option value="F">FEMMINILE</option>
                                                                </select>
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Indirizzo di residenza<span class="text-danger popovers" data-trigger="hover" 
                                                                                                data-container="body" data-placement="bottom"
                                                                                                data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input type="text" class="form-control uppercase" 
                                                                       name="indirizzosogg2" placeholder="..." 
                                                                       id="indirizzosogg2" maxlength="100" />
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="col-md-3">
                                                        <div class="form-group">
                                                            <div class="col-md-12">
                                                                <span class="help-block">
                                                                    Citt&#224; di Residenza<span class="text-danger popovers" data-trigger="hover" 
                                                                                                 data-container="body" data-placement="bottom"
                                                                                                 data-content="CAMPO OBBLIGATORIO"> &#42;</span>
                                                                </span>
                                                                <input type="text" class="form-control uppercase" 
                                                                       name="cittasogg2" placeholder="..." 
                                                                       id="cittasogg2" maxlength="100" />
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="row"><hr></div>
                                        <div class="col-md-2 col-md-offset-5">
                                            <button type="submit" class="btn btn-lg btn-success btn-block"><i class="icon-save"></i>
                                                Salva dati</button></center>   
                                        </div> 
                                    </div> 
                                </form>                          
                            </div> 
                        </div>
                        <div class="row">
                            <div class="col-md-12">
                                <hr>
                            </div>
                            <div class="col-md-12">
                                <div class="col-md-2">
                                    <a class="btn btn-block btn-secondary" href="bando_index.jsp"><svg class="icon icon-white"><use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-left"></use></svg> Indietro</a>
                                </div>                                                   
                            </div>                                                   
                        </div>
                    </div>

                    <%} else {%>
                    <script>
                        location.href = "bando_index.jsp";
                    </script>
                    <%}%>
                </div>  
            </div>
        </div>
        <br>
        <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>

        <!-- END CONTENT -->
        <!-- BEGIN QUICK SIDEBAR -->
        <!-- END QUICK SIDEBAR -->
        <!-- END CONTAINER -->
        <!-- BEGIN FOOTER -->

        <!-- custom js -->
        <input type="hidden" id="totaledocenti" name="totaledocenti" value="<%=totaledocenti%>">

        <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"></script>
        <script src='assets/soop/js/utility.js'></script>
        <script src="Bootstrap2024/assets/js/dataTables.js" type="text/javascript"></script>
        <script src="Bootstrap2024/assets/js/dataTables.bootstrap5.js" type="text/javascript"></script>
        <script src="Bootstrap2024/assets/js/select2.min.js"></script>
        <!-- END CORE PLUGINS -->
        <!-- BEGIN PAGE LEVEL PLUGINS -->
        <!-- END PAGE LEVEL PLUGINS -->
        <!-- BEGIN THEME GLOBAL SCRIPTS -->
        <!-- END THEME GLOBAL SCRIPTS -->
        <!-- BEGIN PAGE LEVEL SCRIPTS -->
        <script src="assets/pages/scripts/components-bootstrap-select.min.js" type="text/javascript"></script>
        <script src="assets/pages/scripts/components-date-time-pickers.min.js" type="text/javascript"></script>
        <script src="assets/soop/js/form-input-mask.min.js" type="text/javascript"></script>
        <!-- END PAGE LEVEL SCRIPTS -->
        <!-- BEGIN THEME LAYOUT SCRIPTS -->
        <script src="assets/layouts/global/scripts/quick-sidebar.min.js" type="text/javascript"></script>
        <script type="text/javascript" src="assets/soop/js/moment-with-locales.min.js"></script>
        <script type="text/javascript" src="assets/soop/js/daterangepicker.min.js"></script>
        <script src="assets/soop/js/jscontrolli.js"></script>
        <script src="assets/pages/scripts/custom/bando_onlinecomp2.js"></script>

    </body>
</html>
<%}%>