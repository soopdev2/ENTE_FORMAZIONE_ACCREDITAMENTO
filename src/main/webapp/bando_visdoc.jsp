<%--
    Document   : bando_visdoc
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
<%@page import="rc.soop.action.ActionB"%>
<%@page import="rc.soop.util.Utility"%>
<%@page import="rc.soop.action.Constant"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="org.apache.commons.text.StringEscapeUtils"%>

<%
    if (session.getAttribute("username") == null) {
        Utility.redirect(request, response, "home.jsp");
        return;
    }

    String es = request.getParameter("esito");
    String inte = "";
    String msg = "";
    String esCl = "";

    if (es != null) {
        if (es.equals("ok")) {
            inte = "Operazione completata";
            msg = "Convenzione inviata correttamente.";
        } else if (es.equals("ok1")) {
            inte = "Operazione completata";
            msg = "Convenzione controfirmata da Roma caricata correttamente. E' ora disponibile per la consultazione.";
        } else if (es.equals("ko1")) {
            inte = "Errore durante il caricamento del documento";
            msg = "La convenzione non è stata caricata. Contattare il supporto tecnico alla email yisucal.supporto@microcredito.gov.it.";
        } else if (es.equals("okR")) {
            inte = "Operazione completata con successo";
            msg = "La presentazione della domanda è stata correttamente rigettata.";
        } else if (es.equals("okA")) {
            inte = "Operazione completata con successo";
            msg = "La presentazione della domanda è stata correttamente accettata.";
        } else if (es.equals("koA")) {
            inte = "Errore durante l'approvazione della domanda";
            msg = "Errore durante la fase di accettazione della domanda. Contattare il supporto tecnico alla email yisucal.supporto@microcredito.gov.it.";
        } else if (es.equals("ko2")) {
            inte = "Errore durante il caricamento del documento";
            msg = "La convenzione controfirmata da Roma è stata già caricata.";
        } else if (es.equals("ko3")) {
            inte = "Errore durante il caricamento del documento";
            msg = "Il file della convenzione non ha una estensione corretta.";
        } else {
            es = "";
        }
    } else {
        es = "";
    }

    if (!es.isEmpty()) {
        esCl = es.startsWith("ko") ? "danger" : "success";
    }

    String bandorif = Utility.checkAttribute(session, "bandorif");
    ArrayList<Items> statidomanda = ActionB.query_statodomanda_rc();

    String rqSearch = request.getParameter("search");
    String rqDataDa = StringEscapeUtils.escapeHtml4(request.getParameter("data_da"));
    String rqDataA = StringEscapeUtils.escapeHtml4(request.getParameter("data_a"));
    String rqStato = Utility.getRequestValue(request, "stato");
%>

