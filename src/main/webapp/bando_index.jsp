<%--
    Document   : bando_index2
    Created on : 28-lug-2017
    Author     : rcosco
--%>

<%@page import="rc.soop.Enum.FirmaEnum"%>
<%@page import="rc.soop.entity.Nazioni_rc"%>
<%@page import="rc.soop.entity.Comuni_rc"%>
<%@page import="rc.soop.db.Db_Bando"%>
<%@page import="rc.soop.entity.UserBando"%>
<%@page import="rc.soop.entity.Items"%>
<%@page import="rc.soop.entity.Prov_rc"%>
<%@page import="rc.soop.entity.Registrazione"%>
<%@page import="java.util.List"%>
<%@page import="rc.soop.entity.Domandecomplete"%>
<%@page import="rc.soop.entity.Docbandi"%>
<%@page import="rc.soop.entity.Docuserbandi"%>
<%@page import="java.util.ArrayList"%>
<%@page import="rc.soop.action.Liste"%>
<%@page import="rc.soop.action.ActionB"%>
<%@page import="rc.soop.action.Constant"%>
<%@page import="rc.soop.util.Utility"%>
<%@page import="org.apache.commons.text.StringEscapeUtils"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    if (session.getAttribute("username") == null) {
        Utility.redirect(request, response, "home.jsp");
        return;
    }

    String bandorif = Utility.checkAttribute(session, "bandorif");
    String username = Utility.checkAttribute(session, "username");

    Db_Bando db = new Db_Bando();
    UserBando ub = db.getUserByUsername(username);

    boolean isAnnullata = ActionB.domandaAnnullata(bandorif, username);
    String descbando = ActionB.getDescrizioneBando(bandorif);
    String scabando = ActionB.getScadenzaBando(bandorif);

    boolean isDomandaPresente = ActionB.isDomandaPresente(bandorif, username);
    boolean statoDomanda = ActionB.getStatoDomanda(username);
    boolean isDocumentoFirmato = ActionB.getDocumentoFirmato(username);

    Docuserbandi documentoFirmato = ActionB.getDocumentoFirmato2(username);

    String inviodomanda_presente = ActionB.getStatoDomandaInviata(username);
    String decretodomanda = ActionB.getDecretoDomandaInviata(username);
    String protocollo = ActionB.getProtocolloDomandaInviata(username);
    String datainvio = ActionB.getDataInvioDomanda(username);

    String es = request.getParameter("esito");
    if (es == null) {
        es = "";
    }

    String inte = "";
    String msg = "";
    String tipoAlertEsito = "success";

    switch (es) {
        case "ok":
            inte = "Operazione completata";
            msg = "Documento caricato con successo. Puoi procedere allo step successivo.";
            break;
        case "ok1":
            inte = "Operazione completata";
            msg = "Documento compilato con successo. Puoi procedere allo step successivo.";
            break;
        case "ok_pdf":
            inte = "Operazione completata";
            msg = "Documento riepilogativo caricato con successo. Puoi procedere allo step successivo.";
            break;
        case "okrem":
            inte = "Operazione completata";
            msg = "Documento eliminato con successo.";
            break;
        case "okrem1":
            inte = "Operazione completata";
            msg = "Dati eliminati con successo.";
            break;
        case "okinvio":
            inte = "Operazione completata";
            msg = "Domanda inviata con successo.";
            break;
        case "okconv":
            inte = "Operazione completata";
            msg = "Convenzione inviata con successo.";
            break;

        case "korem":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Impossibile eliminare il documento, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
            break;
        case "ko_pdf":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Impossibile caricare il documento riepilogativo.";
            break;
        case "ko1":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Impossibile salvare i dati della domanda, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
            break;
        case "ko2":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Impossibile salvare i dati dell'allegato B, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
            break;
        case "koinvio":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Impossibile inviare la domanda, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
            break;
        case "koinviopresente":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Impossibile inviare la domanda in quanto risulta già inviata.";
            break;
        case "kocanc":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Impossibile annullare la domanda, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
            break;
        case "kodop":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Documento già presente. Impossibile caricare documento.";
            break;
        case "koest":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Tipo documento non valido, è stato forzato il link alla pagina.";
            break;
        case "kocarest":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "I documenti convenzione, Modello 1 e Modello 2 devono essere firmati digitalmente e quindi devono avere il formato .p7m.";
            break;
        case "koconv":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Impossibile inviare i dati della convenzione, contattare l'amministratore del sistema. yisucal.supporto@microcredito.gov.it";
            break;
        case "koconv2":
            inte = "Errore";
            tipoAlertEsito = "danger";
            msg = "Impossibile inviare i dati della convenzione, convenzione già inviata.";
            break;
        default:
            es = "";
            break;
    }

    Liste li = new Liste(bandorif, ub.getUsername());

    ArrayList<Docbandi> lid1 = li.getLid1();
    ArrayList<Docbandi> lidCONV = li.getLid2();
    ArrayList<Docuserbandi> lid2 = li.getLidUser();

    Domandecomplete doco = ActionB.isDomandaCompletaConsolidata(bandorif, username);
    boolean mod = true;

    int obbligatori = 0;
    int presenti = 0;

    for (int i = 0; i < lid1.size(); i++) {
        boolean multiplopresente = false;

        for (int j = 0; j < lid2.size(); j++) {
            if (lid2.get(j).getCodicedoc().equals(lid1.get(i).getCodicedoc())) {
                if (lid1.get(i).getObbl().equals("1")) {
                    if (lid1.get(i).getCollegati().equals("1")) {
                        multiplopresente = true;
                    } else {
                        presenti++;
                    }
                }
            }
        }

        if (multiplopresente) {
            presenti++;
        }
    }

    for (int i = 0; i < lid1.size(); i++) {
        if (lid1.get(i).getObbl().equals("1")) {
            obbligatori++;
        }
    }

    int prc = 0;

    if (obbligatori > 0) {
        double perc = ((double) presenti / (double) obbligatori) * 100;
        prc = (int) perc;
        prc = Math.min(prc, 100);
    }

    boolean abilitainvio = prc == 100;

    boolean esisteAllegatoA = ActionB.esisteAllegatoA(username);
    boolean esisteAllegatoB = ActionB.esisteAllegatoB(username);
    boolean esisteAllegatoB1 = ActionB.esisteAllegatoB1(username);

    boolean domandaCompleta = ActionB.verificaDomandaCompleta(username);

    boolean convenzioneinviata = ActionB.verificaInvioConvenzione(username);
    String datainvioconvenzione = ActionB.getDataInvioConvenzione(username);
    String datafirmaroma = ActionB.getDatafirmaConvenzioneROMA(username);

    boolean convenzionefirmataROMA
            = !ActionB.getConvenzioneROMA(username).trim().equals("");

    String tipoSoggetto = ActionB.getTipoSoggetto(username);
    int totali_conv = tipoSoggetto.equals("soggettosingolo") ? 3 : 4;

    Docbandi doc_fase1 = Utility.estraidaLista(lidCONV, "CONV");
    Docbandi doc_fase2 = Utility.estraidaLista(lidCONV, "MOD1");
    Docbandi doc_fase3 = Utility.estraidaLista(lidCONV, "MOD2");
    Docbandi doc_fase4 = Utility.estraidaLista(lidCONV, "MOD3");

    boolean conv_fase1 = doc_fase1 != null
            && ActionB.verPresenzaConvenzioni(username, doc_fase1.getCodicedoc());

    boolean conv_fase2 = doc_fase2 != null
            && ActionB.verPresenzaConvenzioni(username, doc_fase2.getCodicedoc());

    boolean conv_fase3 = doc_fase3 != null
            && ActionB.verPresenzaConvenzioni(username, doc_fase3.getCodicedoc());

    boolean conv_fase4 = doc_fase4 != null
            && ActionB.verPresenzaConvenzioni(username, doc_fase4.getCodicedoc());

    int presenti_conv = 0;
    if (conv_fase1) {
        presenti_conv++;
    }
    if (conv_fase2) {
        presenti_conv++;
    }
    if (conv_fase3) {
        presenti_conv++;
    }
    if (conv_fase4 && totali_conv == 4) {
        presenti_conv++;
    }

    // Percentuale di completamento della convenzione.
    int pctConv = totali_conv > 0
            ? Math.min(100, Math.max(0, presenti_conv * 100 / totali_conv))
            : 0;

    boolean convprontaperinvio
            = ActionB.countDocumentConvenzioni(username) == totali_conv
            && !convenzioneinviata;

    boolean avvisook = ActionB.getPath("pdf.avviso") != null;
    boolean guida2ok = ActionB.getPath("pdf.guidaconvenzione") != null;

    String txts = "Invia domanda";
    String dis = "disabled";
    String btnClass = "btn-danger";
    String datacontent1 = "Impossibile inviare.";

    if (abilitainvio && !isDomandaPresente) {
        if (prc < 100) {
            txts = "Invia domanda (INCOMPLETA)";
            btnClass = "btn-warning";
            datacontent1 = "Occorre allegare tutti i documenti obbligatori.";
        } else if (!isDocumentoFirmato) {
            txts = "Invia domanda";
            btnClass = "btn-danger";
            datacontent1 = "Documento non ancora firmato.";
        } else {
            dis = "";

            if (!mod) {
                abilitainvio = false;
                btnClass = "btn-outline-secondary";
                datacontent1 = "La domanda è stata già inviata.";
            } else {
                btnClass = "btn-success";
                datacontent1 = "La domanda è pronta per l'invio.";
            }
        }
    }
