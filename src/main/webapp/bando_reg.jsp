<%@page import="java.util.List"%>
<%@page import="rc.soop.util.Utility"%>
<%@page import="rc.soop.entity.Items"%>
<%@page import="rc.soop.entity.Comuni_rc"%>
<%@page import="rc.soop.entity.Prov_rc"%>
<%@page import="rc.soop.action.Constant"%>
<%@page import="rc.soop.action.ActionB"%>
<%@page import="java.util.ArrayList"%>
<%@page import="rc.soop.entity.Registrazione"%>
<%@page import="org.apache.commons.text.StringEscapeUtils"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    String bando = request.getParameter("bando");

    if (bando == null || bando.trim().isEmpty() || bando.equalsIgnoreCase("null")) {
        bando = Constant.bando;
    }

    List<Registrazione> lijs = ActionB.listaCampiReg(bando, null);
%>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Accreditamento</title>

    <!-- Bootstrap Italia (framework) -->
    <link rel="stylesheet" href="Bootstrap2024/assets/css/bootstrap-italia.min.css">

    <!-- CSS custom consentito -->
    <link rel="stylesheet" href="Bootstrap2024/assets/css/global.css">

    <!-- Font del design system -->
    <link href="https://fonts.googleapis.com/css?family=Titillium+Web" rel="stylesheet">

    <!-- Select2 -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/css/select2.min.css">

    <!-- jQuery: deve essere caricato prima degli script che utilizzano $ -->
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>

    <!-- Select2 -->
    <script src="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/js/select2.min.js"></script>

    <!-- reCAPTCHA -->
    <script src="https://www.google.com/recaptcha/api.js?render=<%=ActionB.getPath("recaptchapublic")%>"></script>

    <script type="text/javascript">

        var RECAPTCHA_KEY = "<%=ActionB.getPath("recaptchapublic")%>";

        /*
         * Inizializzazione dei modal Bootstrap 5.
         * Non viene più utilizzata la vecchia sintassi jQuery:
         * $('#id').modal('show')
         */

        function mostraModal(id) {
            var modalElement = document.getElementById(id);

            if (modalElement && typeof bootstrap !== "undefined") {
                var modal = bootstrap.Modal.getOrCreateInstance(modalElement);
                modal.show();
            }
        }

        function chiudiModal(id) {
            var modalElement = document.getElementById(id);

            if (modalElement && typeof bootstrap !== "undefined") {
                var modal = bootstrap.Modal.getOrCreateInstance(modalElement);
                modal.hide();
            }
        }

        function fieldOnlyNumber(fieldid) {
            var element = document.getElementById(fieldid);

            if (element) {
                element.value = element.value.replace(/\D/g, '');
            }
        }

        function controllaReg() {

            var output = "0";
            var msg = "";

            try {

                /*
                 * Controllo privacy
                 */
                var priv = document.getElementById("privacy1");

                if (priv && !priv.checked) {

                    msg += "Il campo <span class=\"text-danger\">PRIVACY</span> è obbligatorio.<br>";

                    output = "1";
                }

                /*
                 * Gestione errori
                 */
                if (output !== "0") {

                    var valoretxt = document.getElementById("valoretxt");

                    if (valoretxt) {
                        valoretxt.innerHTML = msg;
                        mostraModal("static");
                    }

                    return false;
                }

                /*
                 * Tutti i controlli superati:
                 * visualizza il modal di conferma.
                 */
                mostraModal("confirm");

                return false;

            } catch (err) {

                console.error("Errore validazione:", err);

                return false;
            }
        }

        function dismiss(id) {
            chiudiModal(id);
            return false;
        }

        /*
         * Esegue il submit del form dopo aver ottenuto il token reCAPTCHA v3.
         */
        function submitfor() {

            var form = document.getElementById("formregist");

            if (!form) {
                return false;
            }

            var tokenField = document.getElementById("g-recaptcha-response");

            if (typeof grecaptcha === "undefined" || !RECAPTCHA_KEY) {
                form.submit();
                return false;
            }

            grecaptcha.ready(function () {

                grecaptcha.execute(RECAPTCHA_KEY, { action: "submit" })
                    .then(function (token) {

                        if (tokenField) {
                            tokenField.value = token;
                        }

                        form.submit();

                    })
                    .catch(function (err) {

                        console.error("Errore reCAPTCHA:", err);

                        form.submit();

                    });

            });

            return false;
        }

    </script>

