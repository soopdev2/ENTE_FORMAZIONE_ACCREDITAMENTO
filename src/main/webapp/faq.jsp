<%--
    Document   : faq
    Created on : 28-lug-2017, 15.43.51
    Author     : rcosco
--%>

<%@page import="rc.soop.action.Constant"%>
<%@page import="rc.soop.entity.Faq"%>
<%@page import="java.util.List"%>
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

    String tipo = Utility.checkAttribute(session, "tipo");

    String es = request.getParameter("esito");
    String msg = "";
    String inte = "";
    String classeEsito = "alert-info";

    if (es != null) {

        switch (es) {

            case "ok":
                inte = "Operazione completata";
                msg = "Documento caricato con successo. Puoi procedere allo step successivo.";
                classeEsito = "alert-success";
                break;

            case "ok1":
                inte = "Operazione completata";
                msg = "Documento compilato con successo. Puoi procedere allo step successivo.";
                classeEsito = "alert-success";
                break;

            case "okrem":
                inte = "Operazione completata";
                msg = "Documento eliminato con successo.";
                classeEsito = "alert-success";
                break;

            case "okrem1":
                inte = "Operazione completata";
                msg = "Dati eliminati con successo.";
                classeEsito = "alert-success";
                break;

            case "okinvio":
                inte = "Operazione completata";
                msg = "Domanda inviata con successo.";
                classeEsito = "alert-success";
                break;

            case "okconv":
                inte = "Operazione completata";
                msg = "Convenzione inviata con successo.";
                classeEsito = "alert-success";
                break;

            case "okfaq":
                inte = "Operazione completata";
                msg = "La FAQ è stata salvata correttamente.";
                classeEsito = "alert-success";
                break;

            case "okfaqdel":
                inte = "Operazione completata";
                msg = "La FAQ è stata eliminata correttamente.";
                classeEsito = "alert-success";
                break;

            case "korem":
                inte = "Errore";
                msg = "Impossibile eliminare il documento, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
                classeEsito = "alert-danger";
                break;

            case "ko1":
                inte = "Errore";
                msg = "Impossibile salvare i dati della domanda, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
                classeEsito = "alert-danger";
                break;

            case "ko2":
                inte = "Errore";
                msg = "Impossibile salvare i dati dell'allegato B, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
                classeEsito = "alert-danger";
                break;

            case "koinvio":
                inte = "Errore";
                msg = "Impossibile inviare la domanda, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
                classeEsito = "alert-danger";
                break;

            case "koinviopresente":
                inte = "Errore";
                msg = "Impossibile inviare la domanda in quanto risulta già inviata.";
                classeEsito = "alert-danger";
                break;

            case "kocanc":
                inte = "Errore";
                msg = "Impossibile annullare la domanda, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
                classeEsito = "alert-danger";
                break;

            case "kodop":
                inte = "Errore";
                msg = "Documento già presente. Impossibile caricare documento.";
                classeEsito = "alert-danger";
                break;

            case "koest":
                inte = "Errore";
                msg = "Tipo documento non valido, è stato forzato il link alla pagina.";
                classeEsito = "alert-danger";
                break;

            case "kocarest":
                inte = "Errore";
                msg = "I documenti convenzione, Modello 1 e Modello 2 devono essere firmati digitalmente e quindi devono avere il formato .p7m.";
                classeEsito = "alert-danger";
                break;

            case "koconv":
                inte = "Errore";
                msg = "Impossibile inviare i dati della convenzione, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
                classeEsito = "alert-danger";
                break;

            case "koconv2":
                inte = "Errore";
                msg = "Impossibile inviare i dati della convenzione, convenzione già inviata.";
                classeEsito = "alert-danger";
                break;

            default:
                es = "";
                break;
        }

    } else {
        es = "";
    }

    List<Faq> al = ActionB.elencoFAQ(null);

    if (al == null) {
        al = new java.util.ArrayList<Faq>();
    }
%>

