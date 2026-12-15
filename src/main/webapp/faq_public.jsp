<%@ page language="java" pageEncoding="UTF-8" session="false"%>
<%@page import="rc.soop.entity.Faq"%>
<%@page import="java.util.List"%>
<%@page import="rc.soop.action.ActionB"%>
<%@page import="rc.soop.action.Constant"%>
<%@page import="org.apache.commons.text.StringEscapeUtils"%>

<!DOCTYPE html>
<html lang="it" class="h-100">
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

    <body class="page-full-width page-header-fixed page-content-white">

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
                            <a class="nav-link  " href="home.jsp"><span>LOGIN</span></a>
                        </li>
                        <li class="nav-item active">
                            <a class="nav-link active  " href="faq_public.jsp"><span>FAQ</span></a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>

        <main class="container my-5">
            <div class="row g-5">
                <div class="col-12 text-center">
                    <h1 class="h2 text-primary">
                        <span class="fw-bold">UN PASSO IN PIÙ</span><br>
                        <span class="fs-4">FAQ</span>
                    </h1>
                    <hr class="w-50 mx-auto mt-4">
                </div>
            </div>

            <%-- Placeholder for dynamic content retrieval --%>
            <%
                List<Faq> al = ActionB.elencoFAQ("2");
            %>

            <div class="row g-5 justify-content-center">
                <div class="col-lg-8">
                    <div class="card shadow-sm">
                        <div class="card-body p-4">
                            <div class="search-bar bordered mb-4" data-bs-theme="light">
                                <div class="input-group">
                                    <label for="filter" class="visually-hidden">Cerca FAQ</label>
                                    <input type="search" class="form-control" placeholder="Cerca FAQ..." id="filter" aria-describedby="filter-help-block" />
                                    <span class="input-group-text">
                                        <svg class="icon"><use href="Bootstrap2024/assets/svg/sprites.svg#it-search"></use></svg>
                                    </span>
                                </div>
                                <small id="filter-help-block" class="form-text text-muted">Inserisci una parola chiave per trovare risposte rapidamente.</small>
                            </div>

                            <% if (al.size() > 0) { %>
                            <div class="accordion accordion-borderless" id="faqAccordion">
                                <% for (int x = 0; x < al.size(); x++) {
                                        Faq f1 = al.get(x);
                                        String domandavis = (f1.getDomanda_mod() != null && !f1.getDomanda_mod().trim().isEmpty()) ? f1.getDomanda_mod() : f1.getDomanda();
                                %>
                                <div class="accordion-item">
                                    <h2 class="accordion-header" id="heading_<%=x%>">
                                        <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse" data-bs-target="#collapse_<%=x%>" aria-expanded="false" aria-controls="collapse_<%=x%>">
                                            <span class="fw-bold"><%= StringEscapeUtils.escapeHtml4(domandavis)%></span>
                                            <small class="text-muted ms-2">(<%= StringEscapeUtils.escapeHtml4(f1.getDate_ask())%>)</small>
                                        </button>
                                    </h2>
                                    <div id="collapse_<%=x%>" class="accordion-collapse collapse" aria-labelledby="heading_<%=x%>" data-bs-parent="#faqAccordion">
                                        <div class="accordion-body">
                                            <%= StringEscapeUtils.escapeHtml4(f1.getRisposta())%>
                                        </div>
                                    </div>
                                </div>
                                <% } %>
                            </div>
                            <% } else { %>
                            <div class="alert alert-info d-flex align-items-center justify-content-center text-center py-4" role="alert">
                                <svg class="icon icon-lg me-3"><use href="Bootstrap2024/assets/svg/sprites.svg#it-info-circle"></use></svg>
                                <div>
                                    <h3 class="h6 mb-0 fw-bold">NON È PRESENTE ALCUNA FAQ.</h3>
                                    <p class="mb-0">Torna più tardi per consultare le domande più frequenti.</p>
                                </div>
                            </div>
                            <% }%>
                        </div>
                    </div>
                </div>
            </div>
        </main>

        <div class="container-fluid fixed-bottom">
            <div class="row">
                <div class="col-12 p-3 text-center">
                    <a href="home.jsp" class="btn btn-primary">
                        <svg class="icon icon-white"><use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-left"></use></svg>
                        Homepage
                    </a>
                </div>
            </div>
        </div>

        <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>

        <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"></script>
        <script src="assets/soop/js/utility.js" ></script>
        <script src="assets/pages/scripts/custom/faq_public.js" type="text/javascript"></script>

    </body>
</html>