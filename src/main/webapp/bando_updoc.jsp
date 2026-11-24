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
<%@page import="rc.soop.action.Constant"%>
<%@page import="rc.soop.action.ActionB"%>
<%@page import="rc.soop.util.Utility"%>
<%@page import="org.apache.commons.text.StringEscapeUtils"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<%
    if (session.getAttribute("username") == null) {
        Utility.redirect(request, response, "home.jsp");
        return;
    }

    int dim = ActionB.getDimMaxFiles();
    String dimetichetta = ActionB.getDimMaxFilesEtichetta();

    String coddoc = request.getParameter("tipodoc");
    String bandorif = Utility.checkAttribute(session, "bandorif");
    String username = Utility.checkAttribute(session, "username");

    ArrayList<Docbandi> lid1 = ActionB.listaDocRichiesti(bandorif);

    Docbandi d = null;

    if (coddoc != null && lid1 != null) {
        for (int i = 0; i < lid1.size(); i++) {
            if (coddoc.equals(lid1.get(i).getCodicedoc())) {
                d = lid1.get(i);
                break;
            }
        }
    }

    boolean showotp = false;
    String dimportlet = "12";

    String es = request.getParameter("esito");
    String msg = "";
    String cl = "";

    if (es != null) {
        switch (es) {
            case "0":
                cl = "alert-success";
                msg = "Documento eliminato con successo.";
                break;

            case "ok":
                cl = "alert-success";
                msg = "Documento caricato con successo.";
                break;

            case "1":
                cl = "alert-danger";
                msg = "Errore durante il caricamento del file. File corrotto o non conforme (verificare dimensione del File). Riprovare.";
                break;

            case "2A":
                cl = "alert-danger";
                msg = "Errore. Il file caricato non contiene field leggibili, accertarsi di aver caricato il file corretto.";
                break;

            case "2B":
                cl = "alert-danger";
                msg = "Errore. Il file caricato non contiene il barcode valido, accertarsi di aver caricato il file corretto.";
                break;

            case "3A":
                cl = "alert-danger";
                msg = "Impossibile caricare il documento. Contattare l'amministratore del sistema. hdpllcalabria@gmail.com";
                break;

            case "3B":
                cl = "alert-danger";
                msg = "Impossibile caricare il documento. Allegato già presente, è necessario eliminare il documento prima di caricarne uno nuovo dello stesso tipo.";
                break;

            case "4":
                cl = "alert-danger";
                msg = "Impossibile caricare il documento. Contattare l'amministratore del sistema. hdpllcalabria@gmail.com";
                break;

            case "2":
                cl = "alert-danger";
                msg = "File corrotto/i o non disponibile/i. Riprovare nuovamente.";
                break;

            case "10":
                cl = "alert-danger";
                msg = "Errore durante il caricamento del file. Allegato già presente, modificare.";
                break;

            case "11":
                cl = "alert-danger";
                msg = "Errore durante il caricamento del file. La dimensione del File è maggiore di quella consentita (8 MB).";
                break;

            case "90":
                cl = "alert-danger";
                msg = "Errore durante il caricamento del file. Il file (.pdf) non contiene firme valide.";
                break;

            case "91":
                cl = "alert-danger";
                msg = "Errore durante il caricamento del file. Il file non è conforme ad un PDF/A.";
                break;

            case "KOO":
                cl = "alert-danger";
                msg = "Impossibile salvare il cronoprogramma. Riprovare.";
                break;

            case "RA1":
                cl = "alert-danger";
                msg = "Il file caricato contiene un errore nel certificato. Verificare.";
                break;

            case "RA2":
                cl = "alert-danger";
                msg = "Il file caricato è stato firmato da un utente diverso rispetto al richiedente. Verificare.";
                break;

            case "RA3":
                cl = "alert-danger";
                msg = "Il file caricato non è conforme a quanto richiesto (.zip). Verificare.";
                break;

            default:
                cl = "alert-warning";
                msg = "Operazione non completata. Verificare i dati e riprovare.";
                break;
        }
    }
%>

<html lang="it">