<!DOCTYPE html>
<html lang="it">
    <head>
        <meta charset="utf-8" />
        <title><%=Constant.nomevisual%></title>
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta content="width=device-width, initial-scale=1" name="viewport" />
        <meta content="" name="description" />
        <meta content="" name="author" />

        <!-- Bootstrap Italia e font del design system -->
        <link rel="stylesheet" href="Bootstrap2024/assets/css/bootstrap-italia.min.css"/>
        <link rel="stylesheet" href="Bootstrap2024/assets/css/global.css"/>
        <link href='https://fonts.googleapis.com/css?family=Titillium+Web' rel='stylesheet'>

        <!-- DataTables integrato con Bootstrap 5 -->
        <link rel="stylesheet" href="https://cdn.datatables.net/1.13.8/css/dataTables.bootstrap5.min.css"/>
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
                            <a class="nav-link" href="bando_repag.jsp"><span>HOME</span></a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link active" href="bando_visdoc.jsp"><span>CONSULTAZIONE</span></a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="faq_1.jsp"><span>FAQ</span></a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>

        <main class="container py-5 flex-grow-1">
            <h2 class="text-uppercase mb-4">Consultazione</h2>
             <p class="text-muted">Consulta le domande presenti</p>

            <% if (!es.isEmpty()) { %>
            <div class="alert alert-<%=esCl%> alert-dismissible fade show" role="alert">
                <svg class="icon icon-sm me-2"><use href="Bootstrap2024/assets/svg/sprites.svg#<%= esCl.equals("danger") ? "it-close-circle" : "it-check-circle"%>"></use></svg>
                <strong><%=inte%></strong><br>
                <%=msg%>
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Chiudi"></button>
            </div>
            <% } %>

            <!-- RICERCA -->
            <div class="card shadow-sm mb-4">
                <div class="card-body p-4">
                    <h3 class="h5 text-uppercase mb-4">
                        <svg class="icon icon-sm icon-primary me-2"><use href="Bootstrap2024/assets/svg/sprites.svg#it-search"></use></svg>
                        Ricerca
                    </h3>

                    <form class="row g-3 align-items-end" name="f1" id="f1" action="bando_visdoc.jsp" method="post" onsubmit="return preparaDate();">
                        <input type="hidden" name="search" id="search" value="<%= rqSearch == null ? "sra1" : StringEscapeUtils.escapeHtml4(rqSearch)%>"/>

                        <div class="col-md-4">
                            <label class="form-label" for="data_da_picker">Domande consegnate da</label>
                            <input type="date" class="form-control" id="data_da_picker">
                            <input type="hidden" name="data_da" id="data_da" value="<%= rqDataDa == null ? "" : rqDataDa%>">
                        </div>

                        <div class="col-md-4">
                            <label class="form-label" for="data_a_picker">Domande consegnate a</label>
                            <input type="date" class="form-control" id="data_a_picker">
                            <input type="hidden" name="data_a" id="data_a" value="<%= rqDataA == null ? "" : rqDataA%>">
                        </div>

                        <div class="col-md-4">
                            <label class="form-label" for="stato">Stato accreditamento</label>
                            <select id="stato" name="stato" class="form-control">
                                <option value="">Tutti</option>
                                <% for (int p = 0; p < statidomanda.size(); p++) {
                                    String sel = rqStato.equals(statidomanda.get(p).getCod()) ? "selected" : "";
                                %>
                                <option <%=sel%> value="<%=statidomanda.get(p).getCod()%>"><%=statidomanda.get(p).getDescrizione().toUpperCase()%></option>
                                <% } %>
                            </select>
                        </div>

                        <div class="col-12 text-end">
                            <button type="submit" class="btn btn-primary text-uppercase">
                                <svg class="icon icon-sm icon-white me-2"><use href="Bootstrap2024/assets/svg/sprites.svg#it-search"></use></svg>
                                Ricerca
                            </button>
                        </div>
                    </form>
                </div>
            </div>

            <% if (rqSearch != null) { %>
            <!-- ELENCO DOMANDE -->
            <div class="card shadow-sm">
                <div class="card-body p-4">
                    <h3 class="h5 text-uppercase mb-4">
                        <svg class="icon icon-sm me-2"><use href="Bootstrap2024/assets/svg/sprites.svg#it-list"></use></svg>
                        Domande
                    </h3>

                    <div class="table-responsive">
                        <table class="table table-striped table-hover" id="sample_0" width="100%">
                            <thead>
                                <tr>
                                    <th>Codice domanda</th>
                                    <th>Ragione sociale</th>
                                    <th>Partita IVA</th>
                                    <th>PEC</th>
                                    <th>Data consegna</th>
                                    <th>Stato accreditamento</th>
                                    <th>Protocollo</th>
                                    <th>Decreto</th>
                                    <th>Azioni</th>
                                </tr>
                            </thead>
                            <tbody></tbody>
                            <tfoot>
                                <tr>
                                    <th><input type="text" class="form-control form-control-sm" placeholder="Filtra"></th>
                                    <th><input type="text" class="form-control form-control-sm" placeholder="Filtra"></th>
                                    <th><input type="text" class="form-control form-control-sm" placeholder="Filtra"></th>
                                    <th><input type="text" class="form-control form-control-sm" placeholder="Filtra"></th>
                                    <th><input type="text" class="form-control form-control-sm" placeholder="Filtra"></th>
                                    <th><input type="text" class="form-control form-control-sm" placeholder="Filtra"></th>
                                    <th><input type="text" class="form-control form-control-sm" placeholder="Filtra"></th>
                                    <th><input type="text" class="form-control form-control-sm" placeholder="Filtra"></th>
                                    <th><input type="text" class="form-control form-control-sm" placeholder="Filtra" disabled></th>
                                </tr>
                            </tfoot>
                        </table>
                    </div>
                </div>
            </div>
            <% } %>
        </main>

        <!-- MODAL CARICA CONVENZIONE CONTROFIRMATA -->
        <form action="Upload?action=simpleConvenzioni" method="POST" enctype="multipart/form-data">
            <div class="modal fade" id="caricadocumento" tabindex="-1" aria-hidden="true">
                <div class="modal-dialog modal-lg">
                    <div class="modal-content">
                        <div class="modal-header">
                            <h4 class="modal-title text-uppercase">Carica convenzione controfirmata</h4>
                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Chiudi"></button>
                        </div>
                        <div class="modal-body">
                            <input type="hidden" name="tipodoc" value="CONROMA"/>
                            <input type="hidden" name="username" id="usernamecaricaconv" value=""/>
                            <input type="hidden" name="data_da" value="<%=StringEscapeUtils.escapeHtml4(request.getParameter("data_da"))%>"/>
                            <input type="hidden" name="data_a" value="<%=StringEscapeUtils.escapeHtml4(request.getParameter("data_a"))%>"/>

                            <div class="mb-3">
                                <label class="form-label" for="fileconv">Seleziona il file da caricare <span class="text-danger">*</span></label>
                                <input type="file" class="form-control" id="fileconv" name="file" required>
                            </div>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-outline-secondary text-uppercase" data-bs-dismiss="modal">Chiudi</button>
                            <button type="submit" class="btn btn-primary text-uppercase">Salva file</button>
                        </div>
                    </div>
                </div>
            </div>
        </form>

        <!-- MODAL RIGETTA DOMANDA -->
        <div class="modal fade" id="scartamodal2" tabindex="-1" aria-hidden="true">
            <div class="modal-dialog modal-lg">
                <div class="modal-content">
                    <form action="Operazioni" method="POST">
                        <div class="modal-header">
                            <h4 class="modal-title text-uppercase">Rigetta domanda <span id="ragsoss2"></span></h4>
                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Chiudi"></button>
                        </div>
                        <div class="modal-body">
                            <input type="hidden" name="data_da" value="<%=StringEscapeUtils.escapeHtml4(request.getParameter("data_da"))%>">
                            <input type="hidden" name="data_a" value="<%=StringEscapeUtils.escapeHtml4(request.getParameter("data_a"))%>">
                            <input type="hidden" name="action" value="rigettaDomanda">
                            <input type="hidden" name="accRif" value="R">
                            <input type="hidden" name="usernameDomanda" id="usernameDomanda2" value="">

                            <div class="mb-3">
                                <label class="form-label" for="motivo">Specificare motivazione <span class="text-danger">*</span></label>
                                <textarea class="form-control" rows="4" id="motivo" name="motivo" required></textarea>
                            </div>

                            <div class="mb-3">
                                <label class="form-label" for="protocollo1">Numero di protocollo <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="protocollo1" name="protocollo" required />
                            </div>

                            <div class="mb-3">
                                <label class="form-label" for="decreto11">Numero determina <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="decreto11" name="decreto" required />
                            </div>

                            <div class="mb-3">
                                <label class="form-label" for="datadecreto11">Data determina <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="datadecreto11" name="datadecreto" required />
                            </div>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-outline-secondary text-uppercase" data-bs-dismiss="modal">Chiudi</button>
                            <button type="submit" class="btn btn-primary text-uppercase" onclick="return ctrlMotivo();">Procedi</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <!-- MODAL ACCETTA DOMANDA -->
        <div class="modal fade" id="accettamodal" tabindex="-1" aria-hidden="true">
            <div class="modal-dialog modal-lg">
                <div class="modal-content">
                    <form action="Operazioni" method="POST">
                        <div class="modal-header">
                            <h4 class="modal-title text-uppercase">Accetta domanda del SA: <span id="ragsoss"></span></h4>
                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Chiudi"></button>
                        </div>
                        <div class="modal-body">
                            <input type="hidden" name="data_da" value="<%=StringEscapeUtils.escapeHtml4(request.getParameter("data_da"))%>">
                            <input type="hidden" name="data_a" value="<%=StringEscapeUtils.escapeHtml4(request.getParameter("data_a"))%>">
                            <input type="hidden" name="action" value="accettaDomanda">
                            <input type="hidden" name="accRif" value="A">
                            <input type="hidden" name="usernameDomanda" id="usernameDomanda1" value="">

                            <div class="mb-3">
                                <label class="form-label" for="protocollo">Numero di protocollo <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="protocollo" name="protocollo" required />
                            </div>

                            <div class="mb-3">
                                <label class="form-label" for="decreto1">Numero determina <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="decreto1" name="decreto" required />
                            </div>

                            <div class="mb-3">
                                <label class="form-label" for="datadecreto1">Data determina <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="datadecreto1" name="datadecreto" required />
                            </div>

                            <div class="mb-3">
                                <label class="form-label" for="note1">Note</label>
                                <textarea class="form-control" rows="4" id="note1" name="note1"></textarea>
                            </div>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-outline-secondary text-uppercase" data-bs-dismiss="modal">Chiudi</button>
                            <button type="submit" class="btn btn-primary text-uppercase" onclick="return ctrlProt();">Procedi</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <!-- Filtri passati al DataTables -->
        <input type="hidden" id="search_input" value="<%= rqSearch == null ? "" : StringEscapeUtils.escapeHtml4(rqSearch)%>">
        <input type="hidden" id="stato_input" value="<%= rqStato%>">
        <input type="hidden" id="bandorif_input" value="<%=bandorif%>">
        <input type="hidden" id="data_da_input" value="<%= rqDataDa == null ? "" : rqDataDa%>">
        <input type="hidden" id="data_a_input" value="<%= rqDataA == null ? "" : rqDataA%>">

        <%@include file="Bootstrap2024/index/login/Footer_login.jsp" %>

        <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
        <script src="https://cdn.datatables.net/1.13.8/js/jquery.dataTables.min.js"></script>
        <script src="https://cdn.datatables.net/1.13.8/js/dataTables.bootstrap5.min.js"></script>
        <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js" type="text/javascript"></script>

        <script type="text/javascript">

            /* Converte yyyy-mm-dd (input date) in dd/mm/yyyy (formato atteso dal backend). */
            function toBackendDate(value) {
                if (!value) {
                    return "";
                }
                var p = value.split("-");
                return p.length === 3 ? p[2] + "/" + p[1] + "/" + p[0] : "";
            }

            /* Converte dd/mm/yyyy in yyyy-mm-dd per l'input date. */
            function toIsoDate(value) {
                if (!value) {
                    return "";
                }
                var p = value.split("/");
                return p.length === 3 ? p[2] + "-" + p[1] + "-" + p[0] : "";
            }

            function preparaDate() {
                var da = document.getElementById("data_da_picker");
                var a = document.getElementById("data_a_picker");
                if (da) {
                    document.getElementById("data_da").value = toBackendDate(da.value);
                }
                if (a) {
                    document.getElementById("data_a").value = toBackendDate(a.value);
                }
                return true;
            }

            function mostraModal(id) {
                var el = document.getElementById(id);
                if (el && typeof bootstrap !== "undefined") {
                    bootstrap.Modal.getOrCreateInstance(el).show();
                }
            }

            function dismiss(id) {
                var el = document.getElementById(id);
                if (el && typeof bootstrap !== "undefined") {
                    bootstrap.Modal.getOrCreateInstance(el).hide();
                }
                return false;
            }

            function setAccettaDomanda(username) {
                document.getElementById("usernameDomanda1").value = username;
                mostraModal("accettamodal");
                return false;
            }

            function setRigettaDomanda(username) {
                document.getElementById("usernameDomanda2").value = username;
                mostraModal("scartamodal2");
                return false;
            }

            function setCaricaDocumento(username) {
                document.getElementById("usernamecaricaconv").value = username;
                mostraModal("caricadocumento");
                return false;
            }

            function ctrlMotivo() {
                var m = document.getElementById("motivo");
                if (!m || m.value.trim() === "") {
                    if (m) {
                        m.focus();
                    }
                    return false;
                }
                return true;
            }

            function ctrlProt() {
                var p = document.getElementById("protocollo");
                if (!p || p.value.trim() === "") {
                    if (p) {
                        p.focus();
                    }
                    return false;
                }
                return true;
            }

            $(document).ready(function () {

                var da = document.getElementById("data_da");
                var a = document.getElementById("data_a");
                if (da && da.value) {
                    document.getElementById("data_da_picker").value = toIsoDate(da.value);
                }
                if (a && a.value) {
                    document.getElementById("data_a_picker").value = toIsoDate(a.value);
                }

                var table = document.getElementById("sample_0");
                if (!table || !$.fn.DataTable) {
                    return;
                }

                $("#sample_0").DataTable({
                    processing: true,
                    ajax: {
                        url: "Query?tipo=1",
                        dataSrc: "aaData",
                        data: function (d) {
                            d.data_da = $("#data_da_input").val();
                            d.data_a = $("#data_a_input").val();
                            d.stato = $("#stato_input").val();
                        }
                    },
                    columns: [
                        { data: 0 },
                        { data: 1 },
                        { data: 2 },
                        { data: 3 },
                        { data: 4 },
                        { data: 5 },
                        { data: 6 },
                        { data: 7 },
                        { data: 8, orderable: false }
                    ],
                    order: [],
                    language: {
                        url: "https://cdn.datatables.net/plug-ins/1.13.8/i18n/it-IT.json"
                    },
                    initComplete: function () {
                        this.api().columns().every(function () {
                            var column = this;
                            $("input", this.footer()).on("keyup change clear", function () {
                                if (column.search() !== this.value) {
                                    column.search(this.value).draw();
                                }
                            });
                        });
                    }
                });
            });

        </script>

    </body>
</html>