<html lang="it">

    <head>

        <meta charset="UTF-8">

        <title><%=Constant.nomevisual%> - FAQ</title>

        <meta http-equiv="X-UA-Compatible" content="IE=edge">

        <meta name="viewport" content="width=device-width, initial-scale=1">

        <meta name="description" content="Domande frequenti">

        <meta name="author" content="">

        <link rel="stylesheet" href="Bootstrap2024/assets/css/bootstrap-italia.min.css">

        <link href="https://fonts.googleapis.com/css?family=Titillium+Web" rel="stylesheet">

        <link rel="stylesheet"
              href="Bootstrap2024/assets/css/global.css">

        <!-- FANCYBOX -->
        <link
            rel="stylesheet"
            href="https://cdnjs.cloudflare.com/ajax/libs/fancybox/3.5.7/jquery.fancybox.min.css">

        <style>
            .faq-status {
                width: 100px;
                display: inline-flex;
                justify-content: center;
                text-align: center;
            }
        </style>

    </head>


    <body class="d-flex flex-column min-vh-100">


        <!-- HEADER PRINCIPALE -->


        <%@ include file="Bootstrap2024/index/menu/head.jsp" %>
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
                    <svg class="icon icon-white" aria-hidden="true">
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
                            <svg class="icon icon-danger" aria-hidden="true">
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

                            <a
                                class="nav-link active"
                                href="faq.jsp"
                                aria-current="page">

                                <span>FAQ</span>

                            </a>

                        </li>

                    </ul>

                </div>

            </div>

        </nav>


        <!-- CONTENUTO PRINCIPALE -->
        <main class="container py-5 flex-grow-1">

            <!-- MENU AMMINISTRATORE -->
            <% if ("1".equals(tipo)) {
            %>

            <%@ include file="menu/menuR3.jsp" %>

            <% } %>


            <!-- TITOLO -->
            <div class="mb-4">

                <h2>FAQ</h2>

                <p class="text-muted mb-0">
                    Consulta le risposte alle domande frequenti.
                    Puoi utilizzare il campo di ricerca per trovare rapidamente
                    le informazioni di cui hai bisogno.
                </p>

            </div>


            <!-- ESITO OPERAZIONE -->
            <% if (!es.equals("")) {%>

            <div class="alert <%=classeEsito%> alert-dismissible fade show" role="alert">

                <strong><%=StringEscapeUtils.escapeHtml4(inte)%></strong>
                <%=StringEscapeUtils.escapeHtml4(msg)%>

                <button
                    type="button"
                    class="btn-close"
                    data-bs-dismiss="alert"
                    aria-label="Chiudi">
                </button>

            </div>

            <% } %>


            <!-- RICERCA E AGGIUNTA FAQ -->
            <div class="card shadow-sm mb-4">

                <div class="card-body p-4">

                    <div class="row align-items-end g-3">

                        <div class="col-12 col-lg-9">

                            <label
                                for="filter"
                                class="form-label fw-semibold">

                                CERCA TRA LE FAQ

                            </label>


                            <div class="input-group">

                                <span class="input-group-text">

                                    <svg class="icon icon-sm" aria-hidden="true">
                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-search"></use>
                                    </svg>

                                </span>


                                <input
                                    type="text"
                                    id="filter"
                                    class="form-control noEnterSubmit"
                                    placeholder="Digita una parola o una frase..."
                                    aria-describedby="filter-help-block">

                            </div>


                            <div
                                id="filter-help-block"
                                class="form-text">

                                La ricerca viene effettuata tra le domande e le risposte.

                            </div>

                        </div>


                        <div class="col-12 col-lg-3">

                            <a
                                href="faq_add.jsp"
                                data-fancybox
                                data-type="iframe"
                                class="btn btn-primary w-100">

                                <svg class="icon icon-white icon-sm me-2" aria-hidden="true">
                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-plus-circle"></use>
                                </svg>

                                AGGIUNGI FAQ

                            </a>

                        </div>

                    </div>

                </div>

            </div>


            <!-- ELENCO FAQ -->
            <div id="faq-list">

                <% if (al.size() > 0) {%>


                <div class="card shadow-sm">

                    <div class="card-header">

                        <div class="d-flex align-items-center gap-2">

                            <svg class="icon icon-primary" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-list"></use>
                            </svg>

                            <h2 class="h5 mb-0">
                                ELENCO FAQ -
                            </h2>

                            <span class="badge text-bg-primary">
                                <%=al.size()%>
                            </span>

                        </div>

                    </div>


                    <div class="card-body p-4">


                        <div class="accordion" id="accordionExample">


                            <% for (int x = 0; x < al.size(); x++) {

                                    Faq f1 = al.get(x);

                                    String domandavis = f1.getDomanda_mod();

                                    if (domandavis == null || domandavis.trim().isEmpty()) {
                                        domandavis = f1.getDomanda();
                                    }

                                    if (domandavis == null) {
                                        domandavis = "";
                                    }

                                    String risposta = f1.getRisposta();

                                    if (risposta == null) {
                                        risposta = "";
                                    }

                                    String dataDomanda = f1.getDate_ask();

                                    if (dataDomanda == null) {
                                        dataDomanda = "";
                                    }

                                    String dataRisposta = f1.getDate_answer();

                                    if (dataRisposta == null) {
                                        dataRisposta = "";
                                    }

                                    String idFaq = String.valueOf(f1.getIdfaq());

                            %>


                            <div
                                class="accordion-item faq-item"
                                data-faq-search="<%=StringEscapeUtils.escapeHtml4((domandavis + " " + risposta).toLowerCase())%>">


                                <!-- DOMANDA -->
                                <h3
                                    class="accordion-header"
                                    id="heading_<%=x%>">


                                    <button
                                        class="accordion-button collapsed align-items-center gap-3"
                                        type="button"
                                        data-bs-toggle="collapse"
                                        data-bs-target="#collapse_<%=x%>"
                                        aria-expanded="false"
                                        aria-controls="collapse_<%=x%>">

                                        <span class="badge rounded-pill fs-6 px-2 text-bg-light text-primary border flex-shrink-0">
                                            <%=x + 1%>
                                        </span>

                                        <span class="flex-grow-1 text-start fw-semibold">
                                            <%=StringEscapeUtils.escapeHtml4(domandavis)%>
                                        </span>

                                        <span class="d-none d-md-inline-block text-muted small text-nowrap">
                                            <%=StringEscapeUtils.escapeHtml4(dataDomanda)%>
                                        </span>

                                        <% if (f1.getTipo() == 2) { %>
                                        <span class="badge text-uppercase d-none d-md-inline-flex faq-status flex-shrink-0 text-bg-success">
                                            Approvata
                                        </span>
                                        <% } else if (f1.getTipo() == 1) { %>
                                        <span class="badge text-uppercase d-none d-md-inline-flex faq-status flex-shrink-0 text-bg-warning">
                                            In attesa
                                        </span>
                                        <% }%>

                                    </button>

                                </h3>


                                <!-- RISPOSTA -->
                                <div
                                    id="collapse_<%=x%>"
                                    class="accordion-collapse collapse"
                                    aria-labelledby="heading_<%=x%>"
                                    data-bs-parent="#accordionExample">


                                    <div class="accordion-body">


                                        <% if (!risposta.trim().isEmpty()) {%>

                                        <div class="d-flex align-items-start gap-2">

                                            <svg
                                                class="icon icon-sm icon-primary flex-shrink-0 mt-1"
                                                aria-hidden="true">

                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-check"></use>

                                            </svg>


                                            <div class="faq-answer">

                                                <%=StringEscapeUtils.escapeHtml4(risposta).replace("\r\n", "\n").replace("\n", "<br>")%>

                                            </div>

                                        </div>

                                        <% } else { %>

                                        <p class="text-muted fst-italic mb-0">

                                            Nessuna risposta disponibile.

                                        </p>

                                        <% } %>


                                        <!-- AZIONI E STATO (SOLO AMMINISTRATORE) -->
                                        <% if ("1".equals(tipo)) { %>

                                        <div class="d-flex justify-content-between align-items-center flex-wrap gap-3 mt-4 pt-3 border-top">

                                            <small class="text-muted">
                                                <% if (f1.getTipo() == 2) { %>
                                                Approvata in data <%=StringEscapeUtils.escapeHtml4(dataRisposta)%>
                                                <% } else if (f1.getTipo() == 1) { %>
                                                In attesa di risposta
                                                <% } %>
                                            </small>

                                            <div class="d-flex flex-wrap gap-2">

                                                <a
                                                    href="faq_add.jsp?idfaq=<%=StringEscapeUtils.escapeHtml4(idFaq)%>"
                                                    class="btn btn-sm btn-primary"
                                                    data-bs-toggle="tooltip"
                                                    title="Modifica o rispondi alla FAQ"
                                                    data-fancybox
                                                    data-type="iframe">

                                                    <svg class="icon icon-sm icon-white me-1" aria-hidden="true">
                                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-pencil"></use>
                                                    </svg>

                                                    Modifica

                                                </a>

                                                <button
                                                    type="button"
                                                    onclick="return removefaq('<%=StringEscapeUtils.escapeHtml4(idFaq)%>');"
                                                    class="btn btn-sm btn-outline-danger"
                                                    data-bs-toggle="tooltip"
                                                    title="Elimina FAQ">

                                                    <svg class="icon icon-sm icon-danger me-1" aria-hidden="true">
                                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-delete"></use>
                                                    </svg>

                                                    Elimina

                                                </button>

                                            </div>

                                        </div>

                                        <% } %>


                                    </div>

                                </div>


                            </div>


                            <% } %>


                        </div>


                        <!-- MESSAGGIO NESSUN RISULTATO RICERCA -->
                        <div
                            id="noFaqResults"
                            class="alert alert-warning mt-3 d-none"
                            role="alert">

                            <div class="d-flex align-items-center gap-2">

                                <svg class="icon icon-sm" aria-hidden="true">
                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-info-circle"></use>
                                </svg>

                                Nessuna FAQ corrisponde alla ricerca effettuata.

                            </div>

                        </div>


                    </div>

                </div>


                <% } else { %>


                <div class="alert alert-warning" role="alert">

                    <div class="d-flex align-items-center gap-2">

                        <svg class="icon icon-sm" aria-hidden="true">
                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-warning-circle"></use>
                        </svg>

                        <strong>
                            Non è presente alcuna FAQ.
                        </strong>

                    </div>

                </div>


                <% }%>


            </div>


        </main>


        <!-- MODALE CONFERMA ELIMINAZIONE FAQ -->
        <div class="modal fade" id="deleteFaqModal" tabindex="-1" aria-labelledby="deleteFaqModalLabel" aria-hidden="true">
            <div class="modal-dialog modal-dialog-centered">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="deleteFaqModalLabel">Elimina FAQ</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Chiudi"></button>
                    </div>
                    <div class="modal-body">
                        <div class="d-flex align-items-start gap-2">
                            <svg class="icon icon-sm icon-danger flex-shrink-0" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-warning-circle"></use>
                            </svg>
                            <p class="mb-0">Sei sicuro di voler eliminare questa FAQ? L'operazione non è reversibile.</p>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-outline-secondary text-uppercase" data-bs-dismiss="modal">Annulla</button>
                        <button type="button" class="btn btn-danger text-uppercase" id="deleteFaqConfirm">Elimina</button>
                    </div>
                </div>
            </div>
        </div>


        <!-- FOOTER -->
        <%@ include file="Bootstrap2024/index/login/Footer_login.jsp" %>


        <!-- JAVASCRIPT -->
        <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"></script>


        <!-- JQUERY: NECESSARIO PER FANCYBOX -->
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>


        <!-- FANCYBOX -->
        <script src="https://cdnjs.cloudflare.com/ajax/libs/fancybox/3.5.7/jquery.fancybox.min.js"></script>


        <!-- FUNZIONALITÀ PAGINA -->
        <script>

                                            /*
                                             * Identificativo della FAQ in attesa di conferma eliminazione.
                                             */
                                            var pendingDeleteFaqId = null;

                                            /**
                                             * Apre il modal di conferma per l'eliminazione di una FAQ.
                                             */
                                            function removefaq(idfaq) {
                                                pendingDeleteFaqId = idfaq;

                                                var modalElement = document.getElementById("deleteFaqModal");

                                                if (modalElement && typeof bootstrap !== "undefined") {
                                                    bootstrap.Modal.getOrCreateInstance(modalElement).show();
                                                }

                                                return false;
                                            }

                                            /**
                                             * Esegue l'eliminazione dopo la conferma nel modal.
                                             */
                                            function confermaEliminaFaq() {
                                                if (!pendingDeleteFaqId) {
                                                    return;
                                                }

                                                var idfaq = pendingDeleteFaqId;
                                                pendingDeleteFaqId = null;

                                                var modalElement = document.getElementById("deleteFaqModal");

                                                if (modalElement && typeof bootstrap !== "undefined") {
                                                    bootstrap.Modal.getOrCreateInstance(modalElement).hide();
                                                }

                                                fetch("Operazioni?action=deletefaq&idfaq=" + encodeURIComponent(idfaq))
                                                        .then(function (response) {
                                                            return response.text();
                                                        })
                                                        .then(function (result) {
                                                            if (result.trim() === "OK") {
                                                                window.location.href = window.location.pathname + "?esito=okfaqdel";
                                                            } else {
                                                                window.alert("Impossibile eliminare la FAQ.");
                                                            }
                                                        })
                                                        .catch(function () {
                                                            window.alert("Impossibile eliminare la FAQ.");
                                                        });
                                            }

                                            /*
                                             * Chiusura della fancybox e ricarica della pagina dopo il
                                             * salvataggio di una FAQ (messaggio inviato da faq_add.jsp).
                                             */
                                            window.addEventListener("message", function (event) {
                                                if (event.origin !== window.location.origin) {
                                                    return;
                                                }

                                                if (event.data === "faq-saved") {
                                                    if (window.jQuery && jQuery.fancybox) {
                                                        jQuery.fancybox.close();
                                                    }

                                                    window.location.href = window.location.pathname + "?esito=okfaq";
                                                }
                                            });

                                            document.addEventListener("DOMContentLoaded", function () {

                                                /*
                                                 * Rimuove il parametro "esito" dall'URL: l'alert viene mostrato
                                                 * una sola volta e non ricompare ad ogni ricaricamento.
                                                 */
                                                if (window.history && window.history.replaceState) {
                                                    const currentUrl = new URL(window.location.href);

                                                    if (currentUrl.searchParams.has("esito")) {
                                                        currentUrl.searchParams.delete("esito");

                                                        window.history.replaceState(
                                                                {},
                                                                document.title,
                                                                currentUrl.pathname + currentUrl.search + currentUrl.hash
                                                                );
                                                    }
                                                }

                                                /*
                                                 * CONFERMA ELIMINAZIONE FAQ
                                                 */
                                                const deleteFaqConfirm = document.getElementById("deleteFaqConfirm");

                                                if (deleteFaqConfirm) {
                                                    deleteFaqConfirm.addEventListener("click", confermaEliminaFaq);
                                                }

                                                /*
                                                 * RICERCA FAQ
                                                 */
                                                const filterInput = document.getElementById("filter");
                                                const faqItems = document.querySelectorAll(".faq-item");
                                                const noResults = document.getElementById("noFaqResults");

                                                if (filterInput) {
                                                    filterInput.addEventListener("input", function () {
                                                        const searchText = this.value
                                                                .toLowerCase()
                                                                .trim();

                                                        let visibleItems = 0;

                                                        faqItems.forEach(function (item) {
                                                            const question = item.querySelector(".accordion-button");
                                                            const answer = item.querySelector(".faq-answer");

                                                            let text = "";

                                                            if (question) {
                                                                text += question.textContent;
                                                            }

                                                            if (answer) {
                                                                text += " " + answer.textContent;
                                                            }

                                                            const matches = text
                                                                    .toLowerCase()
                                                                    .includes(searchText);

                                                            item.classList.toggle("d-none", !matches);

                                                            if (matches) {
                                                                visibleItems++;
                                                            }
                                                        });

                                                        if (noResults) {
                                                            noResults.classList.toggle(
                                                                    "d-none",
                                                                    !(visibleItems === 0 && searchText !== "")
                                                                    );
                                                        }
                                                    });

                                                    /*
                                                     * PREVENZIONE INVIO FORM CON ENTER
                                                     */
                                                    filterInput.addEventListener("keydown", function (event) {
                                                        if (event.key === "Enter") {
                                                            event.preventDefault();
                                                        }
                                                    });
                                                }

                                                /*
                                                 * TOOLTIP BOOTSTRAP 5
                                                 */
                                                if (typeof bootstrap !== "undefined") {
                                                    const tooltipTriggerList = document.querySelectorAll(
                                                            '[data-bs-toggle="tooltip"]'
                                                            );

                                                    tooltipTriggerList.forEach(function (element) {
                                                        new bootstrap.Tooltip(element);
                                                    });
                                                }

                                                /*
                                                 * FANCYBOX
                                                 */
                                                if (window.jQuery && jQuery.fn.fancybox) {
                                                    jQuery('[data-fancybox]').fancybox({
                                                        iframe: {
                                                            preload: false
                                                        },
                                                        smallBtn: true,
                                                        toolbar: false,
                                                        iframeAttr: {
                                                            scrolling: "auto"
                                                        }
                                                    });
                                                }
                                            });

        </script>


    </body>

</html>
