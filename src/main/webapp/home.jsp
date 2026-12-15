<%@page import="rc.soop.action.ActionB"%>
<%@page import="rc.soop.action.Label"%>
<%@page import="rc.soop.action.Constant"%>
<%@page import="org.apache.commons.text.StringEscapeUtils"%>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="utf-8" />
    <title><%= Constant.nomevisual %></title>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta name="description" content="Accesso all'area riservata - Ente Formazione">
    <meta name="author" content="">

    <!-- Bootstrap Italia -->
    <link rel="stylesheet" href="Bootstrap2024/assets/css/bootstrap-italia.min.css">
    <link rel="stylesheet" href="Bootstrap2024/assets/css/global.css">
    <link rel="stylesheet" href="Bootstrap2024/assets/css/ita.min.css">
    <link href="https://fonts.googleapis.com/css?family=Titillium+Web" rel="stylesheet">

    <!-- jQuery -->
    <script src="assets/bootstrap/soop/js/jquery-3.7.1.js"
            type="text/javascript"></script>

    <style>
        /* Sfondo pagina */
        body.login {
            min-height: 100vh;
            background-image: url("assets/pages/img/bg-3.jpg");
            background-position: center;
            background-size: cover;
            background-repeat: no-repeat;
            background-attachment: fixed;
        }

        /* Contenitore principale */
        .login-page {
            min-height: calc(100vh - 120px);
            padding-top: 1.5rem;
            padding-bottom: 1.5rem;
        }

        /* Card SPID e CIE */
        .spid-login-container {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: .75rem;
            align-items: start;
            overflow: visible !important;
            margin-top: 1rem;
        }

        .spid-login-container > .ita {
            position: relative;
            width: 100%;
            min-width: 0;
            margin: 0;
        }

        .spid-login-container .ita-button {
            box-sizing: border-box;
            width: 100%;
            min-height: 54px;
            border-radius: 8px;
        }

        .spid-login-container .ita-menu {
            box-sizing: border-box;
            top: 100%;
            left: 0;
            width: 100%;
            max-width: 100%;
            max-height: 60vh;
            overflow-y: auto;
            z-index: 1055;
        }

        /* Video */
        .login-video {
            overflow: hidden;
            border-radius: .5rem;
        }

        .login-video iframe {
            display: block;
            width: 100%;
            aspect-ratio: 16 / 9;
            border: 0;
        }

        /* Evita il taglio della tendina SPID */
        main,
        .container,
        .row {
            overflow: visible;
        }

        /* Responsive */
        @media (max-width: 575.98px) {
            .login-page {
                padding: 1rem .5rem;
            }

            .spid-login-container {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>

<body class="login" onload="sel();">

    <%@include file="Bootstrap2024/index/login/menu_login.jsp" %>
    <%@include file="Bootstrap2024/index/login/Header_login.jsp" %>

    <!-- =====================================================
         MODALE: RESET PASSWORD RIUSCITO
         ===================================================== -->
    <div class="modal fade" id="okmodal" tabindex="-1"
         aria-labelledby="okmodalLabel" aria-hidden="true">

        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">

                <div class="modal-header bg-success text-white">
                    <h5 class="modal-title text-white" id="okmodalLabel">
                        RESET PASSWORD
                    </h5>

                    <button class="btn-close btn-close-white"
                            type="button"
                            data-bs-dismiss="modal"
                            aria-label="Chiudi finestra modale">
                    </button>
                </div>

                <div class="modal-body">
                    <div class="text-center">

                        <svg class="icon icon-sm icon-success" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-check"></use>
                        </svg>

                        <strong class="text-success">
                            RESET PASSWORD AVVENUTO CON SUCCESSO!
                        </strong>

                        <hr>

                        CONTROLLARE LA PROPRIA CASELLA EMAIL
                        (anche la cartella SPAM).

                    </div>
                </div>

                <div class="modal-footer">
                    <button class="btn btn-success"
                            type="button"
                            data-bs-dismiss="modal">
                        OK
                    </button>
                </div>

            </div>
        </div>
    </div>

    <!-- =====================================================
         MODALE: RESET PASSWORD NON RIUSCITO
         ===================================================== -->
    <div class="modal fade" id="komodal" tabindex="-1"
         aria-labelledby="komodalLabel" aria-hidden="true">

        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">

                <div class="modal-header bg-danger text-white">
                    <h5 class="modal-title text-white" id="komodalLabel">
                        RESET PASSWORD
                    </h5>

                    <button class="btn-close btn-close-white"
                            type="button"
                            data-bs-dismiss="modal"
                            aria-label="Chiudi finestra modale">
                    </button>
                </div>

                <div class="modal-body">
                    <div class="text-center">

                        <svg class="icon icon-sm icon-danger" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-close"></use>
                        </svg>

                        <strong class="text-danger">
                            NON È STATO POSSIBILE EFFETTUARE IL RESET PASSWORD.
                        </strong>

                        <hr>

                        RIPROVA PIÙ TARDI.

                    </div>
                </div>

                <div class="modal-footer">
                    <button class="btn btn-danger"
                            type="button"
                            data-bs-dismiss="modal">

                        <svg class="icon icon-sm icon-white" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-close-circle"></use>
                        </svg>

                        Chiudi
                    </button>
                </div>

            </div>
        </div>
    </div>

    <!-- =====================================================
         MODALE: RICHIESTA RESET PASSWORD
         ===================================================== -->
    <div class="modal fade" id="exampleModal" tabindex="-1"
         aria-labelledby="exampleModalLabel" aria-hidden="true">

        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">

                <div class="modal-header bg-primary text-white">
                    <h5 class="modal-title text-white" id="exampleModalLabel">
                        RESET PASSWORD
                    </h5>

                    <button class="btn-close btn-close-white"
                            type="button"
                            data-bs-dismiss="modal"
                            aria-label="Chiudi finestra modale">
                    </button>
                </div>

                <form action="LoginOperations?type=reset"
                      method="post"
                      onsubmit="return checkusr();">

                    <div class="modal-body">

                        <div class="mb-3">
                            <label for="usrreset" class="form-label">
                                Username
                            </label>

                            <input type="text"
                                   class="form-control"
                                   name="usrreset"
                                   id="usrreset"
                                   aria-describedby="usrresetHelp"
                                   placeholder="Inserisci il tuo username"
                                   autocomplete="off"
                                   required
                                   onkeyup="return clearalert();">

                            <div id="usrresetHelp" class="form-text">
                                Una nuova password sarà inviata all'indirizzo email
                                associato allo username inserito.
                            </div>
                        </div>

                        <!-- Alert reset: nessuna icona aggiunta manualmente -->
                        <div class="alert alert-warning"
                             role="alert"
                             id="alerterrreset1"
                             style="display:none;">

                            <strong>Attenzione!</strong>
                            Lo username inserito non è presente. Riprova.

                        </div>

                        <div class="alert alert-warning"
                             role="alert"
                             id="alerterrreset2"
                             style="display:none;">

                            <strong>Attenzione!</strong>
                            Non è stato possibile reimpostare la password. Riprova.

                        </div>

                    </div>

                    <div class="modal-footer">

                        <button class="btn btn-outline-danger"
                                type="button"
                                data-bs-dismiss="modal">
                            Annulla
                        </button>

                        <button type="submit" class="btn btn-outline-primary">

                            <svg class="icon icon-sm icon-primary" aria-hidden="true">
                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-key"></use>
                            </svg>

                            Invia nuova password

                        </button>

                    </div>

                </form>
            </div>
        </div>
    </div>

    <%
        boolean check = Constant.checkRegistrazione();
        boolean guidaok = ActionB.getPath("pdf.guida") != null;
        String linkManuale = ActionB.getPath("linkmanuale");
        String esito = request.getParameter("esito");
    %>

    <!-- =====================================================
         CONTENUTO PRINCIPALE
         ===================================================== -->
    <main class="login-page d-flex align-items-center">

        <div class="container">

            <div class="row justify-content-center">

                <div class="col-12 col-sm-11 col-md-9 col-lg-7 col-xl-6">

                    <section class="card shadow-sm rounded-3 border-0"
                             aria-label="Accesso area riservata">

                        <!-- TESTATA CARD -->
                        <div class="card-header bg-white border-0 text-center px-4 pt-4 pb-2">

                            <h1 class="h4 text-primary fw-bold mb-2">
                                ENTE FORMAZIONE
                            </h1>

                            <% if (Constant.test) { %>

                                <div class="my-2">
                                    <img src="assets/soop/img/beta.png"
                                         alt="Versione beta"
                                         height="55">
                                </div>

                            <% } %>

                            <p class="text-muted mb-0 mt-2">
                                Accedi alla tua area riservata
                            </p>

                        </div>

                        <!-- CORPO CARD -->
                        <div class="card-body px-4 py-3">

                            <!-- FORM LOGIN -->
                            <form class="login-form"
                                  action="LoginOperations?type=log"
                                  method="post"
                                  onsubmit="return ctrlForm();">

                                <div id="widget">

                                    <!-- ALERT VALIDAZIONE LOGIN -->
                                    <div class="alert alert-danger d-none"
                                         role="alert"
                                         id="loginRequiredAlert">

                                        Inserire Username, Codice fiscale e Password.

                                    </div>

                                    <!-- MESSAGGI RESTITUITI DAL SERVER -->
                                    <% if (esito != null) {

                                        if ("okr1".equals(esito)) {

                                            if (check) { %>

                                                <div class="alert alert-success" role="alert">

                                                    <strong>
                                                        Nuovo candidato accreditato con successo!
                                                    </strong>

                                                    <br>

                                                    Ti abbiamo inviato una mail con le credenziali
                                                    di accesso (controlla anche nello spam).

                                                    <br>

                                                    Ti abbiamo anche inviato un SMS con la password
                                                    temporanea da inserire al primo accesso.

                                                    <br>

                                                    Tale password deve essere utilizzata entro 12 ore.

                                                </div>

                                            <% } else { %>

                                                <div class="alert alert-success" role="alert">

                                                    <strong>
                                                        Nuovo candidato accreditato con successo!
                                                    </strong>

                                                    <br>

                                                    Ti abbiamo inviato una mail con le istruzioni
                                                    da seguire quando l'accreditamento verrà attivato.

                                                </div>

                                            <% }

                                        } else if (!"okr2".equals(esito)) { %>

                                            <div class="alert alert-danger" role="alert">

                                                <strong>Errore!</strong>

                                                <%= Label.getMessageLogin(
                                                    StringEscapeUtils.escapeHtml4("IT"),
                                                    StringEscapeUtils.escapeHtml4(esito)
                                                ) %>

                                            </div>

                                        <% }

                                    } %>

                                    <!-- USERNAME -->
                                    <div class="mb-3">

                                        <label class="form-label" for="us1">
                                            Username
                                        </label>

                                        <input class="form-control"
                                               type="text"
                                               name="username"
                                               id="us1"
                                               autocomplete="username"
                                               required>

                                    </div>

                                    <!-- CODICE FISCALE -->
                                    <div class="mb-3">

                                        <label class="form-label" for="cf1">
                                            Codice fiscale
                                        </label>

                                        <input class="form-control text-uppercase"
                                               type="text"
                                               name="codice_fiscale"
                                               id="cf1"
                                               maxlength="16"
                                               autocomplete="off"
                                               required>

                                    </div>

                                    <!-- PASSWORD -->
                                    <div class="mb-3">

                                        <label class="form-label" for="password">
                                            Password
                                        </label>

                                        <div class="input-group" id="show_hide_password">

                                            <input class="form-control"
                                                   type="password"
                                                   id="password"
                                                   name="password"
                                                   autocomplete="current-password"
                                                   required>

                                        </div>

                                    </div>

                                    <!-- PULSANTI LOGIN -->
                                    <div class="d-flex justify-content-center align-items-center flex-wrap gap-3 mt-4">

                                        <% if (check) { %>

                                            <!-- PASSWORD DIMENTICATA -->
                                            <button type="button"
                                                    class="btn btn-outline-secondary"
                                                    title="Password dimenticata?"
                                                    data-bs-toggle="tooltip"
                                                    data-bs-placement="top"
                                                    data-bs-trigger="hover"
                                                    data-bs-title="Clicca per ricevere una nuova password di accesso."
                                                    onclick="openResetPasswordModal()">

                                                <svg class="icon icon-sm" aria-hidden="true">
                                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-key"></use>
                                                </svg>
                                                
                                                

                                                <span class="visually-hidden">
                                                    Password dimenticata?
                                                </span>

                                            </button>

                                            <!-- LOGIN -->
                                            <button type="submit"
                                                    class="btn btn-primary px-5">
                                                LOGIN
                                            </button>

                                        <% } else { %>

                                            <button type="button"
                                                    class="btn btn-danger text-uppercase"
                                                    data-bs-toggle="popover"
                                                    data-bs-placement="top"
                                                    data-bs-trigger="hover focus"
                                                    data-bs-html="true"
                                                    data-bs-title="ATTENZIONE!"
                                                    data-bs-content="L'accesso sarà attivo a partire dal <strong><%= Constant.datainizio %></strong>">

                                                LOGIN

                                            </button>

                                        <% } %>

                                    </div>

                                </div>

                            </form>

                            <hr class="my-4">

                            <!-- ACCREDITAMENTO AL BANDO -->
                            <div class="text-center">

                                <h2 class="h6 text-primary fw-bold mb-3">
                                    Non sei ancora registrato?
                                </h2>

                                <form id="link1"
                                      action="bando_reg.jsp"
                                      method="post">

                                    <input type="hidden"
                                           name="bando"
                                           value="<%= Constant.bando %>">

                                    <button type="submit"
                                            class="btn btn-outline-primary w-100">

                                        <svg class="icon icon-sm" aria-hidden="true">
                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-pencil"></use>
                                        </svg>

                                        ACCREDITATI AL BANDO

                                    </button>

                                </form>

                            </div>

                            <hr class="my-4">

                            <!-- ACCESSO CON IDENTITÀ DIGITALE -->
                            <div class="text-center">

                                <h2 class="h6 text-primary fw-bold mb-3">
                                    Oppure accedi con identità digitale
                                </h2>

                                <div class="spid-login-container">

                                    <!-- SPID -->
                                    <div class="ita ita-dropdown ita-extended">

                                        <button type="button" class="ita-button">

                                            <img src="Bootstrap2024/assets/svg/spid.svg"
                                                 alt="SPID">

                                            <span class="ita-content">
                                                Entra con SPID
                                            </span>

                                        </button>

                                        <div class="ita-menu"
                                             role="menu"
                                             data-spid-remote>
                                        </div>

                                    </div>

                                    <!-- CIE -->
                                    <div class="ita ita-extended">

                                        <a class="ita-button" href="AuthServlet">

                                            <img src="Bootstrap2024/assets/svg/cie.svg"
                                                 alt="CIE">

                                            <span class="ita-content">
                                                Entra con CIE
                                            </span>

                                        </a>

                                    </div>

                                </div>

                            </div>

                        </div>

                        <!-- FOOTER CARD -->
                        <div class="card-footer bg-light border-top px-4 py-3">

                            <div class="d-flex justify-content-center align-items-center flex-wrap gap-4">

                                <a class="text-primary fw-semibold text-decoration-none"
                                   href="faq_public.jsp">

                                    <svg class="icon icon-sm" aria-hidden="true">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-help-circle"></use>
                                    </svg>

                                    FAQ

                                </a>

                                <% if (guidaok) { %>

                                    <a class="text-primary fw-semibold text-decoration-none"
                                       href="Download?action=guida"
                                       target="_blank"
                                       rel="noopener">

                                        <svg class="icon icon-sm" aria-hidden="true">
                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-file-pdf"></use>
                                        </svg>

                                        Guida

                                    </a>

                                <% } %>

                            </div>

                        </div>

                        <!-- VIDEO MANUALE -->
                        <% if (linkManuale != null) { %>

                            <div class="card-body px-4 py-3">

                                <h2 class="h6 text-primary fw-bold text-center mb-3">
                                    Hai bisogno di aiuto?
                                </h2>

                                <div class="login-video">

                                    <iframe
                                        src="https://www.youtube.com/embed/8x-em_a9dGQ"
                                        title="Video guida"
                                        loading="lazy"
                                        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                        allowfullscreen>
                                    </iframe>

                                </div>

                            </div>

                        <% } %>

                    </section>

                </div>

            </div>

        </div>

    </main>

    <!-- FOOTER GENERALE -->
    <div class="it-footer">
        <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>
    </div>

    <!-- =====================================================
         JAVASCRIPT
         ===================================================== -->

    <!-- Bootstrap Italia -->
    <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"
            type="text/javascript"></script>

    <!-- Componente SPID -->
    <script src="Bootstrap2024/assets/js/ita.min.js"
            type="text/javascript"></script>

    <!-- Script applicativo -->
    <!--script src="assets/pages/scripts/custom/home.js"
            type="text/javascript"></script-->

    <script type="text/javascript">

        /*
         * Inizializzazione componente SPID.
         */
        if (typeof Ita === 'function') {

            new Ita();

        } else {

            console.error(
                'SPID: classe Ita non disponibile. Verificare il caricamento di Bootstrap2024/assets/js/ita.min.js'
            );

        }


        /*
         * Inizializzazione tooltip e popover Bootstrap 5.
         */
        document.addEventListener('DOMContentLoaded', function () {

            if (window.bootstrap) {

                document.querySelectorAll('[data-bs-toggle="tooltip"]')
                    .forEach(function (element) {

                        bootstrap.Tooltip.getOrCreateInstance(element);

                    });

                document.querySelectorAll('[data-bs-toggle="popover"]')
                    .forEach(function (element) {

                        bootstrap.Popover.getOrCreateInstance(element);

                    });

            }

        });


        /*
         * Apertura modale reset password.
         */
        function openResetPasswordModal() {

            var modalElement = document.getElementById('exampleModal');

            if (modalElement && window.bootstrap) {

                bootstrap.Modal.getOrCreateInstance(modalElement).show();

            }

        }


        /*
         * Adattamento altezza tendina SPID.
         */
        if (window.jQuery) {

            jQuery(function ($) {

                var padding = 12;

                var $ita = $('.spid-login-container .ita-dropdown');

                if (!$ita.length) {
                    return;
                }

                var $menu = $ita.find('.ita-menu');

                function fitSpidMenu() {

                    var element = $menu.get(0);

                    if (!element || element.offsetParent === null) {
                        return;
                    }

                    var rect = $ita.get(0).getBoundingClientRect();

                    var spaceBelow = window.innerHeight - rect.bottom - padding;

                    element.style.maxHeight = Math.max(spaceBelow, 120) + 'px';

                }

                $ita.on('focusin mouseenter', fitSpidMenu);

                $(window).on('resize scroll', fitSpidMenu);

            });

        } else {

            console.error(
                'jQuery non disponibile: impossibile adattare la tendina SPID.'
            );

        }


        /*
         * Validazione form login.
         * La validazione effettiva deve essere eseguita anche dal server.
         */
        function ctrlForm() {

            var username = document.getElementById('us1');

            var codiceFiscale = document.getElementById('cf1');

            var password = document.getElementById('password');

            var valid = username && username.value.trim() !== ''
                    && codiceFiscale && codiceFiscale.value.trim() !== ''
                    && password && password.value !== '';

            if (!valid) {

                var alertElement = document.getElementById('loginRequiredAlert');

                if (alertElement) {

                    alertElement.classList.remove('d-none');

                }

                return false;

            }

            if (typeof biAlert === 'function') {

                biAlert('info', 'Accesso in corso', 'Attendere...');

            }

            return true;

        }

    </script>

</body>
</html>