</head>

<body class="d-flex flex-column min-vh-100">

    <%@include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp" %>

    <!-- MENU PRINCIPALE -->
    <nav class="navbar navbar-expand-lg has-megamenu"
         aria-label="Menu principale">

        <button type="button"
                aria-label="Mostra o nascondi il menu"
                class="custom-navbar-toggler"
                aria-controls="navbar-E"
                aria-expanded="false"
                data-bs-toggle="navbarcollapsible"
                data-bs-target="#navbar-E">

            <span>
                <svg class="icon icon-white" aria-hidden="true">
                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-burger"></use>
                </svg>
            </span>

        </button>

        <div class="navbar-collapsable" id="navbar-E">

            <div class="overlay fade"></div>

            <div class="close-div">
                <button type="button"
                        aria-label="Chiudi il menu"
                        class="btn close-menu">

                    <span>
                        <svg class="icon icon-danger" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-close-big"></use>
                        </svg>
                    </span>

                </button>
            </div>

            <div class="menu-wrapper justify-content-lg-between">

                <ul class="navbar-nav">

                    <li class="nav-item">
                        <a class="nav-link" href="home.jsp">
                            <span>LOGIN</span>
                        </a>
                    </li>

                    <li class="nav-item active">
                        <a class="nav-link active" href="bando_reg.jsp">
                            <span>ACCREDITAMENTO</span>
                        </a>
                    </li>

                </ul>

            </div>
        </div>
    </nav>

    <!-- MODAL ERRORI -->
    <div class="modal fade"
         id="static"
         tabindex="-1"
         aria-labelledby="modalTitle"
         aria-hidden="true">

        <div class="modal-dialog modal-lg">

            <div class="modal-content">

                <div class="modal-header">

                    <h4 class="modal-title text-danger text-uppercase"
                        id="modalTitle">

                        <strong>Errore</strong>

                    </h4>

                    <button type="button"
                            class="btn-close"
                            data-bs-dismiss="modal"
                            aria-label="Chiudi">
                    </button>

                </div>

                <div class="modal-body" id="valoretxt"></div>

                <div class="modal-footer">

                    <button type="button"
                            class="btn btn-danger text-uppercase"
                            data-bs-dismiss="modal"
                            id="btnmodal1">

                        Chiudi

                    </button>

                </div>

            </div>
        </div>
    </div>

    <!-- MODAL CONFERMA -->
    <div id="confirm"
         class="modal fade"
         tabindex="-1"
         data-bs-backdrop="static"
         data-bs-keyboard="false"
         aria-hidden="true">

        <div class="modal-dialog modal-lg">

            <div class="modal-content">

                <div class="modal-header">

                    <h4 class="modal-title text-uppercase">
                        Conferma registrazione
                    </h4>

                </div>

                <div class="modal-body">

                    <p class="mb-3 text-muted">
                        L'operazione non potrà più essere annullata e non sarà possibile modificare i dati inseriti in tale fase.
                    </p>

                    <p class="mb-0">
                        Sei sicuro di voler procedere con la registrazione?
                    </p>

                </div>

                <div class="modal-footer" id="groupbtn2">

                    <button type="button"
                            class="btn btn-primary text-uppercase"
                            id="btn-submit"
                            onclick="submitfor();">

                        SI

                    </button>

                    <button type="button"
                            class="btn btn-outline-secondary text-uppercase"
                            data-bs-dismiss="modal">

                        NO

                    </button>

                </div>

            </div>
        </div>
    </div>

    <!-- CONTENUTO PRINCIPALE -->
    <main class="container py-5 flex-grow-1">

                    <%
                        String descbandoB = ActionB.getHTMLBando(bando);
                        boolean attivo = ActionB.verificaBando(bando);

                        String es = request.getParameter("esito");

                        if (es != null) {

                            String msg = "";
                            String cl = "";
                            String icon = "";

                            if (es.equals("0")) {
                                cl = "success";
                                icon = "it-check-circle";
                                msg = "successo.";
                            }

                            if (
                                es.equals("KO1") ||
                                es.equals("KO2") ||
                                es.equals("KO7") ||
                                es.equals("KO9")
                            ) {
                                cl = "danger";
                                icon = "it-close-circle";
                                msg = "Si è verificato un errore durante l'inserimento dei dati, riprovare.";
                            }

                            if (es.equals("KO3") || es.equals("KO6")) {
                                cl = "danger";
                                icon = "it-close-circle";
                                msg = "Si è verificato un errore durante l'invio del codice OTP. Contattare il supporto tecnico.";
                            }

                            if (
                                es.equals("KO4") ||
                                es.equals("KO5") ||
                                es.equals("KO8")
                            ) {
                                cl = "danger";
                                icon = "it-close-circle";
                                msg = "Si è verificato un errore durante l'invio della mail. Controllare l'indirizzo inserito o contattare il supporto tecnico.";
                            }
                    %>

                    <div class="row mt-4">

                        <div class="col-12">

                            <div class="alert alert-<%=cl%> alert-dismissible fade show text-center"
                                 role="alert">

                                <svg class="icon icon-sm me-2">
                                    <use href="Bootstrap2024/assets/svg/sprites.svg#<%=icon%>"></use>
                                </svg>

                                <strong><%=msg%></strong>

                                <button type="button"
                                        class="btn-close"
                                        data-bs-dismiss="alert"
                                        aria-label="Chiudi">
                                </button>

                            </div>

                        </div>

                    </div>

                    <% } %>

                    <!-- DESCRIZIONE BANDO -->
                    <div class="row my-4">

                        <div class="col-12 text-center">

                            <p class="lead">
                                <%=StringEscapeUtils.escapeHtml4(descbandoB)%>
                            </p>

                        </div>

                    </div>

                    <!-- STATO BANDO -->
                    <div class="row mb-4">

                        <div class="col-12 text-center">

                            <% if (attivo) { %>

                            <div class="alert alert-success d-inline-block mb-0" role="alert">

                                

                                <span class="fw-bold text-uppercase">
                                    L'accreditamento a questo bando è attivo
                                </span>

                            </div>

                            <% } else { %>

                            <div class="alert alert-warning d-inline-block mb-0" role="alert">

                                <svg class="icon icon-sm me-2">
                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-minus-circle"></use>
                                </svg>

                                <span class="fw-bold text-uppercase">
                                    L'accreditamento a questo bando non è disponibile.
                                </span>

                                <br>

                                <span>
                                    <%=ActionB.descr_bandochiuso(StringEscapeUtils.escapeHtml4(bando))%>
                                </span>

                            </div>

                            <% } %>

                        </div>

                    </div>

                    <% if (attivo) { %>

                    <% if (lijs != null && !lijs.isEmpty()) { %>

                    <!-- TITOLO REGISTRAZIONE -->
                    <div class="row">

                        <div class="col-12">

                            <h2 class="text-uppercase mb-4">
                                Dati registrazione
                            </h2>

                        </div>

                    </div>

                    <!-- AVVISO E VIDEO -->
                    <div class="row mb-4">

                        <div class="col-lg-6">

                            <div class="alert alert-info" role="alert">

                                <h5 class="alert-heading">
                                    Attenzione
                                </h5>

                                <p class="mb-0">
                                    Con la registrazione in piattaforma si avvia la domanda di partecipazione all'Avviso.
                                    Inserire correttamente i dati del firmatario della domanda di partecipazione e i dati
                                    del soggetto che presenta la candidatura. Completata la registrazione non sarà possibile
                                    modificare i dati ma solo fare una nuova registrazione.
                                </p>

                            </div>

                        </div>

                        <%
                            String link = ActionB.getPath("linkmanuale");

                            if (link != null) {
                        %>

                        <div class="col-lg-6">

                            <div class="ratio ratio-16x9">

                                <iframe class="w-100 h-100 border-0"
                                        src="https://www.youtube.com/embed/8x-em_a9dGQ"
                                        title="Video guida alla registrazione"
                                        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture"
                                        allowfullscreen>
                                </iframe>

                            </div>

                        </div>

                        <% } %>

                        <div class="col-12">
                            <hr class="mt-4 mb-4">
                        </div>

                    </div>

                    <!-- FORM REGISTRAZIONE -->
                    <form name="formregist"
                          id="formregist"
                          role="form"
                          enctype="multipart/form-data"
                          action="Operazioni?action=reg"
                          method="post"
                          onsubmit="return controllaReg();">

                        <input type="hidden"
                               name="g-recaptcha-response"
                               id="g-recaptcha-response">

                        <input type="hidden"
                               id="bandorif"
                               name="bandorif"
                               value="<%=StringEscapeUtils.escapeHtml4(bando)%>">

                        <div class="row">

                            <%
                                int colonne = 0;

                                for (int i = 0; i < lijs.size(); i++) {

                                    Registrazione re = lijs.get(i);

                                    boolean obbl = "SI".equals(re.getObbligatorio());

                                    String campo = re.getCampo() == null ? "" : re.getCampo();
                                    String etichetta = re.getEtichetta() == null ? "" : re.getEtichetta();
                                    String tipoCampo = re.getTipocampo() == null ? "" : re.getTipocampo();

                                    String campoHtml = StringEscapeUtils.escapeHtml4(campo);
                                    String etichettaHtml = StringEscapeUtils.escapeHtml4(etichetta);

                                    String requiredMark = obbl
                                        ? "<span class=\"text-danger\"> *</span>"
                                        : "";

                                    String tooltipAttributes = "";

                                    String baseTooltip =
                                        " data-bs-toggle=\"tooltip\" data-bs-placement=\"top\" title=\"";

                                    if (etichetta.equalsIgnoreCase("CODICE ATECO (PRINCIPALE)")) {

                                        tooltipAttributes =
                                            baseTooltip +
                                            "Obbligatorio per tutti tranne per ente/istituzione pubblica\"";

                                    } else if (
                                        etichetta.toUpperCase().startsWith("NUMERO DI CELLULARE")
                                    ) {

                                        tooltipAttributes =
                                            baseTooltip +
                                            "Verrà inviato un codice OTP da inserire al primo accesso\"";

                                    } else if (etichetta.equalsIgnoreCase("Indirizzo Email")) {

                                        tooltipAttributes =
                                            baseTooltip +
                                            "Verranno inviate le credenziali di accesso\"";

                                    } else if (
                                        etichetta.equalsIgnoreCase("Numero documento riconoscimento")
                                    ) {

                                        tooltipAttributes =
                                            baseTooltip +
                                            "Deve essere indicato il numero del documento di riconoscimento che verrà poi caricato in seguito in fase di invio della domanda\"";
                                    }

                                    String labelTag =
                                        "<label for=\"" + campoHtml +
                                        "\" class=\"form-label fw-semibold\">" +
                                        etichettaHtml +
                                        requiredMark;

                                    if (!tooltipAttributes.isEmpty()) {

                                        labelTag +=
                                            " <svg class=\"icon icon-primary icon-xs align-middle ms-1\"" +
                                            tooltipAttributes +
                                            "><use href=\"Bootstrap2024/assets/svg/sprites.svg#it-info-circle\"></use></svg>";
                                    }

                                    labelTag += "</label>";
                            %>

                            <div class="col-md-6">

                                <div class="mb-4">

                                    <% if ("0018".equals(tipoCampo)) { %>

                                    <div id="s1l">
                                        <%=labelTag%>
                                    </div>

                                    <% } else { %>

                                    <%=labelTag%>

                                    <% } %>

                                    <!-- CAMPI TESTUALI -->
                                    <% if (
                                        "0001".equals(tipoCampo) ||
                                        "0003".equals(tipoCampo) ||
                                        "0015".equals(tipoCampo) ||
                                        "0008".equals(tipoCampo)
                                    ) { %>

                                    <input class="form-control"
                                           id="<%=campoHtml%>"
                                           name="<%=campoHtml%>"
                                           type="text">

                                    <% } %>

                                    <!-- CAMPI NUMERICI -->
                                    <% if ("0002".equals(tipoCampo)) { %>

                                    <input class="form-control"
                                           id="<%=campoHtml%>"
                                           name="<%=campoHtml%>"
                                           type="text"
                                           inputmode="numeric"
                                           onchange="return fieldOnlyNumber(this.id);">

                                    <% } %>

                                    <!-- EMAIL -->
                                    <% if ("0004".equals(tipoCampo)) { %>

                                    <input type="text"
                                           class="form-control"
                                           name="<%=campoHtml%>"
                                           id="<%=campoHtml%>">


                                    <% } %>

                                    <!-- PROVINCE -->
                                    <% if ("0005".equals(tipoCampo)) {

                                        ArrayList<Prov_rc> pr = ActionB.query_province_rc();
                                    %>

                                    <select id="<%=campoHtml%>"
                                            name="<%=campoHtml%>"
                                            class="form-control"
                                            data-placeholder="Seleziona">

                                        <option value="" selected disabled>...</option>

                                        <% for (int p = 0; p < pr.size(); p++) { %>

                                        <option value="<%=Utility.sanitizeInput(pr.get(p).getCodiceprovincia())%>">
                                            <%=Utility.sanitizeInput(pr.get(p).getProvincia())%>
                                        </option>

                                        <% } %>

                                    </select>

                                    <% } %>

                                    <!-- DATA -->
                                    <% if ("0006".equals(tipoCampo)) { %>

                                    <input class="form-control"
                                           id="<%=campoHtml%>"
                                           name="<%=campoHtml%>"
                                           type="date"
                                           placeholder="Seleziona data">

                                    <% } %>

                                    <!-- TIPO DOCUMENTO -->
                                    <% if ("0013".equals(tipoCampo)) { %>

                                    <select id="<%=campoHtml%>"
                                            name="<%=campoHtml%>"
                                            class="form-control"
                                            data-placeholder="Seleziona">

                                        <option value="" selected disabled>...</option>

                                        <%
                                            List<Items> tipodoc = ActionB.tipoDoc();

                                            for (int p = 0; p < tipodoc.size(); p++) {
                                        %>

                                        <option value="<%=tipodoc.get(p).getCod()%>">
                                            <%=tipodoc.get(p).getDescrizione()%>
                                        </option>

                                        <% } %>

                                    </select>

                                    <% } %>

                                    <!-- STATI -->
                                    <% if ("0009".equals(tipoCampo)) { %>

                                    <select id="<%=campoHtml%>"
                                            name="<%=campoHtml%>"
                                            class="form-control"
                                            data-placeholder="Seleziona">

                                        <option value="" selected disabled>...</option>

                                        <%
                                            ArrayList<String[]> statieur = ActionB.statieur();

                                            for (int p = 0; p < statieur.size(); p++) {
                                        %>

                                        <option value="<%=Utility.sanitizeInput(statieur.get(p)[0])%>">
                                            <%=Utility.sanitizeInput(statieur.get(p)[1])%>
                                        </option>

                                        <% } %>

                                    </select>

                                    <% } %>

                                    <!-- SI / NO -->
                                    <% if ("0020".equals(tipoCampo)) {

                                        ArrayList<String> yesno = ActionB.SiNo();
                                    %>

                                    <select id="<%=campoHtml%>"
                                            name="<%=campoHtml%>"
                                            class="form-control"
                                            data-placeholder="Seleziona">

                                        <% for (int p = 0; p < yesno.size(); p++) { %>

                                        <option value="<%=yesno.get(p)%>">
                                            <%=yesno.get(p)%>
                                        </option>

                                        <% } %>

                                    </select>

                                    <% } %>

                                    <!-- SELECT DINAMICO -->
                                    <% if ("0021".equals(tipoCampo)) { %>

                                    <select id="<%=campoHtml%>"
                                            name="<%=campoHtml%>"
                                            class="form-control"
                                            data-placeholder="Seleziona">

                                        <option value="">...</option>

                                    </select>

                                    <% } %>

                                    <!-- SESSO -->
                                    <% if ("0028".equals(tipoCampo)) { %>

                                    <select id="<%=campoHtml%>"
                                            name="<%=campoHtml%>"
                                            class="form-control"
                                            data-placeholder="Seleziona">

                                        <option value="" selected disabled>...</option>
                                        <option value="M">MASCHIO</option>
                                        <option value="F">FEMMINA</option>

                                    </select>

                                    <% } %>

                                    <!-- REGIONI -->
                                    <% if ("0022".equals(tipoCampo)) {

                                        ArrayList<Prov_rc> reg = ActionB.query_regione_rc();
                                    %>

                                    <select id="<%=campoHtml%>"
                                            name="<%=campoHtml%>"
                                            class="form-control"
                                            data-placeholder="Seleziona">

                                        <option value="" selected disabled>...</option>

                                        <% for (int p = 0; p < reg.size(); p++) { %>

                                        <option value="<%=Utility.sanitizeInput(reg.get(p).getCodiceprovincia())%>">
                                            <%=Utility.sanitizeInput(reg.get(p).getProvincia())%>
                                        </option>

                                        <% } %>

                                    </select>

                                    <% } %>

                                    <!-- COMUNI / ALTRI SELECT DINAMICI -->
                                    <% if ("0023".equals(tipoCampo)) { %>

                                    <select id="<%=campoHtml%>"
                                            name="<%=campoHtml%>"
                                            class="form-control"
                                            data-placeholder="Seleziona">

                                        <option value="" selected disabled>...</option>

                                    </select>

                                    <% } %>

                                </div>

                                <input type="hidden"
                                       value="<%=campoHtml%>"
                                       name="campo_<%=i%>"
                                       id="campo_<%=i%>">

                            </div>

                            <%
                                colonne++;

                                if (colonne % 2 == 0) {
                            %>

                        </div>

                        <div class="row">

                            <%
                                }
                            %>

                            <%
                                }
                            %>

                        </div>

                        <hr class="mt-4 mb-4">

                        <!-- PRIVACY -->
                        <div class="row">

                            <div class="col-12">

                                <div class="mb-4">

                                    <h4 class="h5 text-uppercase mb-3">
                                        Privacy <span class="text-danger">*</span>
                                    </h4>

                                    <div class="form-check">

                                        <input type="checkbox"
                                               id="privacy1"
                                               name="privacy1"
                                               class="form-check-input">

                                        <label class="form-check-label fw-semibold" for="privacy1">
                                            <%=Utility.cp_toUTF(ActionB.getPath("desc.privacy"))%>
                                        </label>

                                    </div>

                                </div>

                            </div>

                        </div>

                        <hr class="mt-4 mb-4">

                        <!-- PULSANTE CONFERMA -->
                        <div class="row mb-5">

                            <div class="col-12 text-center">

                                <button type="submit"
                                        class="btn btn-primary text-uppercase">

                                    <svg class="icon icon-sm icon-white me-2">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-check-circle"></use>
                                    </svg>

                                    Conferma dati

                                </button>

                            </div>

                        </div>

                    </form>

                    <% } else { %>

                    <div class="row">

                        <div class="col-12 text-center mt-5">

                            <p class="text-muted">
                                Nessun campo di registrazione configurato per questo bando.
                            </p>

                        </div>

                    </div>

                    <% } %>

                    <% } %>

    </main>

    <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>

    <!-- Bootstrap Italia bundle: Bootstrap 5 -->
    <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"
            type="text/javascript"></script>

    <script type="text/javascript">

        /*
         * Inizializzazione tooltip Bootstrap 5
         */
        document.addEventListener("DOMContentLoaded", function () {

            if (typeof bootstrap !== "undefined") {

                var tooltipTriggerList =
                    [].slice.call(
                        document.querySelectorAll('[data-bs-toggle="tooltip"]')
                    );

                tooltipTriggerList.forEach(function (tooltipTriggerEl) {

                    new bootstrap.Tooltip(tooltipTriggerEl);

                });
            }

        });

        /*
         * Inizializzazione Select2 per i campi Comune e ATECO.
         *
         * La configurazione viene generata dai campi effettivamente
         * presenti nella lista lijs. In questo modo non si dipende
         * da un elemento #campo non presente nel markup e non si
         * inizializza due volte lo stesso campo sovrascrivendolo.
         */

        $(document).ready(function () {

            if (!$.fn.select2) {

                console.warn(
                    "Select2 non disponibile: controllare il caricamento del plugin."
                );

                return;
            }

            var campiRicerca = [

                <%
                    boolean primoCampoRicerca = true;

                    if (lijs != null) {

                        for (int i = 0; i < lijs.size(); i++) {

                            Registrazione re = lijs.get(i);

                            String idCampo = re.getCampo() == null
                                ? ""
                                : re.getCampo();

                            String etichettaCampo = re.getEtichetta() == null
                                ? ""
                                : re.getEtichetta();

                            String idLower = idCampo.toLowerCase();
                            String labelLower = etichettaCampo.toLowerCase();

                            String tipoRicerca = null;

                            if (
                                idLower.contains("comune") ||
                                labelLower.contains("comune")
                            ) {
                                tipoRicerca = "comune";

                            } else if (
                                idLower.contains("ateco") ||
                                labelLower.contains("ateco")
                            ) {
                                tipoRicerca = "ateco";
                            }

                            if (tipoRicerca != null) {

                                if (!primoCampoRicerca) {
                                    out.print(",");
                                }

                                primoCampoRicerca = false;
                %>

                {
                    id: "<%=StringEscapeUtils.escapeEcmaScript(idCampo)%>",
                    tipo: "<%=tipoRicerca%>"
                }

                <%
                            }
                        }
                    }
                %>

            ];

            campiRicerca.forEach(function (campoConfig) {

                var campo = campoConfig.id;
                var tipo = campoConfig.tipo;

                var elemento = document.getElementById(campo);

                if (!elemento) {
                    return;
                }

                var urlRicerca =
                    tipo === "comune"
                    ? "Query?tipo=comune"
                    : "Query?tipo=ateco";

                var placeholder =
                    tipo === "comune"
                    ? "Seleziona Comune"
                    : "Seleziona Codice ATECO";

                /*
                 * Evita una seconda inizializzazione dello stesso select.
                 */
                if ($(elemento).hasClass("select2-hidden-accessible")) {
                    $(elemento).select2("destroy");
                }

                $(elemento).select2({

                    allowClear: true,
                    minimumInputLength: 3,
                    placeholder: placeholder,
                    language: "it",
                    width: "100%",
                    theme: "default",

                    ajax: {

                        url: urlRicerca,
                        dataType: "json",
                        delay: 250,

                        data: function (params) {

                            return {
                                q: params.term,
                                page: params.page || 1
                            };

                        },

                        processResults: function (data, params) {

                            params.page = params.page || 1;

                            return {

                                results: data.items || [],

                                pagination: {

                                    more:
                                        (params.page * 30) <
                                        (data.total_count || 0)

                                }

                            };

                        },

                        cache: true

                    },

                    escapeMarkup: function (markup) {
                        return markup;
                    },

                    templateResult: function (repo) {

                        if (repo.loading) {
                            return repo.text;
                        }

                        return repo.full_name || repo.text;

                    },

                    templateSelection: function (repo) {

                        return repo.full_name || repo.text;

                    }

                });

                /*
                 * Se viene selezionato un Comune, aggiorna
                 * Regione e Provincia quando i relativi campi esistono.
                 */
                if (tipo === "comune") {

                    $(elemento).on("select2:select", function (e) {

                        var data = e.params.data;

                        var regdest = "";
                        var provdest = "";

                        if (campo === "sedecomune") {

                            regdest = "sederegione";
                            provdest = "sedeprov";

                        } else if (campo === "comunecciaa") {

                            provdest = "proccciaa";
                            regdest = "regccciaa";

                        }

                        if (regdest !== "" && document.getElementById(regdest)) {

                            $("#" + regdest)
                                .val(data.reg)
                                .trigger("change");

                        }

                        if (provdest !== "" && document.getElementById(provdest)) {

                            $("#" + provdest)
                                .val(data.prov)
                                .trigger("change");

                        }

                    });

                    /*
                     * Se viene deselezionato il Comune,
                     * azzera Regione e Provincia.
                     */
                    $(elemento).on("select2:clear", function () {

                        var regdest = "";
                        var provdest = "";

                        if (campo === "sedecomune") {

                            regdest = "sederegione";
                            provdest = "sedeprov";

                        } else if (campo === "comunecciaa") {

                            provdest = "proccciaa";
                            regdest = "regccciaa";

                        }

                        if (regdest !== "" && document.getElementById(regdest)) {

                            $("#" + regdest)
                                .val("")
                                .trigger("change");

                        }

                        if (provdest !== "" && document.getElementById(provdest)) {

                            $("#" + provdest)
                                .val("")
                                .trigger("change");

                        }

                    });

                }

            });

        });

    </script>

</body>
</html>