%>

<!DOCTYPE html>
<html lang="it">
    <head>
        <title><%=StringEscapeUtils.escapeHtml4(Constant.nomevisual)%></title>

        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1">

        <meta name="description" content="">
        <meta name="author" content="">

        <link rel="stylesheet"
              href="Bootstrap2024/assets/css/bootstrap-italia.min.css">

        <link rel="stylesheet"
              href="Bootstrap2024/assets/css/global.css">

        <link href="https://fonts.googleapis.com/css?family=Titillium+Web"
              rel="stylesheet">

        <!-- Nessun CSS custom: solo Bootstrap Italia -->

    </head>

    <body class="d-flex flex-column min-vh-100">

        <%@ include file="Bootstrap2024/index/menu/head.jsp" %>
        <%@ include file="Bootstrap2024/index/index_SoggettoAttuatore/Header_soggettoAttuatore.jsp" %>

        <!-- MENU PRINCIPALE (navbar Bootstrap Italia) -->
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
                            <a class="nav-link active" href="bando_index.jsp">
                                <span>HOME</span>
                            </a>
                        </li>

                        <li class="nav-item">
                            <a class="nav-link" href="faq.jsp">
                                <span>FAQ</span>
                            </a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>

        <main class="container py-5 flex-grow-1">

            <!-- TITOLO PAGINA -->
            <div class="mb-4">
                <h2>HOMEPAGE</h2>
                <p class="text-muted mb-0">
                    Gestione della domanda di partecipazione e della convenzione.
                </p>
            </div>

            <!-- MESSAGGIO ESITO OPERAZIONE (alert Bootstrap Italia) -->
            <% if (!es.equals("")) {%>

            <div class="alert alert-<%=tipoAlertEsito%>"
                 role="alert"
                 aria-labelledby="alertEsitoHeading">

                <h2 class="alert-heading" id="alertEsitoHeading">

                    <svg class="icon <%=tipoAlertEsito.equals("success") ? "icon-success" : "icon-danger"%> me-2"
                         aria-hidden="true">
                    <use href="Bootstrap2024/assets/svg/sprites.svg#<%=tipoAlertEsito.equals("success") ? "it-check-circle" : "it-error"%>"></use>
                    </svg>

                    <%=StringEscapeUtils.escapeHtml4(inte)%>
                </h2>

                <p class="mb-0"><%=StringEscapeUtils.escapeHtml4(msg)%></p>

                <button type="button"
                        class="btn-close"
                        data-bs-dismiss="alert"
                        aria-label="Chiudi avviso">
                </button>
            </div>

            <% } %>

            <% if (isAnnullata) { %>

            <!-- DOMANDA ANNULLATA (alert Bootstrap Italia) -->
            <div class="alert alert-danger"
                 role="alert"
                 aria-labelledby="alertAnnullataHeading">

                <h2 class="alert-heading" id="alertAnnullataHeading">

                    <svg class="icon icon-danger me-2" aria-hidden="true">
                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-error"></use>
                    </svg>

                    Attenzione!
                </h2>

                <p class="mb-0">
                    La sua domanda è stata annullata.
                    Nessuna operazione è disponibile.
                </p>
            </div>

            <% } else { %>

            <!-- STATO DOMANDA INVIATA (alert Bootstrap Italia) -->
            <%
                if (!inviodomanda_presente.equals("")) {

                    String alertStato = "info";
                    String testoStato = "Domanda di partecipazione inviata il "
                            + datainvio + ". ";

                    if (inviodomanda_presente.equals("S")) {
                        alertStato = "info";
                        testoStato += "La domanda è in attesa di essere processata.";

                    } else if (inviodomanda_presente.equals("A")) {
                        alertStato = "success";

                        testoStato += "La domanda è stata accettata. Protocollo: "
                                + protocollo + " - Determina: " + decretodomanda;

                        if (convenzionefirmataROMA) {
                            testoStato += " In data " + datafirmaroma
                                    + " è stata controfirmata la convenzione "
                                    + "dall'Ente Nazionale per il Microcredito. "
                                    + "È possibile scaricarla selezionando il "
                                    + "pulsante dedicato sottostante. "
                                    + "A breve riceverà istruzioni per richiedere "
                                    + "l'autorizzazione ad avviare il primo "
                                    + "percorso formativo.";

                        } else if (convenzioneinviata) {
                            testoStato += " La convenzione è stata inviata "
                                    + "all'Ente Nazionale per il Microcredito "
                                    + "in data: " + datainvioconvenzione + ".";
                        }

                    } else if (inviodomanda_presente.equals("R")) {
                        alertStato = "danger";
                        testoStato += "La domanda è stata respinta. Determina: "
                                + decretodomanda;
                    }

                    String iconStato = "it-info-circle";
                    String iconStatoClass = "icon-info";

                    if (inviodomanda_presente.equals("A")) {
                        iconStato = "it-check-circle";
                        iconStatoClass = "icon-success";

                    } else if (inviodomanda_presente.equals("R")) {
                        iconStato = "it-error";
                        iconStatoClass = "icon-danger";
                    }
            %>

            <div class="alert alert-<%=alertStato%>"
                 role="alert"
                 aria-labelledby="alertStatoHeading">

                <h2 class="alert-heading" id="alertStatoHeading">

                    <svg class="icon <%=iconStatoClass%> me-2" aria-hidden="true">
                    <use href="Bootstrap2024/assets/svg/sprites.svg#<%=iconStato%>"></use>
                    </svg>

                    Stato della domanda
                </h2>

                <p class="mb-0"><%=StringEscapeUtils.escapeHtml4(testoStato)%></p>
            </div>

            <% } %>

            <!-- ================================================== -->
            <!-- SEZIONE CONVENZIONE                                -->
            <!-- ================================================== -->

            <% if (statoDomanda) {%>

            <div class="card shadow-sm mb-4" id="card_convenzione">

                <div class="card-header d-flex justify-content-between align-items-center flex-wrap gap-3">

                    <div class="d-flex align-items-center gap-2">

                        <svg class="icon icon-primary" aria-hidden="true">
                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-pencil"></use>
                        </svg>

                        <h2 class="h5 mb-0 text-uppercase">
                            Avanzamento convenzione
                        </h2>
                    </div>

                    <button class="btn btn-outline-primary btn-sm text-uppercase"
                            type="button"
                            data-bs-toggle="collapse"
                            data-bs-target="#sezioneConvenzione"
                            aria-expanded="<%=convenzionefirmataROMA || convenzioneinviata ? "true" : "false"%>"
                            aria-controls="sezioneConvenzione">

                        <svg class="icon icon-sm me-1 icon-primary" aria-hidden="true">
                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-expand"></use>
                        </svg>
                        Dettagli
                    </button>
                </div>

                <div class="collapse <%=convenzionefirmataROMA || convenzioneinviata ? "show" : ""%>"
                     id="sezioneConvenzione">

                    <div class="card-body p-4">

                        <!-- STATISTICHE CONVENZIONE -->
                        <div class="row g-3 mb-4">

                            <!-- COMPLETATI -->
                            <div class="col-12 col-md-4">
                                <div class="card bg-light border-0 h-100">
                                    <div class="card-body p-3">
                                        <p class="text-muted small text-uppercase fw-semibold mb-2">
                                            Completati
                                        </p>
                                        <span class="display-6 fw-bold text-success">
                                            <%=presenti_conv%>
                                        </span>
                                    </div>
                                </div>
                            </div>

                            <!-- DA COMPLETARE -->
                            <div class="col-12 col-md-4">
                                <div class="card bg-light border-0 h-100">
                                    <div class="card-body p-3">
                                        <p class="text-muted small text-uppercase fw-semibold mb-2">
                                            Da completare
                                        </p>
                                        <span class="display-6 fw-bold text-danger">
                                            <%=Math.max(0, totali_conv - presenti_conv)%>
                                        </span>
                                    </div>
                                </div>
                            </div>

                            <!-- AVANZAMENTO CONVENZIONE -->
                            <div class="col-12 col-md-4">
                                <div class="card bg-light border-0 h-100">
                                    <div class="card-body p-3 d-flex flex-column justify-content-center">
                                        <div class="d-flex justify-content-between align-items-center gap-2 mb-3">
                                            <p class="text-muted small text-uppercase fw-semibold mb-0">
                                                Avanzamento
                                            </p>
                                            <span class="h3 fw-bold text-success mb-0 text-nowrap">
                                                <%=pctConv%>%
                                            </span>
                                        </div>

                                        <div class="progress"
                                             role="progressbar"
                                             aria-label="Completamento convenzione"
                                             aria-valuenow="<%=pctConv%>"
                                             aria-valuemin="0"
                                             aria-valuemax="100"
                                             style="height: 12px;">
                                            <div class="progress-bar bg-success"
                                                 style="width: <%=pctConv%>%;"></div>
                                        </div>

                                        <p class="small text-muted mt-2 mb-0">
                                            <%=presenti_conv%> documenti completati su <%=totali_conv%>.
                                        </p>
                                    </div>
                                </div>
                            </div>

                        </div>

                        <!-- ELENCO STEP CONVENZIONE (accordion Bootstrap Italia) -->
                        <div class="accordion" id="accordionConvenzione">

                            <%
                                for (int i = 1; i <= totali_conv; i++) {

                                    String tipol = "";
                                    String titolo = "";
                                    String info = "";

                                    boolean pres = false;

                                    String linkscarica = "";
                                    String linkmodello = "";
                                    String linkupload = "";

                                    Docbandi documentoFase = null;

                                    if (i == 1) {
                                        documentoFase = doc_fase1;
                                        tipol = "CONV";
                                        pres = conv_fase1;

                                    } else if (i == 2) {
                                        documentoFase = doc_fase2;
                                        tipol = "MOD1";
                                        pres = conv_fase2;

                                    } else if (i == 3) {
                                        documentoFase = doc_fase3;
                                        tipol = "MOD2";
                                        pres = conv_fase3;

                                    } else if (i == 4) {
                                        documentoFase = doc_fase4;
                                        tipol = "MOD3";
                                        pres = conv_fase4;
                                    }

                                    if (documentoFase != null) {
                                        titolo = documentoFase.getTitolo();
                                        info = documentoFase.getInfo();
                                    }

                                    if (pres) {
                                        linkscarica = "Download?action=viewFileConvenzioni&codicedoc=" + tipol;

                                    } else if (i == 1) {
                                        if (documentoFase != null
                                                && !documentoFase.getDownload().equals("-")) {
                                            linkmodello = "Download?ctrl=1&action=downconv";
                                        }

                                    } else if (i == 2) {
                                        if (documentoFase != null
                                                && !documentoFase.getDownload().equals("-")) {
                                            linkmodello = "Download?ctrl=2&action=downconv";
                                        }

                                    } else if (i == 3) {
                                        if (documentoFase != null
                                                && !documentoFase.getDownload().equals("-")) {
                                            linkmodello = "Download?ctrl=3&action=downconv";
                                        }
                                    }

                                    linkupload = "bando_updocacc.jsp?tipodoc=" + tipol;
                            %>

                            <div class="accordion-item">

                                <h2 class="accordion-header">

                                    <button class="accordion-button collapsed align-items-center gap-3"
                                            type="button"
                                            data-bs-toggle="collapse"
                                            data-bs-target="#taskcv-<%=i%>"
                                            aria-expanded="false"
                                            aria-controls="taskcv-<%=i%>">

                                        <span class="badge rounded-pill fs-6 px-2 text-bg-light text-primary border flex-shrink-0">
                                            <%=i%>
                                        </span>

                                        <span class="flex-grow-1 text-start fw-semibold">
                                            <%=StringEscapeUtils.escapeHtml4(titolo)%>
                                        </span>

                                        <span class="badge text-uppercase d-none d-md-inline-block flex-shrink-0 <%=pres ? "text-bg-success" : "text-bg-danger"%>">
                                            <%=pres ? "Presente" : "Da caricare"%>
                                        </span>
                                    </button>
                                </h2>

                                <div class="accordion-collapse collapse"
                                     id="taskcv-<%=i%>">

                                    <div class="accordion-body">

                                        <p class="text-muted mb-3">
                                            <%=StringEscapeUtils.escapeHtml4(info)%>
                                        </p>

                                        <div class="d-flex flex-wrap gap-2">

                                            <% if (pres) {%>

                                            <a class="btn btn-outline-primary text-uppercase"
                                               href="<%=linkscarica%>">

                                                <svg class="icon icon-sm me-2 icon-primary" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-download"></use>
                                                </svg>
                                                Scarica documento
                                            </a>

                                            <% } else if (!linkmodello.equals("")) {%>

                                            <a class="btn btn-outline-primary text-uppercase"
                                               href="<%=linkmodello%>">

                                                <svg class="icon icon-sm me-2 icon-primary" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-download"></use>
                                                </svg>
                                                Scarica modello
                                            </a>

                                            <% } %>

                                            <% if (pres && !convenzioneinviata) {%>

                                            <button type="button"
                                                    class="btn btn-outline-danger text-uppercase"
                                                    onclick="return confirmRemConvenzioni('<%=tipol%>');">

                                                <svg class="icon icon-sm me-2 icon-danger" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-delete"></use>
                                                </svg>
                                                Elimina
                                            </button>

                                            <% } else if (!pres) {%>

                                            <a class="btn btn-primary text-uppercase"
                                               href="<%=linkupload%>">

                                                <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use>
                                                </svg>
                                                Carica documento
                                            </a>

                                            <% } %>
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <% } %>
                        </div>

                        <!-- Form nascosto per l'eliminazione di un documento convenzione -->
                        <form name="fremconv"
                              id="fremconv"
                              action="Operazioni?action=eliminaconv"
                              method="post"
                              class="d-none">

                            <input type="hidden" name="tipodoc" value="">
                        </form>

                        <% if (convprontaperinvio) { %>

                        <div class="card border-success mt-4">

                            <div class="card-body p-4">

                                <h3 class="h5 text-success text-uppercase mb-2">
                                    Convenzione pronta per l'invio
                                </h3>

                                <p class="text-muted">
                                    Tutti i documenti richiesti sono stati caricati.
                                    Puoi procedere con l'invio definitivo all'Ente
                                    Nazionale per il Microcredito.
                                </p>

                                <button type="button"
                                        class="btn btn-success w-100 py-3 text-uppercase"
                                        onclick="return confirmSendConvenzione();">

                                    <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-right"></use>
                                    </svg>
                                    Invia convenzione
                                </button>

                                <form name="fsendconv"
                                      id="fsendconv"
                                      action="Operazioni?action=sendConvenzioni"
                                      method="post"
                                      class="d-none">
                                </form>
                            </div>
                        </div>

                        <% } else if (convenzionefirmataROMA) { %>

                        <div class="card border-success mt-4">

                            <div class="card-body p-4">

                                <h3 class="h5 text-success text-uppercase mb-2">
                                    Convenzione controfirmata
                                </h3>

                                <p class="text-muted">
                                    La convenzione è stata controfirmata
                                    dall'Ente Nazionale per il Microcredito.
                                </p>

                                <a target="_blank"
                                   rel="noopener noreferrer"
                                   href="Download?action=docbandoconsConv"
                                   class="btn btn-success w-100 text-uppercase">

                                    <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-download"></use>
                                    </svg>
                                    Scarica convenzione
                                </a>
                            </div>
                        </div>

                        <% } %>

                    </div>
                </div>
            </div>

            <% }%>

            <!-- ================================================== -->
            <!-- SEZIONE DOMANDA                                    -->
            <!-- ================================================== -->

            <div class="card shadow-sm mb-4" id="card_domanda">

                <div class="card-header d-flex justify-content-between align-items-center flex-wrap gap-3">

                    <div class="d-flex align-items-center gap-2">

                        <svg class="icon icon-primary" aria-hidden="true">
                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-folder"></use>
                        </svg>

                        <h2 class="h5 mb-0 text-uppercase">
                            STATO DOMANDA
                        </h2>
                    </div>

                    <span class="d-inline-block" tabindex="0" data-bs-toggle="tooltip" title="Dettagli domanda">
                        <button type="button"
                                class="btn btn-outline-primary btn-sm text-uppercase"
                                data-bs-toggle="collapse"
                                data-bs-target="#sezioneDomanda"
                                aria-expanded="true"
                                aria-controls="sezioneDomanda">
                            <svg class="icon icon-sm me-1 icon-primary" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-expand"></use>
                            </svg>
                        </button>
                    </span>
                </div>

                <div class="collapse show" id="sezioneDomanda">

                    <div class="card-body p-4">

                        <!-- STATISTICHE DOMANDA -->
                        <div class="row g-3 mb-4">

                            <!-- COMPLETATI -->
                            <div class="col-12 col-md-4">
                                <div class="card bg-light border-0 h-100">
                                    <div class="card-body p-3">
                                        <p class="text-muted small text-uppercase fw-semibold mb-2">
                                            Completati
                                        </p>
                                        <span class="display-6 fw-bold text-success">
                                            <%=presenti%>
                                        </span>
                                    </div>
                                </div>
                            </div>

                            <!-- DA COMPLETARE -->
                            <div class="col-12 col-md-4">
                                <div class="card bg-light border-0 h-100">
                                    <div class="card-body p-3">
                                        <p class="text-muted small text-uppercase fw-semibold mb-2">
                                            Da completare
                                        </p>
                                        <span class="display-6 fw-bold text-danger">
                                            <%=Math.max(0, obbligatori - presenti)%>
                                        </span>
                                    </div>
                                </div>
                            </div>

                            <!-- COMPLETAMENTO DOMANDA -->
                            <div class="col-12 col-md-4">
                                <div class="card bg-light border-0 h-100">
                                    <div class="card-body p-3 d-flex flex-column justify-content-center">
                                        <div class="d-flex justify-content-between align-items-center gap-2 mb-3">
                                            <p class="text-muted small text-uppercase fw-semibold mb-0">
                                                Completamento domanda
                                            </p>
                                            <span class="h3 fw-bold text-success mb-0 text-nowrap">
                                                <%=prc%>%
                                            </span>
                                        </div>

                                        <div class="progress"
                                             role="progressbar"
                                             aria-label="Completamento domanda"
                                             aria-valuenow="<%=prc%>"
                                             aria-valuemin="0"
                                             aria-valuemax="100"
                                             style="height: 12px;">
                                            <div class="progress-bar bg-success"
                                                 style="width: <%=prc%>%;"></div>
                                        </div>

                                        <p class="small text-muted mt-2 mb-0">
                                            <%=presenti%> step completati su <%=obbligatori%> obbligatori.
                                        </p>
                                    </div>
                                </div>
                            </div>

                        </div>

                        <!-- ELENCO DOCUMENTI (accordion Bootstrap Italia) -->
                        <div class="accordion" id="accordionDomanda">

                            <%
                                for (int i = 0; i < lid1.size(); i++) {

                                    Docbandi dba = lid1.get(i);

                                    String tipol = "-";
                                    boolean pres = false;

                                    for (int j = 0; j < lid2.size(); j++) {
                                        Docuserbandi docuser = lid2.get(j);

                                        if (docuser.getCodicedoc().equals(dba.getCodicedoc())) {
                                            pres = true;
                                            tipol = docuser.getTipodoc();
                                            break;
                                        }
                                    }

                                    String presString = "NON PRESENTE";

                                    if (pres) {
                                        presString = "PRESENTE";

                                    } else if (!"1".equals(dba.getObbl())) {

                                    } else if ((dba.getCodicedoc().equals("DONLA") && esisteAllegatoA)
                                            || (dba.getCodicedoc().equals("DONLB") && esisteAllegatoB)) {

                                        presString = "IN ATTESA";
                                    }

                                    String badgeClass = presString.equals("PRESENTE")
                                            ? "text-bg-success"
                                            : (presString.equals("IN ATTESA")
                                            ? "text-bg-warning"
                                            : "text-bg-danger");
                            %>

                            <div class="accordion-item">

                                <h2 class="accordion-header">

                                    <button class="accordion-button collapsed align-items-center gap-3"
                                            type="button"
                                            data-bs-toggle="collapse"
                                            data-bs-target="#collapse-<%=i%>"
                                            aria-expanded="false"
                                            aria-controls="collapse-<%=i%>">

                                        <span class="badge rounded-pill fs-6 px-2 text-bg-light text-primary border flex-shrink-0">
                                            <%=i + 1%>
                                        </span>

                                        <span class="flex-grow-1 text-start fw-semibold">
                                            <%=StringEscapeUtils.escapeHtml4(dba.getTitolo())%>
                                        </span>

                                        <span class="badge text-uppercase d-none d-md-inline-block flex-shrink-0 <%=badgeClass%>">
                                            <%=presString%>
                                        </span>
                                    </button>
                                </h2>

                                <div class="accordion-collapse collapse"
                                     id="collapse-<%=i%>">

                                    <div class="accordion-body">

                                        <p class="text-muted mb-3">
                                            <%=StringEscapeUtils.escapeHtml4(dba.getInfo())%>
                                        </p>

                                        <div class="d-flex flex-wrap gap-2">

                                            <%-- DOCUMENTO PRESENTE --%>

                                            <% if (pres && mod) {

                                                    if (!domandaCompleta
                                                            && (dba.getCodicedoc().equals("DONLA")
                                                            || dba.getCodicedoc().equals("DONLB")
                                                            || dba.getCodicedoc().equals("DOCR")
                                                            || dba.getCodicedoc().startsWith("DONL"))) {
                                            %>

                                            <button type="button"
                                                    class="btn btn-primary text-uppercase"
                                                    onclick="return submitfor('f3<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-download"></use>
                                                </svg>
                                                Scarica
                                            </button>

                                            <button type="button"
                                                    class="btn btn-outline-danger text-uppercase"
                                                    onclick="return confirmrem('f4<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-danger" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-delete"></use>
                                                </svg>
                                                Elimina
                                            </button>

                                            <% } else if (dba.getCodicedoc().equals("ALB1")) {%>

                                            <button type="button"
                                                    class="btn btn-secondary text-uppercase"
                                                    onclick="return submitfor('x1<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-primary" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-folder"></use>
                                                </svg>
                                                Visualizza fascicolo
                                            </button>

                                            <% } else {%>

                                            <button type="button"
                                                    class="btn btn-primary text-uppercase"
                                                    onclick="return submitfor('f3<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-download"></use>
                                                </svg>
                                                Scarica
                                            </button>

                                            <% } %>

                                            <% } else if (mod) { %>

                                            <%-- ALLEGATO A --%>

                                            <% if (dba.getCodicedoc().equals("DONLA")) {

                                                    if (esisteAllegatoA) {
                                            %>

                                            <button type="button"
                                                    class="btn btn-outline-danger text-uppercase"
                                                    onclick="return confirmremAllegatoA('f5<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-danger" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-delete"></use>
                                                </svg>
                                                Elimina dati
                                            </button>

                                            <button type="button"
                                                    class="btn btn-success text-uppercase"
                                                    onclick="return submitfor('f1<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-download"></use>
                                                </svg>
                                                Scarica documento
                                            </button>

                                            <button type="button"
                                                    class="btn btn-primary text-uppercase"
                                                    onclick="return submitfor('f2<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use>
                                                </svg>
                                                Carica
                                            </button>

                                            <% } else { %>

                                            <form action="bando_onlinecomp2.jsp"
                                                  method="POST">

                                                <input type="hidden"
                                                       name="allegato_A_B"
                                                       value="A">

                                                <button class="btn btn-primary text-uppercase"
                                                        type="submit">

                                                    <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-pencil"></use>
                                                    </svg>
                                                    Compila allegato A
                                                </button>
                                            </form>

                                            <% } %>

                                            <%-- ALLEGATO B --%>

                                            <% } else if (dba.getCodicedoc().equals("DONLB")) {

                                                if (esisteAllegatoB) {
                                            %>

                                            <button type="button"
                                                    class="btn btn-outline-danger text-uppercase"
                                                    onclick="return confirmremAllegatoB('f6<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-danger" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-delete"></use>
                                                </svg>
                                                Elimina dati
                                            </button>

                                            <button type="button"
                                                    class="btn btn-success text-uppercase"
                                                    onclick="return submitfor('f1<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-download"></use>
                                                </svg>
                                                Scarica documento
                                            </button>

                                            <% if (esisteAllegatoB1) {%>

                                            <button type="button"
                                                    class="btn btn-primary text-uppercase"
                                                    onclick="return submitfor('f2<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use>
                                                </svg>
                                                Carica
                                            </button>

                                            <% } %>

                                            <% } else if (esisteAllegatoA) { %>

                                            <form action="bando_onlinecomp2.jsp"
                                                  method="POST">

                                                <input type="hidden"
                                                       name="allegato_A_B"
                                                       value="B">

                                                <button class="btn btn-primary text-uppercase"
                                                        type="submit">

                                                    <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-pencil"></use>
                                                    </svg>
                                                    Compila allegato B
                                                </button>
                                            </form>

                                            <% }
                                                }

                                                if (!dba.getDownload().equals("-")
                                                        && !dba.getCodicedoc().equals("ALB1")
                                                        && !dba.getCodicedoc().startsWith("DONLA")
                                                        && !dba.getCodicedoc().equals("DONLB")) {
                                            %>

                                            <button type="button"
                                                    class="btn btn-success text-uppercase"
                                                    onclick="return submitfor('f1<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-download"></use>
                                                </svg>
                                                Scarica documento
                                            </button>

                                            <% }

                                                if (!dba.getCodicedoc().equals("DONLA")
                                                        && !dba.getCodicedoc().equals("DONLB")
                                                        && !dba.getCodicedoc().equals("ALB1")) {
                                            %>

                                            <button type="button"
                                                    class="btn btn-primary text-uppercase"
                                                    onclick="return submitfor('f2<%=dba.getCodicedoc()%>');">

                                                <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use>
                                                </svg>
                                                Carica
                                            </button>

                                            <% }
                                                }%>
                                        </div>

                                        <%-- FORM NASCOSTI --%>

                                        <form name="f1<%=dba.getCodicedoc()%>"
                                              id="f1<%=dba.getCodicedoc()%>"
                                              action="Download?action=modellodoc"
                                              method="post"
                                              target="_blank"
                                              class="d-none">

                                            <input type="hidden"
                                                   name="tipodoc"
                                                   value="<%=dba.getCodicedoc()%>">
                                        </form>

                                        <form name="f2<%=dba.getCodicedoc()%>"
                                              id="f2<%=dba.getCodicedoc()%>"
                                              action="bando_updoc.jsp"
                                              method="post"
                                              class="d-none">

                                            <input type="hidden"
                                                   name="tipodoc"
                                                   value="<%=dba.getCodicedoc()%>">
                                        </form>

                                        <form name="f3<%=dba.getCodicedoc()%>"
                                              id="f3<%=dba.getCodicedoc()%>"
                                              action="Download?action=docbando"
                                              method="post"
                                              target="_blank"
                                              class="d-none">

                                            <input type="hidden"
                                                   name="tipodoc"
                                                   value="<%=dba.getCodicedoc()%>">

                                            <input type="hidden"
                                                   name="tipologia"
                                                   value="<%=StringEscapeUtils.escapeHtml4(tipol)%>">
                                        </form>

                                        <form name="f4<%=dba.getCodicedoc()%>"
                                              id="f4<%=dba.getCodicedoc()%>"
                                              action="Operazioni?action=remdoc"
                                              method="post"
                                              class="d-none">

                                            <input type="hidden"
                                                   name="tipodoc"
                                                   value="<%=dba.getCodicedoc()%>">

                                            <input type="hidden"
                                                   name="tipologia"
                                                   value="<%=StringEscapeUtils.escapeHtml4(tipol)%>">
                                        </form>

                                        <form name="f5<%=dba.getCodicedoc()%>"
                                              id="f5<%=dba.getCodicedoc()%>"
                                              action="Operazioni?action=remdatiAllegatoA"
                                              method="post"
                                              class="d-none">
                                        </form>

                                        <form name="f6<%=dba.getCodicedoc()%>"
                                              id="f6<%=dba.getCodicedoc()%>"
                                              action="Operazioni?action=remdatiAllegatoB"
                                              method="post"
                                              class="d-none">
                                        </form>

                                        <form name="x1<%=dba.getCodicedoc()%>"
                                              id="x1<%=dba.getCodicedoc()%>"
                                              action="bando_onlinecomp2.jsp"
                                              method="post"
                                              class="d-none">

                                            <input type="hidden"
                                                   name="allegato_A_B"
                                                   value="C">
                                        </form>

                                    </div>
                                </div>
                            </div>

                            <% } %>
                        </div>

                        <!-- ================================================== -->
                        <!-- DOCUMENTO RIEPILOGATIVO E FIRMA                    -->
                        <!-- ================================================== -->

                        <div class="mt-4">

                            <div class="row g-4 align-items-start">

                                <div class="col-12 col-lg-12">

                                    <% if (prc == 100 && documentoFirmato == null) {%>

                                    <div class="card shadow-sm h-100">

                                        <div class="card-body p-4">

                                            <h3 class="card-title h5 text-primary text-uppercase mb-2">
                                                Documento riepilogativo
                                            </h3>

                                            <p class="mb-3">
                                                Prima di procedere, verifica che
                                                tutti i dati siano corretti nel
                                                documento riepilogativo.
                                            </p>

                                            <form action="Download?action=zipdomanda"
                                                  method="post"
                                                  target="_blank"
                                                  id="formPreview"
                                                  class="mb-3">

                                                <input type="hidden"
                                                       name="userdoc"
                                                       value="<%=StringEscapeUtils.escapeHtml4(username)%>">

                                                <button type="submit"
                                                        class="btn btn-outline-primary text-uppercase"
                                                        onclick="abilitazioneCheckbox();">

                                                    <svg class="icon icon-sm me-2 icon-primary" aria-hidden="true">
                                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-password-visible"></use>
                                                    </svg>
                                                    Visualizza anteprima riepilogo
                                                </button>
                                            </form>

                                            <div id="sectionConferma"
                                                 class="opacity-50 pe-none">

                                                <div class="form-check mb-3">

                                                    <input class="form-check-input"
                                                           type="checkbox"
                                                           id="checkPresaVisione"
                                                           onchange="toggleFinalStep();">

                                                    <label class="form-check-label"
                                                           for="checkPresaVisione">

                                                        <strong>Dichiaro di aver preso visione</strong>
                                                        del documento e che i dati
                                                        contenuti sono corretti.
                                                    </label>
                                                </div>

                                                <form action="Download?action=uploadPDF"
                                                      method="POST"
                                                      id="formUploadFinale">

                                                    <input type="hidden"
                                                           name="userdoc"
                                                           value="<%=StringEscapeUtils.escapeHtml4(username)%>">

                                                    <button type="button"
                                                            id="btnProcedi"
                                                            class="btn btn-success w-100 text-uppercase"
                                                            disabled
                                                            onclick="inviaCaricamento();">

                                                        <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use>
                                                        </svg>
                                                        Carica il PDF
                                                    </button>
                                                </form>
                                            </div>
                                        </div>
                                    </div>

                                    <% } else if (prc == 100
                                            && documentoFirmato != null
                                            && !isDocumentoFirmato
                                            && documentoFirmato.getStato_firma().equals("0")
                                            && documentoFirmato.getTipo_firma().equals(FirmaEnum.DA_FIRMARE)) {
                                    %>

                                    <div class="card shadow-sm h-100">

                                        <div class="card-body p-4">

                                            <h3 class="card-title h5 text-primary text-uppercase mb-2">
                                                Firma del documento
                                            </h3>

                                            <p>
                                                Il documento riepilogativo è pronto.
                                                È necessario caricare il PDF firmato.
                                            </p>

                                            <form action="Download?action=uploadPdfFirmato"
                                                  method="post"
                                                  target="_blank">

                                                <input type="hidden"
                                                       name="userdoc"
                                                       value="<%=StringEscapeUtils.escapeHtml4(username)%>">

                                                <button type="submit"
                                                        class="btn btn-primary w-100 text-uppercase">

                                                    <svg class="icon icon-sm me-2 icon-white" aria-hidden="true">
                                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use>
                                                    </svg>
                                                    Carica PDF firmato
                                                </button>
                                            </form>
                                        </div>
                                    </div>

                                    <% } else { %>

                                    <div class="alert alert-info"
                                         role="alert"
                                         aria-labelledby="alertRiepilogoHeading">

                                        <h2 class="alert-heading" id="alertRiepilogoHeading">

                                            <svg class="icon icon-info me-2" aria-hidden="true">
                                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-info-circle"></use>
                                            </svg>

                                            Documento riepilogativo non disponibile
                                        </h2>

                                        <p class="mb-0">
                                            Completa tutti gli step richiesti
                                            per procedere.
                                        </p>
                                    </div>

                                    <% } %>

                                </div>



                            </div>
                        </div>

                    </div>
                </div>
            </div>

            <!-- ================================================== -->
            <!-- INVIO DOMANDA                                      -->
            <!-- ================================================== -->

            <%
                boolean firmaValida = false;

                if (documentoFirmato != null) {

                    firmaValida
                            = (documentoFirmato.getTipo_firma().equals(FirmaEnum.FIRMATO)
                            && documentoFirmato.getStato_firma().equals("2"))
                            || (documentoFirmato.getTipo_firma().equals(FirmaEnum.FIRMATO_SPID)
                            && documentoFirmato.getStato_firma().equals("1"));
                }

                boolean mostraInvio
                        = abilitainvio
                        && !isDomandaPresente
                        && isDocumentoFirmato
                        && (firmaValida);
            %>

            <% if (mostraInvio) {%>

            <div class="card border-success shadow-sm mb-4">

                <div class="card-body p-4">

                    <div class="row align-items-center g-4">

                        <div class="col-12 col-lg-8">

                            <h2 class="h4 text-primary text-uppercase mb-2">

                                <svg class="icon icon-sm me-2 icon-success" aria-hidden="true">
                                <use href="Bootstrap2024/assets/svg/sprites.svg#it-check-circle"></use>
                                </svg>
                                Invio della domanda
                            </h2>

                            <p class="text-muted mb-0">
                                Verifica che tutti i documenti siano corretti.
                                Dopo l'invio non sarà più possibile modificare
                                la domanda.
                            </p>
                        </div>

                        <div class="col-12 col-lg-4">

                            <form role="form"
                                  name="fsend"
                                  id="fsend"
                                  action="Operazioni?action=inviadomanda"
                                  method="post"
                                  onsubmit="return confirmsend();">

                                <button type="submit"
                                        <%=dis%>
                                        class="btn <%=btnClass%> w-100 py-3"
                                        data-bs-toggle="tooltip"
                                        data-bs-placement="top"
                                        title="<%=StringEscapeUtils.escapeHtml4(datacontent1)%>">

                                    <svg class="icon icon-white" aria-hidden="true">
                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-right"></use>
                                    </svg>

                                    <span class="text-uppercase">
                                        <%=txts%>
                                    </span>
                                </button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>

            <% }%>

            <!-- ================================================== -->
            <!-- INFORMAZIONI BANDO                                 -->
            <!-- ================================================== -->

            <div class="card shadow-sm mb-4">

                <div class="card-header">

                    <div class="d-flex align-items-center gap-2">

                        <svg class="icon icon-primary" aria-hidden="true">
                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-info-circle"></use>
                        </svg>

                        <h2 class="h5 mb-0 text-uppercase">Informazioni bando</h2>
                    </div>
                </div>

                <div class="card-body p-4">

                    <p class="mb-3">
                        <span class="badge text-bg-success text-uppercase">
                            Bando attivo
                        </span>
                    </p>

                    <p>
                        <strong class="text-primary text-uppercase small">Nome bando</strong><br>
                        <%=StringEscapeUtils.escapeHtml4(descbando)%>
                    </p>

                    <p class="mb-0">
                        <strong class="text-primary">
                            Per la scadenza del bando, consultare il sito
                            dell'Ente Nazionale per il Microcredito.
                        </strong>
                        <br>

                        <a href="https://www.microcredito.gov.it/gare-e-bandi-in-corso.html"
                           target="_blank"
                           rel="noopener noreferrer">

                            https://www.microcredito.gov.it/gare-e-bandi-in-corso.html
                        </a>
                    </p>
                </div>

                <div class="card-footer d-flex flex-wrap gap-2">

                    <% if (avvisook) { %>

                    <a class="btn btn-primary text-uppercase"
                       href="Download?action=avviso"
                       target="_blank">

                        <svg class="icon icon-white" aria-hidden="true">
                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-file-pdf"></use>
                        </svg>
                        Scarica avviso
                    </a>

                    <% } %>

                    <% if (guida2ok) { %>

                    <a class="btn btn-primary text-uppercase"
                       href="Download?action=guidaConvenzioni"
                       target="_blank">

                        <svg class="icon icon-white" aria-hidden="true">
                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-file-pdf"></use>
                        </svg>
                        Guida alla firma della convenzione
                    </a>

                    <% } %>
                </div>
            </div>

            <% }%>

        </main>

        <!-- ====================================================== -->
        <!-- MODALI DI CONFERMA (Bootstrap Italia)                  -->
        <!-- ====================================================== -->

        <!-- INVIO CONVENZIONE -->
        <div class="modal fade"
             id="inviaConvenzioni"
             tabindex="-1"
             aria-labelledby="inviaConvenzioniLabel"
             aria-hidden="true"
             data-bs-backdrop="static"
             data-bs-keyboard="false">

            <div class="modal-dialog modal-dialog-centered modal-lg">

                <div class="modal-content">

                    <div class="modal-header">

                        <h2 class="modal-title h5" id="inviaConvenzioniLabel">
                            Conferma invio convenzione
                        </h2>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                        </button>
                    </div>

                    <div class="modal-body">

                        <p>
                            Sei sicuro di voler inviare i documenti
                            all'Ente Microcredito?
                        </p>

                        <p class="fw-bold text-danger mb-0">
                            L'operazione non potrà più essere annullata.
                        </p>
                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-success text-uppercase"
                                id="inviaConvenzioniConferma">

                            <svg class="icon icon-white" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-check"></use>
                            </svg>
                            Sì, invia
                        </button>

                        <button type="button"
                                class="btn btn-outline-secondary text-uppercase"
                                data-bs-dismiss="modal">
                            No, torna indietro
                        </button>
                    </div>
                </div>
            </div>
        </div>

        <!-- ELIMINAZIONE DOCUMENTO CONVENZIONE -->
        <div class="modal fade"
             id="confirmRemConvenzioni"
             tabindex="-1"
             aria-labelledby="confirmRemConvenzioniLabel"
             aria-hidden="true"
             data-bs-backdrop="static">

            <div class="modal-dialog modal-dialog-centered modal-lg">

                <div class="modal-content">

                    <div class="modal-header">

                        <h2 class="modal-title h5" id="confirmRemConvenzioniLabel">
                            Conferma eliminazione documento
                        </h2>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                        </button>
                    </div>

                    <div class="modal-body">

                        <p>
                            Sei sicuro di voler eliminare il documento selezionato?
                        </p>

                        <p class="fw-bold text-danger mb-0">
                            L'operazione non potrà più essere annullata
                            e sarà necessario caricare nuovamente il documento.
                        </p>
                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-danger text-uppercase"
                                id="confirmRemConvenzionisi">

                            <svg class="icon icon-white" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-delete"></use>
                            </svg>
                            Sì, elimina
                        </button>

                        <button type="button"
                                class="btn btn-outline-secondary text-uppercase"
                                data-bs-dismiss="modal">
                            Annulla
                        </button>
                    </div>
                </div>
            </div>
        </div>

        <!-- ELIMINAZIONE DOCUMENTO DOMANDA -->
        <div class="modal fade"
             id="confirmrem"
             tabindex="-1"
             aria-labelledby="confirmremLabel"
             aria-hidden="true"
             data-bs-backdrop="static">

            <div class="modal-dialog modal-dialog-centered modal-lg">

                <div class="modal-content">

                    <div class="modal-header">

                        <h2 class="modal-title h5" id="confirmremLabel">
                            Conferma eliminazione documento
                        </h2>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                        </button>
                    </div>

                    <div class="modal-body">

                        <p>Sei sicuro di voler eliminare il documento selezionato?</p>

                        <p class="fw-bold text-danger mb-0">
                            L'operazione non potrà più essere annullata
                            e sarà necessario caricare nuovamente il documento.
                        </p>
                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-danger text-uppercase"
                                id="confirmremsi">

                            <svg class="icon icon-white" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-delete"></use>
                            </svg>
                            Sì, elimina
                        </button>

                        <button type="button"
                                class="btn btn-outline-secondary text-uppercase"
                                data-bs-dismiss="modal">
                            Annulla
                        </button>
                    </div>
                </div>
            </div>
        </div>

        <!-- ELIMINAZIONE ALLEGATO A -->
        <div class="modal fade"
             id="confirmremAllegatoA"
             tabindex="-1"
             aria-labelledby="confirmremAllegatoALabel"
             aria-hidden="true"
             data-bs-backdrop="static">

            <div class="modal-dialog modal-dialog-centered modal-lg">

                <div class="modal-content">

                    <div class="modal-header">

                        <h2 class="modal-title h5" id="confirmremAllegatoALabel">
                            Conferma eliminazione dati
                        </h2>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                        </button>
                    </div>

                    <div class="modal-body">

                        <p>Sei sicuro di voler eliminare i dati inseriti?</p>

                        <p class="fw-bold text-danger mb-0">
                            L'operazione non potrà più essere annullata.
                            Sarà necessario reinserire i dati degli allegati
                            A, B e B1, in quanto i dati inseriti in questa fase
                            sono propedeutici per gli allegati indicati.
                        </p>
                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-danger text-uppercase"
                                id="confirmremsiAllegatoA">

                            Sì, elimina
                        </button>

                        <button type="button"
                                class="btn btn-outline-secondary text-uppercase"
                                data-bs-dismiss="modal">
                            Annulla
                        </button>
                    </div>
                </div>
            </div>
        </div>

        <!-- ELIMINAZIONE ALLEGATO B -->
        <div class="modal fade"
             id="confirmremAllegatoB"
             tabindex="-1"
             aria-labelledby="confirmremAllegatoBLabel"
             aria-hidden="true"
             data-bs-backdrop="static">

            <div class="modal-dialog modal-dialog-centered modal-lg">

                <div class="modal-content">

                    <div class="modal-header">

                        <h2 class="modal-title h5" id="confirmremAllegatoBLabel">
                            Conferma eliminazione dati
                        </h2>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                        </button>
                    </div>

                    <div class="modal-body">

                        <p>Sei sicuro di voler eliminare i dati inseriti?</p>

                        <p class="fw-bold text-danger mb-0">
                            L'operazione non potrà più essere annullata.
                            Sarà necessario reinserire i dati degli allegati
                            B e B1.
                        </p>
                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-danger text-uppercase"
                                id="confirmremsiAllegatoB">

                            Sì, elimina
                        </button>

                        <button type="button"
                                class="btn btn-outline-secondary text-uppercase"
                                data-bs-dismiss="modal">
                            Annulla
                        </button>
                    </div>
                </div>
            </div>
        </div>

        <!-- CONFERMA CARICAMENTO PDF RIEPILOGATIVO -->
        <div class="modal fade"
             id="confirmUploadPdf"
             tabindex="-1"
             aria-labelledby="confirmUploadPdfLabel"
             aria-hidden="true"
             data-bs-backdrop="static">

            <div class="modal-dialog modal-dialog-centered">

                <div class="modal-content">

                    <div class="modal-header">

                        <h2 class="modal-title h5" id="confirmUploadPdfLabel">
                            Conferma caricamento
                        </h2>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                        </button>
                    </div>

                    <div class="modal-body">

                        <p>
                            Sei sicuro di voler procedere con il caricamento?
                        </p>

                        <p class="fw-bold text-danger mb-0">
                            Dopo questa operazione non potrai più modificare i dati.
                        </p>
                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-success text-uppercase"
                                id="confirmUploadPdfSi">

                            <svg class="icon icon-white" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use>
                            </svg>
                            Sì, carica
                        </button>

                        <button type="button"
                                class="btn btn-outline-secondary text-uppercase"
                                data-bs-dismiss="modal">
                            Annulla
                        </button>
                    </div>
                </div>
            </div>
        </div>

        <!-- CONFERMA INVIO DOMANDA -->
        <div class="modal fade"
             id="confirmsend"
             tabindex="-1"
             aria-labelledby="confirmsendLabel"
             aria-hidden="true"
             data-bs-backdrop="static">

            <div class="modal-dialog modal-dialog-centered">

                <div class="modal-content">

                    <div class="modal-header">

                        <h2 class="modal-title h5" id="confirmsendLabel">
                            Conferma invio domanda
                        </h2>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                        </button>
                    </div>

                    <div class="modal-body">

                        <p>Sei sicuro di voler procedere con l'invio?</p>

                        <p class="fw-bold text-danger mb-0">
                            L'operazione non potrà più essere annullata.
                        </p>
                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-success text-uppercase"
                                id="confirmsendSi">

                            <svg class="icon icon-white" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#it-arrow-right"></use>
                            </svg>
                            Sì, invia domanda
                        </button>

                        <button type="button"
                                class="btn btn-outline-secondary text-uppercase"
                                data-bs-dismiss="modal">
                            Annulla
                        </button>
                    </div>
                </div>
            </div>
        </div>

        <!-- MESSAGGIO DI ERRORE -->
        <div class="modal fade"
             id="errorlarge"
             tabindex="-1"
             aria-labelledby="errorlargeLabel"
             aria-hidden="true">

            <div class="modal-dialog modal-dialog-centered modal-lg">

                <div class="modal-content">

                    <div class="modal-header">

                        <h2 class="modal-title h5 text-danger" id="errorlargeLabel">
                            Messaggio di errore
                        </h2>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"
                                aria-label="Chiudi">
                        </button>
                    </div>

                    <div class="modal-body" id="errorlargetext">
                        Si è verificato un errore.
                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-primary text-uppercase"
                                data-bs-dismiss="modal">
                            Chiudi
                        </button>
                    </div>
                </div>
            </div>
        </div>

        <!-- FOOTER -->
        <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>

        <!-- ====================================================== -->
        <!-- JAVASCRIPT                                             -->
        <!-- ====================================================== -->

        <!-- Bootstrap Italia: unico framework JS (comprende Bootstrap 5 e Popper) -->
        <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"></script>

        <!-- Funzioni della pagina (già in utility.js / bando_index.js,
             ora inline: nessuna dipendenza da Metronic) -->
        <script>
                                      var remTargetForm = null;
                                      var remAllegatoAForm = 'f5DONLA';
                                      var remAllegatoBForm = 'f6DONLB';
                                      var remConvDoc = null;

                                      /**
                                       * Apre una modale Bootstrap Italia.
                                       */
                                      function openModal(id) {
                                          var el = document.getElementById(id);
                                          if (el) {
                                              bootstrap.Modal.getOrCreateInstance(el).show();
                                          }
                                      }

                                      /**
                                       * Chiude una modale Bootstrap Italia.
                                       */
                                      function closeModal(id) {
                                          var el = document.getElementById(id);
                                          if (el) {
                                              bootstrap.Modal.getOrCreateInstance(el).hide();
                                          }
                                      }

                                      /**
                                       * Mostra il messaggio di errore nella modale dedicata.
                                       */
                                      function showError(msg) {
                                          var el = document.getElementById('errorlargetext');
                                          if (el) {
                                              el.textContent = msg;
                                          }
                                          openModal('errorlarge');
                                      }

                                      /**
                                       * Invia il form individuato per id oppure per nome.
                                       */
                                      function submitfor(formName) {
                                          var f = document.getElementById(formName) || document.forms[formName];
                                          if (f) {
                                              f.submit();
                                          } else {
                                              showError('Operazione non disponibile: form "' + formName + '" non trovato.');
                                          }
                                          return false;
                                      }

                                      /**
                                       * Eliminazione documento della domanda.
                                       */
                                      function confirmrem(formName) {
                                          remTargetForm = formName;
                                          openModal('confirmrem');
                                          return false;
                                      }

                                      /**
                                       * Eliminazione dei dati dell'allegato A.
                                       */
                                      function confirmremAllegatoA(formName) {
                                          remAllegatoAForm = formName;
                                          openModal('confirmremAllegatoA');
                                          return false;
                                      }

                                      /**
                                       * Eliminazione dei dati dell'allegato B.
                                       */
                                      function confirmremAllegatoB(formName) {
                                          remAllegatoBForm = formName;
                                          openModal('confirmremAllegatoB');
                                          return false;
                                      }

                                      /**
                                       * Eliminazione di un documento della convenzione.
                                       */
                                      function confirmRemConvenzioni(tipodoc) {
                                          remConvDoc = tipodoc;
                                          openModal('confirmRemConvenzioni');
                                          return false;
                                      }

                                      /**
                                       * Invio della convenzione.
                                       */
                                      function confirmSendConvenzione() {
                                          openModal('inviaConvenzioni');
                                          return false;
                                      }

                                      /**
                                       * Invio della domanda.
                                       */
                                      function confirmsend() {
                                          openModal('confirmsend');
                                          return false;
                                      }

                                      /**
                                       * Invio effettivo della domanda dopo la conferma.
                                       */
                                      function controlladataBando() {
                                          submitfor('fsend');
                                          return false;
                                      }

                                      /**
                                       * Abilita la dichiarazione di presa visione
                                       * dopo aver richiesto l'anteprima del documento.
                                       */
                                      function abilitazioneCheckbox() {
                                          var section = document.getElementById('sectionConferma');
                                          if (section) {
                                              section.classList.remove('opacity-50', 'pe-none');
                                          }
                                      }

                                      /**
                                       * Abilita il pulsante di caricamento del PDF riepilogativo.
                                       */
                                      function toggleFinalStep() {
                                          var checkbox = document.getElementById('checkPresaVisione');
                                          var button = document.getElementById('btnProcedi');
                                          if (checkbox && button) {
                                              button.disabled = !checkbox.checked;
                                          }
                                      }

                                      /**
                                       * Apre la conferma di caricamento del PDF riepilogativo.
                                       */
                                      function inviaCaricamento() {
                                          var checkbox = document.getElementById('checkPresaVisione');
                                          if (!checkbox || !checkbox.checked) {
                                              return false;
                                          }
                                          openModal('confirmUploadPdf');
                                          return false;
                                      }

                                      /**
                                       * Collega i pulsanti di conferma delle modali e inizializza
                                       * i tooltip di Bootstrap Italia.
                                       */
                                      document.addEventListener('DOMContentLoaded', function () {

                                          function on(id, handler) {
                                              var el = document.getElementById(id);
                                              if (el) {
                                                  el.addEventListener('click', handler);
                                              }
                                          }

                                          on('confirmremsi', function () {
                                              closeModal('confirmrem');
                                              if (remTargetForm) {
                                                  submitfor(remTargetForm);
                                              }
                                          });

                                          on('confirmremsiAllegatoA', function () {
                                              closeModal('confirmremAllegatoA');
                                              submitfor(remAllegatoAForm);
                                          });

                                          on('confirmremsiAllegatoB', function () {
                                              closeModal('confirmremAllegatoB');
                                              submitfor(remAllegatoBForm);
                                          });

                                          on('confirmRemConvenzionisi', function () {
                                              closeModal('confirmRemConvenzioni');
                                              var f = document.getElementById('fremconv');
                                              if (f && remConvDoc) {
                                                  f.elements['tipodoc'].value = remConvDoc;
                                                  f.submit();
                                              }
                                          });

                                          on('inviaConvenzioniConferma', function () {
                                              closeModal('inviaConvenzioni');
                                              submitfor('fsendconv');
                                          });

                                          on('confirmsendSi', function () {
                                              closeModal('confirmsend');
                                              controlladataBando();
                                          });

                                          on('confirmUploadPdfSi', function () {
                                              closeModal('confirmUploadPdf');
                                              var f = document.getElementById('formUploadFinale');
                                              if (f) {
                                                  f.submit();
                                              }
                                          });

                                          var tooltipElements = document.querySelectorAll('[data-bs-toggle="tooltip"]');

                                          tooltipElements.forEach(function (element) {
                                              new bootstrap.Tooltip(element);
                                          });
                                      });
        </script>

    </body>
</html>