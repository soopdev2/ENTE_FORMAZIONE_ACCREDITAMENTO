<%--
    Document : bando_index2
    Created on : 28-lug-2017, 15.43.51
    Author     : rcosco
--%>

<%@page import="rc.soop.entity.Items"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="rc.soop.entity.Reportistica"%>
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
<html lang="it">
    <head>
        <meta charset="utf-8" />
        <title><%=Constant.nomevisual%></title>
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta content="width=device-width, initial-scale=1" name="viewport" />
        <meta content="" name="description" />
        <meta content="" name="author" />

        <!-- BOOTSTRAP ITALIA E FONT TITILLIUM WEB -->
        <link rel="stylesheet" href="Bootstrap2024/assets/css/bootstrap-italia.min.css"/>
        <link rel="stylesheet" href="Bootstrap2024/assets/css/global.css"/>
        <link href='https://fonts.googleapis.com/css?family=Titillium+Web' rel='stylesheet'>

    </head>

    <body class="d-flex flex-column min-vh-100">
        <%@ include file="Bootstrap2024/index/menu/head_admin.jsp"%>
        <%@ include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp"%>

        <nav class="navbar navbar-expand-lg has-megamenu" aria-label="Menu principale">
            <button type="button" aria-label="Mostra o nascondi il menu" class="custom-navbar-toggler" aria-controls="navbar-E" aria-expanded="false" data-bs-toggle="navbarcollapsible" data-bs-target="#navbar-E">
                <span>
                    <svg class="icon icon-white" aria-hidden="true"><use href="Bootstrap2024/assets/svg/sprites.svg#it-burger"></use></svg>
                </span>
            </button>
            <div class="navbar-collapsable" id="navbar-E">
                <div class="overlay fade"></div>
                <div class="close-div">
                    <button type="button" aria-label="Chiudi il menu" class="btn close-menu">
                        <span><svg class="icon icon-danger" aria-hidden="true"><use href="Bootstrap2024/assets/svg/sprites.svg#it-close-big"></use></svg></span>
                    </button>
                </div>
                <div class="menu-wrapper justify-content-lg-between">
                    <ul class="navbar-nav">
                        <li class="nav-item">
                            <a class="nav-link active" href="bando_repag.jsp"><span>HOME</span></a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="bando_visdoc.jsp"><span>CONSULTAZIONE</span></a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="faq_1.jsp"><span>FAQ</span></a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>

        <main class="container py-5 flex-grow-1">
    <!-- Intestazione principale -->
    <div class="row mb-4">
        <div class="col-12">
            <h2 class="text-uppercase font-weight-bold mb-1">Home</h2>
            <p class="text-muted">Panoramica dei report e delle statistiche di sistema</p>
        </div>
    </div>

    <!-- Sezione Report e Statistiche -->
    <div class="row g-4 justify-content-center">
        <div class="col-12">
            <div class="card border-0 shadow-sm rounded-4 h-100 overflow-hidden">
                <div class="card-body p-4 p-lg-5">
                    
                    <div class="d-flex align-items-center justify-content-between mb-4">
                        <h3 class="h5 text-uppercase fw-bold m-0">
                            <svg class="icon icon-primary me-2" aria-hidden="true">
                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-chart-line"></use>
                            </svg>
                            Report e statistiche
                        </h3>
                    </div>
                    
                    <hr class="mt-0 mb-4 opacity-10">

                    <div class="row g-4 justify-content-start">
                        <%
                            String bandorif = Utility.checkAttribute(session, "bandorif");
                            ArrayList<Reportistica> lr = ActionB.getListReports(bandorif);

                            if (lr != null && lr.size() > 0) {
                                for (int i = 0; i < lr.size(); i++) {
                                    Reportistica re = lr.get(i);
                                    // Adattiamo le colonne in modo fluido
                                    String colClass = re.getTipo().equals("0") ? "col-md-6 col-lg-4" : "col-md-6 col-lg-6";
                                    String link = re.getLink() == null ? null : StringEscapeUtils.escapeHtml4(re.getLink());
                                    String icona = re.getIcona() == null || re.getIcona().trim().isEmpty()
                                        ? "it-chart-line" : StringEscapeUtils.escapeHtml4(re.getIcona());
                                    String colore = re.getColor() == null || re.getColor().trim().isEmpty()
                                        ? "bg-primary" : StringEscapeUtils.escapeHtml4(re.getColor());
                        %>
                        <div class="<%= colClass %>">
                            <div class="card report-card border border-light shadow-sm rounded-3 h-100 transition-hover position-relative bg-light bg-opacity-10">
                                <div class="card-body d-flex align-items-start p-4">
                                    
                                    <!-- Icona stilizzata -->
                                    <div class="report-icon icon-circle text-white <%= colore %> d-flex align-items-center justify-content-center rounded-circle flex-shrink-0 me-3 shadow-sm" style="width: 50px; height: 50px; min-width: 50px;">
                                        <svg class="icon icon-white" width="24" height="24" aria-hidden="true">
                                            <use href="Bootstrap2024/assets/svg/sprites.svg#<%= icona %>"></use>
                                        </svg>
                                    </div>
                                    
                                    <!-- Testi e Valore -->
                                    <div class="flex-grow-1 overflow-hidden">
                                        <p class="report-label text-muted small text-uppercase fw-semibold mb-1 text-truncate">
                                            <%= StringEscapeUtils.escapeHtml4(re.getDescrizione()) %>
                                        </p>
                                        <h4 class="report-value mb-0 fw-bold fs-4 text-dark">
                                            <% if (link != null) { %>
                                            <a href="<%= link %>" class="stretched-link text-decoration-none text-dark hover-primary">
                                                <%= StringEscapeUtils.escapeHtml4(re.getValore()) %>
                                            </a>
                                            <% } else { %>
                                                <%= StringEscapeUtils.escapeHtml4(re.getValore()) %>
                                            <% } %>
                                        </h4>
                                    </div>

                                </div>
                            </div>
                        </div>
                        <%
                                }
                            }
                        %>
                    </div>

                </div>
            </div>
        </div>
    </div>

    <!-- Sezione Download Excel -->
    <%
        String[] excelreport = ActionB.excelreport();
        if (excelreport != null) {
            String mime = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            String dt = Utility.formatStringtoStringDate(excelreport[0], Constant.timestampITA, Constant.timestamp, false);
            String name = "Report_Excel_" + dt + ".xlsx";
    %>
    <div class="row g-4 justify-content-center mt-4">
        <div class="col-md-8 col-lg-6">
            <div class="card report-card-excel border-0 shadow-sm rounded-4 h-100 bg-success bg-opacity-10 border-start border-success border-4">
                <div class="card-body d-flex align-items-center p-4">
                    
                    <div class="report-icon icon-circle bg-success text-white d-flex align-items-center justify-content-center rounded-circle flex-shrink-0 me-3 shadow-sm" style="width: 50px; height: 50px; min-width: 50px;">
                        <svg class="icon icon-white" width="24" height="24" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-file-sheet"></use>
                        </svg>
                    </div>
                    
                    <div class="flex-grow-1">
                        <h4 class="report-value mb-1 fs-5 fw-bold">
                            <a href="data:<%= mime %>;base64,<%= Utility.sanitizeInput(excelreport[1]) %>" download="<%= Utility.sanitizeInput(name) %>" class="stretched-link text-decoration-none text-success">
                                Scarica report Excel
                            </a>
                        </h4>
                        <p class="report-label mb-0 text-muted small">
                            Ultimo aggiornamento: <span class="fw-semibold"><%= Utility.sanitizeInput(excelreport[0]) %></span>
                        </p>
                    </div>

                </div>
            </div>
        </div>
    </div>
    <%
        }
    %>

</main>

        <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>

        <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js" type="text/javascript"></script>

    </body>
</html>
<%}%>