<%@page import="rc.soop.entity.UserBando"%>
<%@page import="rc.soop.entity.UserValoriReg"%>
<%@page import="rc.soop.util.JpaEM"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Date"%>

<%
    UserBando user = (UserBando) session.getAttribute("userSPID");

    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<UserValoriReg> valori = connessioneDB.em.createQuery(
            "SELECT v FROM UserValoriReg v WHERE v.username = :username AND v.codbando = :codbando", UserValoriReg.class)
            .setParameter("username", user.getCf())
            .setParameter("codbando", user.getCodiceBando())
            .getResultList();

    java.util.Map<String, String> userValoriMap = new java.util.HashMap<>();
    for (UserValoriReg v : valori) {
        userValoriMap.put(v.getCampo(), v.getValore());
    }
%>

<!DOCTYPE html>
<html lang="it">
    <head>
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
    <body class="login">

        <%@include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp" %>

        <div class="container mt-5">
            <div class="row justify-content-center">
                <div class="col-md-6">
                    <div class="card shadow-sm">
                        <div class="card-header bg-primary text-white text-center">
                            <h4>Completa il tuo profilo SPID</h4>
                        </div>
                        <div class="card-body p-4">
                            <p class="text-muted text-center">
                                Abbiamo recuperato alcuni dati dal tuo accesso SPID.  
                                Completa i campi mancanti per continuare.
                            </p>

                            <form action="completaProfilo" method="post" class="form">

                                <!-- Codice Fiscale -->
                                <div class="mb-3">
                                    <label for="cf" class="form-label">Codice Fiscale</label>
                                    <input type="text" class="form-control" id="cf" name="cf"
                                           value="<%= user.getCf()%>" readonly>
                                </div>

                                <!-- Nome -->
                                <% if (user.getNome() == null || user.getNome().isEmpty()) {%>
                                <div class="mb-3">
                                    <label for="nome" class="form-label">Nome</label>
                                    <input type="text" class="form-control" id="nome" name="nome"
                                           value="<%= userValoriMap.getOrDefault("given_name", "")%>">
                                </div>
                                <% } %>

                                <!-- Cognome -->
                                <% if (user.getCognome() == null || user.getCognome().isEmpty()) {%>
                                <div class="mb-3">
                                    <label for="cognome" class="form-label">Cognome</label>
                                    <input type="text" class="form-control" id="cognome" name="cognome"
                                           value="<%= userValoriMap.getOrDefault("family_name", "")%>">
                                </div>
                                <% } %>

                                <!-- Email -->
                                <% if (user.getMail() == null || user.getMail().isEmpty()) {%>
                                <div class="mb-3">
                                    <label for="mail" class="form-label">Email</label>
                                    <input type="email" class="form-control" id="mail" name="mail"
                                           value="<%= userValoriMap.getOrDefault("email", "")%>">
                                </div>
                                <% } %>

                                <!-- Cellulare -->
                                <% if (user.getCell() == null || user.getCell().isEmpty()) {%>
                                <div class="mb-3">
                                    <label for="cell" class="form-label">Cellulare</label>
                                    <input type="text" class="form-control" id="cell" name="cell"
                                           value="<%= userValoriMap.getOrDefault("phone_number", "")%>">
                                </div>
                                <% } %>

                                <!-- Data di nascita -->
                                <% if (user.getDataNascita() == null || user.getDataNascita().isEmpty()) {%>
                                <div class="mb-3">
                                    <label for="birthdate" class="form-label">Data di nascita</label>
                                    <input type="date" class="form-control" id="birthdate" name="birthdate"
                                           value="<%= userValoriMap.getOrDefault("birthdate", "")%>">
                                </div>
                                <% } %>

                                <!-- Luogo di nascita -->
                                <% if (user.getLuogoNascita() == null || user.getLuogoNascita().isEmpty()) {%>
                                <div class="mb-3">
                                    <label for="placeOfBirth" class="form-label">Luogo di nascita</label>
                                    <input type="text" class="form-control" id="placeOfBirth" name="placeOfBirth"
                                           value="<%= userValoriMap.getOrDefault("place_of_birth", "")%>">
                                </div>
                                <% }%>

                                <!-- Bottone Salva -->
                                <div class="d-grid mt-4">
                                    <button type="submit" class="btn btn-primary">
                                        Salva e continua
                                    </button>
                                </div>
                            </form>

                        </div>
                    </div>

                    <!-- Footer stile home/login -->
                    <div class="mt-3 text-center text-dark">
                        <div class="d-flex justify-content-center align-items-center flex-wrap">
                            <div class="me-3">
                                <strong>
                                    <a class="uppercase" href="faq_public.jsp" style="text-decoration: none;">
                                        <i class="fa fa-question-circle-o"></i> FAQ
                                    </a>
                                </strong>
                            </div>
                            <div class="ms-3">
                                <strong>
                                    <a class="uppercase" href="Download?action=guida" target="_blank" style="text-decoration: none;">
                                        <i class="fa fa-file-pdf-o"></i> Guida
                                    </a>
                                </strong>
                            </div>
                        </div>
                    </div>

                </div>
            </div>
        </div>

        <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>

        <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"></script>
        <script src="assets/soop/js/utility.js" ></script>
        <script src="assets/global/scripts/plugins.bundle.js"></script>

    </body>
</html>