<head>

    <meta charset="UTF-8">

    <title><%=Constant.nomevisual%> - Carica documento</title>

    <meta http-equiv="X-UA-Compatible" content="IE=edge">

    <meta name="viewport" content="width=device-width, initial-scale=1">

    <meta name="description" content="Caricamento documenti">

    <meta name="author" content="">

    <!-- Bootstrap Italia -->
    <link rel="stylesheet" href="Bootstrap2024/assets/css/bootstrap-italia.min.css">

    <link rel="stylesheet" href="Bootstrap2024/assets/css/global.css">

    <link rel="stylesheet" href="Bootstrap2024/assets/css/ita.min.css">

</head>

<body class="d-flex flex-column min-vh-100">

    <!-- HEADER PRINCIPALE -->

    <!-- HEADER SOGGETTO ATTUATORE -->
    <%@ include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp" %>


    <!-- MENU DI NAVIGAZIONE -->
    <nav class="navbar navbar-expand-lg has-megamenu" aria-label="Menu principale">

        <button
            type="button"
            aria-label="Mostra o nascondi il menu"
            class="custom-navbar-toggler"
            aria-controls="navbar-E"
            aria-expanded="false"
            data-bs-toggle="navbarcollapsible"
            data-bs-target="#navbar-E">

            <span>
                <svg class="icon" aria-hidden="true">
                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-burger"></use>
                </svg>
            </span>

        </button>

        <div class="navbar-collapsable" id="navbar-E">

            <div class="overlay fade"></div>

            <div class="close-div">

                <button
                    type="button"
                    aria-label="Chiudi il menu"
                    class="btn close-menu">

                    <span>
                        <svg class="icon" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-close-big"></use>
                        </svg>
                    </span>

                </button>

            </div>

            <div class="menu-wrapper justify-content-lg-between">

                <ul class="navbar-nav">

                    <li class="nav-item">
                        <a class="nav-link" href="bando_index.jsp">
                            <span>HOME</span>
                        </a>
                    </li>

                    <li class="nav-item">
                        <a class="nav-link" href="faq.jsp">
                            <span>FAQ</span>
                        </a>
                    </li>

                    <li class="nav-item">
                        <a class="nav-link active" href="#" aria-current="page">
                            <span>CARICA DOCUMENTO</span>
                        </a>
                    </li>

                </ul>

            </div>

        </div>

    </nav>


    <!-- CONTENUTO PRINCIPALE -->
    <main class="flex-fill">

        <div class="container py-4">

            <!-- MODALE INFORMAZIONI -->
            <div
                id="infomodal"
                class="modal fade"
                tabindex="-1"
                aria-labelledby="infomodalTitle"
                aria-hidden="true"
                data-bs-backdrop="static"
                data-bs-keyboard="false">

                <div class="modal-dialog modal-lg modal-dialog-centered">

                    <div class="modal-content">

                        <div class="modal-header">

                            <h5 class="modal-title" id="infomodalTitle">
                                Operazione effettuata!
                            </h5>

                            <button
                                type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                            </button>

                        </div>

                        <div class="modal-body">

                            <p id="valoreinfo" class="mb-0"></p>

                        </div>

                        <div class="modal-footer">

                            <button
                                type="button"
                                class="btn btn-primary"
                                data-bs-dismiss="modal"
                                onclick="return dismiss('infomodal');">

                                Chiudi

                            </button>

                        </div>

                    </div>

                </div>

            </div>


            <!-- MODALE ERRORE -->
            <div
                id="static"
                class="modal fade"
                tabindex="-1"
                aria-labelledby="staticTitle"
                aria-hidden="true"
                data-bs-backdrop="static"
                data-bs-keyboard="false">

                <div class="modal-dialog modal-lg modal-dialog-centered">

                    <div class="modal-content">

                        <div class="modal-header">

                            <h5 class="modal-title" id="staticTitle">
                                Errore
                            </h5>

                            <button
                                type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                            </button>

                        </div>

                        <div class="modal-body">

                            <p id="valoretxt" class="mb-0"></p>

                        </div>

                        <div class="modal-footer" id="groupbtnStatic">

                            <button
                                type="button"
                                class="btn btn-primary"
                                data-bs-dismiss="modal"
                                onclick="return dismiss('static');">

                                Chiudi

                            </button>

                        </div>

                    </div>

                </div>

            </div>


            <!-- MODALE VERIFICA COMPILAZIONE -->
            <div
                id="confirm"
                class="modal fade"
                tabindex="-1"
                aria-labelledby="confirmTitle"
                aria-hidden="true"
                data-bs-backdrop="static"
                data-bs-keyboard="false">

                <div class="modal-dialog modal-lg modal-dialog-centered">

                    <div class="modal-content">

                        <div class="modal-header">

                            <h5 class="modal-title" id="confirmTitle">
                                Verifica compilazione
                            </h5>

                            <button
                                type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                            </button>

                        </div>

                        <div class="modal-body">

                            <p>
                                Verificare che tutti i campi siano compilati correttamente.
                            </p>

                            <p id="msgcompilConfirm"></p>

                        </div>

                        <div class="modal-footer" id="groupbtnConfirm">

                            <button
                                type="button"
                                class="btn btn-outline-primary"
                                data-bs-dismiss="modal"
                                onclick="return dismiss('confirm');">

                                Chiudi

                            </button>

                        </div>

                    </div>

                </div>

            </div>


            <!-- MODALE CONFERMA ELIMINAZIONE -->
            <div
                id="confirm2"
                class="modal fade"
                tabindex="-1"
                aria-labelledby="confirm2Title"
                aria-hidden="true"
                data-bs-backdrop="static"
                data-bs-keyboard="false">

                <div class="modal-dialog modal-lg modal-dialog-centered">

                    <div class="modal-content">

                        <div class="modal-header">

                            <h5 class="modal-title" id="confirm2Title">
                                Conferma eliminazione
                            </h5>

                            <button
                                type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                            </button>

                        </div>

                        <div class="modal-body">

                            <p>
                                Sei sicuro di voler procedere alla cancellazione del file?
                            </p>

                            <p id="msgcompilConfirm2"></p>

                        </div>

                        <div class="modal-footer">

                            <form
                                action="Operazioni?action=remdocAltri"
                                method="post"
                                class="d-flex flex-wrap gap-2">

                                <input
                                    type="hidden"
                                    name="tipologia"
                                    id="tipologia">

                                <input
                                    type="hidden"
                                    name="tipodoc"
                                    id="tipodoc">

                                <input
                                    type="hidden"
                                    name="notemodal"
                                    id="notemodal">

                                <button type="submit" class="btn btn-danger">

                                    <svg class="icon icon-sm me-1" aria-hidden="true">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-check"></use>
                                    </svg>

                                    Sì, elimina

                                </button>

                                <button
                                    type="button"
                                    class="btn btn-outline-secondary"
                                    data-bs-dismiss="modal"
                                    onclick="return dismiss('confirm2');">

                                    <svg class="icon icon-sm me-1" aria-hidden="true">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-close"></use>
                                    </svg>

                                    No

                                </button>

                            </form>

                        </div>

                    </div>

                </div>

            </div>


            <!-- TITOLO PAGINA -->
            <div class="row mb-4">

                <div class="col-12">

                    <h1 class="h3 mb-2">
                        Carica documento
                    </h1>

                    <p class="text-secondary mb-0">
                        Seleziona il documento da caricare e conferma l'operazione.
                    </p>

                </div>

            </div>


            <!-- CONTENUTO DOCUMENTO -->
            <% if (d != null) { %>

                <div class="row g-4">

                    <!-- FORM CARICAMENTO -->
                    <div class="col-12 col-lg-<%=dimportlet%>">

                        <div class="card shadow-sm h-100">

                            <div class="card-header">

                                <div class="d-flex align-items-center gap-2">

                                    <svg class="icon icon-primary" aria-hidden="true">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use>
                                    </svg>

                                    <h2 class="h5 mb-0">
                                        Carica documento:
                                        <%=StringEscapeUtils.escapeHtml4(d.getTitolo())%>
                                    </h2>

                                </div>

                            </div>

                            <div class="card-body">

                                <form
                                    action="Upload?action=simple"
                                    method="POST"
                                    enctype="multipart/form-data"
                                    name="f1"
                                    id="f1"
                                    onsubmit="return controlla();">

                                    <input
                                        type="hidden"
                                        id="colleg"
                                        value="<%=StringEscapeUtils.escapeHtml4(d.getCollegati() == null ? "" : d.getCollegati())%>">

                                    <input
                                        type="hidden"
                                        name="tipodoc"
                                        value="<%=StringEscapeUtils.escapeHtml4(coddoc)%>">


                                    <% if (showotp) { %>

                                        <div class="alert alert-info" role="alert">

                                            <div class="d-flex align-items-start gap-2">

                                                <svg class="icon icon-sm flex-shrink-0" aria-hidden="true">
                                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-info-circle"></use>
                                                </svg>

                                                <div>

                                                    <strong>Attenzione</strong>

                                                    <p class="mb-0 mt-1">
                                                        È obbligatorio effettuare l'upload del modello scaricato
                                                        nella schermata precedente e firmato digitalmente
                                                        (è ammesso il formato .p7m).
                                                        Il sistema effettuerà tale verifica.
                                                    </p>

                                                </div>

                                            </div>

                                        </div>

                                    <% } %>


                                    <div class="mb-4">

                                        <label for="file" class="form-label fw-semibold">

                                            Seleziona il documento

                                            <span class="text-danger">*</span>

                                        </label>

                                        <input
                                            type="file"
                                            class="form-control"
                                            name="file"
                                            id="file"
                                            required>

                                        <div class="form-text">

                                            <svg class="icon icon-sm me-1" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-info-circle"></use>
                                            </svg>

                                            Dimensione massima consentita:
                                            <%=StringEscapeUtils.escapeHtml4(dimetichetta)%>

                                        </div>

                                        <div
                                            id="fileSelected"
                                            class="mt-2 small text-secondary"
                                            aria-live="polite">
                                        </div>

                                    </div>


                                    <hr class="my-4">


                                    <!-- PULSANTI -->
                                    <div class="d-flex flex-column flex-sm-row justify-content-between gap-3">

                                        <a
                                            class="btn btn-outline-secondary"
                                            href="bando_index.jsp">

                                            <svg class="icon icon-sm me-1" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-left"></use>
                                            </svg>

                                            Indietro

                                        </a>


                                        <button
                                            type="submit"
                                            class="btn btn-primary">

                                            <svg class="icon icon-sm me-1 icon-white" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use>
                                            </svg>

                                            Carica documento

                                        </button>

                                    </div>

                                </form>

                            </div>

                        </div>

                    </div>


                    <!-- FIRMA OTP -->
                    <% if (showotp) { %>

                        <div class="col-12 col-lg-6">

                            <div class="card shadow-sm h-100">

                                <div class="card-header">

                                    <div class="d-flex align-items-center gap-2">

                                        <svg class="icon icon-primary" aria-hidden="true">
                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-key"></use>
                                        </svg>

                                        <h2 class="h5 mb-0">
                                            Firma documento tramite OTP:
                                            <%=StringEscapeUtils.escapeHtml4(d.getTitolo())%>
                                        </h2>

                                    </div>

                                </div>


                                <div class="card-body">

                                    <p class="text-secondary">
                                        In alternativa è possibile firmare il documento tramite
                                        una procedura di richiesta e inserimento di un codice OTP.
                                        Seguire gli step indicati.
                                    </p>


                                    <hr>


                                    <!-- STEP 1 -->
                                    <div class="mb-4">

                                        <h3 class="h6">
                                            Step 1 - Richiesta codice OTP
                                        </h3>

                                        <p>
                                            Verrà inviato un codice OTP al numero di telefono
                                            inserito in fase di registrazione.
                                        </p>

                                        <div class="d-flex flex-wrap gap-2">

                                            <button
                                                class="btn btn-outline-primary"
                                                type="button"
                                                onclick="return richiediotp();"
                                                id="otp_new">

                                                Richiedi codice

                                                <svg class="icon icon-sm ms-1" aria-hidden="true">
                                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-key"></use>
                                                </svg>

                                            </button>


                                            <button
                                                class="btn btn-outline-secondary"
                                                type="button"
                                                onclick="return richiediotp();"
                                                id="otp_chiedi"
                                                style="display:none;">

                                                Richiedi di nuovo

                                                <svg class="icon icon-sm ms-1" aria-hidden="true">
                                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-key"></use>
                                                </svg>

                                            </button>

                                        </div>

                                    </div>


                                    <hr>


                                    <!-- STEP 2 -->
                                    <div class="mb-3">

                                        <h3 class="h6">
                                            Step 2 - Inserimento codice OTP
                                        </h3>

                                        <p>
                                            Inserire il codice OTP ricevuto sul proprio numero di telefono.
                                        </p>

                                        <input
                                            class="form-control"
                                            style="display:none;"
                                            maxlength="8"
                                            id="otpcheck"
                                            name="otpcheck"
                                            onchange="return fieldOnlyNumber(this.id);"
                                            placeholder="Inserisci il codice OTP"
                                            type="text">

                                    </div>


                                    <button
                                        type="button"
                                        class="btn btn-primary w-100"
                                        style="display:none;"
                                        id="checkotp"
                                        onclick="return checkotp();">

                                        <svg class="icon icon-sm me-1" aria-hidden="true">
                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-check"></use>
                                        </svg>

                                        Firma con OTP

                                    </button>

                                </div>

                            </div>

                        </div>

                    <% } %>

                </div>


            <% } else { %>


                <!-- DOCUMENTO NON TROVATO -->
                <div class="alert alert-warning" role="alert">

                    <div class="d-flex align-items-start gap-2">

                        <svg class="icon icon-sm flex-shrink-0" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-warning-circle"></use>
                        </svg>

                        <div>

                            <strong>Documento non disponibile</strong>

                            <p class="mb-0 mt-1">
                                Non è stato possibile individuare il documento richiesto.
                                Torna alla pagina precedente e riprova.
                            </p>

                        </div>

                    </div>

                    <div class="mt-3">

                        <a href="bando_index.jsp" class="btn btn-outline-primary">

                            <svg class="icon icon-sm me-1" aria-hidden="true">
                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-left"></use>
                            </svg>

                            Torna alla domanda

                        </a>

                    </div>

                </div>


            <% } %>


            <!-- MESSAGGIO ESITO OPERAZIONE -->
            <% if (es != null && !msg.isEmpty()) { %>

                <div class="row mt-4">

                    <div class="col-12">

                        <div
                            class="alert <%=cl%>"
                            role="alert">

                            <div class="d-flex align-items-start gap-2">

                                <% if ("alert-success".equals(cl)) { %>

                                    <svg class="icon icon-sm flex-shrink-0" aria-hidden="true">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-check-circle"></use>
                                    </svg>

                                <% } else if ("alert-danger".equals(cl)) { %>

                                    <svg class="icon icon-sm flex-shrink-0" aria-hidden="true">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-close-circle"></use>
                                    </svg>

                                <% } else { %>

                                    <svg class="icon icon-sm flex-shrink-0" aria-hidden="true">
                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-info-circle"></use>
                                    </svg>

                                <% } %>

                                <div>

                                    <strong>
                                        <%=StringEscapeUtils.escapeHtml4(msg)%>
                                    </strong>

                                </div>

                            </div>

                        </div>

                    </div>

                </div>

            <% } %>


        </div>

    </main>


    <!-- FOOTER -->
    <%@ include file="Bootstrap2024/index/login/Footer_login.jsp" %>


    <!-- DATI PER IL CONTROLLO DEL CARICAMENTO -->
    <input
        type="hidden"
        name="dimmax"
        id="dimmax"
        value="<%=Utility.sanitizeInput(String.valueOf(dim))%>">

    <input
        type="hidden"
        name="dimmaxetich"
        id="dimmaxetich"
        value="<%=Utility.sanitizeInput(dimetichetta)%>">


    <!-- JAVASCRIPT BOOTSTRAP ITALIA -->
    <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"></script>


    <!-- SCRIPT DI UTILITÀ DEL PROGETTO -->
    <script src="assets/soop/js/utility.js"></script>

    <script src="assets/soop/js/jscontrolli.js"></script>


    <!-- SCRIPT SPECIFICO DELLA PAGINA -->
    <script src="assets/pages/scripts/custom/bando_updoc.js"></script>


    <!-- VISUALIZZAZIONE NOME FILE SELEZIONATO -->
    <script>

        document.addEventListener("DOMContentLoaded", function () {

            const fileInput = document.getElementById("file");
            const fileSelected = document.getElementById("fileSelected");

            if (fileInput && fileSelected) {

                fileInput.addEventListener("change", function () {

                    if (this.files && this.files.length > 0) {

                        const file = this.files[0];

                        fileSelected.textContent = "File selezionato: " + file.name;

                    } else {

                        fileSelected.textContent = "";

                    }

                });

            }

        });

    </script>


</body>

</html>
