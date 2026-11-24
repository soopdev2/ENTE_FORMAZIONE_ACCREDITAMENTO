<%@ page language="java" pageEncoding="UTF-8"%>
<%@page import="rc.soop.action.Constant"%>
<%@page import="rc.soop.entity.Faq"%>
<%@page import="java.util.List"%>
<%@page import="org.apache.commons.lang3.RandomStringUtils"%>
<%@page import="org.apache.commons.text.RandomStringGenerator"%>
<%@page import="rc.soop.entity.Domandecomplete"%>
<%@page import="rc.soop.entity.Docbandi"%>
<%@page import="rc.soop.entity.Docuserbandi"%>
<%@page import="java.util.ArrayList"%>
<%@page import="rc.soop.action.Liste"%>
<%@page import="rc.soop.action.ActionB"%>
<%@page import="rc.soop.util.Utility"%>
<%@page import="org.apache.commons.text.StringEscapeUtils"%>

<!DOCTYPE html>

<%
    if (session.getAttribute("username") == null) {
        Utility.redirect(request, response, "home.jsp");
    } else {
%>

<html lang="it">

    <head>

        <meta charset="utf-8">

        <title><%=Constant.nomevisual%></title>

        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <meta name="description" content="Gestione FAQ">
        <meta name="author" content="">

        <!-- Bootstrap Italia (unico framework CSS) -->
        <link rel="stylesheet" href="Bootstrap2024/assets/css/bootstrap-italia.min.css">

        <!-- CSS custom consentito -->
        <link rel="stylesheet" href="Bootstrap2024/assets/css/global.css">

        <!-- Font del design system -->
        <link href="https://fonts.googleapis.com/css?family=Titillium+Web" rel="stylesheet">

        <%
            String username = Utility.checkAttribute(session, "username");
            String tipo = Utility.checkAttribute(session, "tipo");

            String idfaq = request.getParameter("idfaq");

            if (idfaq == null) {
                idfaq = "";
            } else {
                idfaq = idfaq.replaceAll("'", "''");
            }

            Faq f1 = null;

            String actionform = "addfaq";
            String domanda = "";
            String risposta = "";
            String testobottone = "Aggiungi";
            String titoloPagina = "Nuova FAQ";
            String iconaPagina = "it-plus-circle";

            if (!idfaq.equals("")) {
                f1 = ActionB.getFAQ(idfaq);

                if (f1 != null) {
                    domanda = f1.getDomanda_mod() == null ? "" : f1.getDomanda_mod();
                    risposta = f1.getRisposta() == null ? "" : f1.getRisposta();
                    actionform = "editfaq";
                    testobottone = "Salva modifiche";
                    titoloPagina = "Modifica FAQ";
                    iconaPagina = "it-pencil";
                }
            }

            String es = request.getParameter("esito");
            String msg = "";
            String inte = "";

            if (es == null) {
                es = "";
            } else if (es.equals("ko")) {
                inte = "Errore";
                msg = "Impossibile salvare i dati della FAQ, contattare il supporto.";
            }
        %>

    </head>

    <body class="bg-light">

        <div class="container py-4">

            <% if (!es.equals("")) { %>

            <div class="alert alert-danger" role="alert">
                <div class="d-flex align-items-start gap-2">
                    <svg class="icon icon-sm flex-shrink-0" aria-hidden="true">
                        <use href="Bootstrap2024/assets/svg/sprites.svg#it-error"></use>
                    </svg>
                    <div>
                        <strong><%=StringEscapeUtils.escapeHtml4(inte)%></strong>
                        <%=StringEscapeUtils.escapeHtml4(msg)%>
                    </div>
                </div>
            </div>

            <% } %>

            <div class="card shadow-sm">

                <div class="card-body p-4">

                    <div class="d-flex align-items-center gap-2 mb-4">
                        <svg class="icon icon-primary" aria-hidden="true">
                            <use href="Bootstrap2024/assets/svg/sprites.svg#<%=iconaPagina%>"></use>
                        </svg>
                        <h2 class="h5 text-uppercase mb-0">
                            <%=titoloPagina%>
                        </h2>
                    </div>

                    <form method="POST" action="Operazioni?action=<%=actionform%>">

                        <% if (tipo.equals("1") && f1 == null) { %>

                        <div class="alert alert-warning" role="alert">
                            <div class="d-flex align-items-start gap-2">
                                <div>
                                    <strong>Attenzione!</strong>
                                    La FAQ che stai inserendo verrà resa pubblica immediatamente.
                                </div>
                            </div>
                        </div>

                        <% } %>

                        <div class="mb-4">
                            <label class="form-label fw-semibold" for="titolo">Domanda</label>
                            <input id="titolo" name="titolo" type="text" class="form-control"
                                   placeholder="Scrivi la domanda..." required maxlength="250"
                                   value="<%=StringEscapeUtils.escapeHtml4(domanda)%>">
                        </div>

                        <% if (tipo.equals("1")) { %>

                        <div class="mb-4">
                            <label class="form-label fw-semibold" for="testo">Risposta</label>
                            <textarea id="testo" name="testo" rows="10" class="form-control"
                                      placeholder="Scrivi la risposta..."><%=StringEscapeUtils.escapeHtml4(risposta)%></textarea>
                        </div>

                        <% } else { %>

                        <input name="testo" type="hidden" value="-">

                        <% } %>

                        <div class="text-center mt-4">
                            <button type="submit" class="btn btn-primary text-uppercase px-4">
                                <svg class="icon icon-sm icon-white me-2" aria-hidden="true">
                                    <use href="Bootstrap2024/assets/svg/sprites.svg#it-upload"></use>
                                </svg>
                                <%=testobottone%>
                            </button>
                        </div>

                        <input type="hidden" name="username" value="<%=StringEscapeUtils.escapeHtml4(username)%>">
                        <input type="hidden" name="tipo" value="<%=StringEscapeUtils.escapeHtml4(tipo)%>">
                        <input type="hidden" name="idfaq" value="<%=StringEscapeUtils.escapeHtml4(idfaq)%>">

                    </form>

                </div>

            </div>

        </div>

        <script src="Bootstrap2024/assets/js/bootstrap-italia.bundle.min.js"></script>

        <script>
            function checkfaq() {
                var titolo = document.getElementById("titolo");
                var testo = document.getElementById("testo");

                if (!titolo.value.trim()) {
                    titolo.focus();
                    return false;
                }

                if (testo && !testo.value.trim()) {
                    window.alert("Inserire la risposta alla domanda.");
                    testo.focus();
                    return false;
                }

                return true;
            }

            document.addEventListener("DOMContentLoaded", function () {

                var form = document.querySelector("form[action^='Operazioni']");

                if (!form) {
                    return;
                }

                form.addEventListener("submit", function (event) {
                    event.preventDefault();

                    if (!checkfaq()) {
                        return;
                    }

                    var submitBtn = form.querySelector("button[type='submit']");

                    if (submitBtn) {
                        submitBtn.disabled = true;
                    }

                    var params = new URLSearchParams();

                    new FormData(form).forEach(function (value, key) {
                        params.append(key, value);
                    });

                    fetch(form.getAttribute("action"), {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/x-www-form-urlencoded; charset=UTF-8"
                        },
                        body: params.toString()
                    })
                            .then(function (response) {
                                return response.url;
                            })
                            .then(function (url) {
                                /*
                                 * Il servlet, in caso di successo, reindirizza a page_ok.html.
                                 * In quel caso avvisiamo la pagina padre (fuori dalla fancybox)
                                 * di chiudersi e mostrare l'alert; altrimenti mostriamo
                                 * l'errore direttamente dentro la fancybox.
                                 */
                                if (url.indexOf("page_ok.html") !== -1 && window.parent && window.parent !== window) {
                                    window.parent.postMessage("faq-saved", window.location.origin);
                                } else {
                                    window.location.href = url;
                                }
                            })
                            .catch(function () {
                                if (submitBtn) {
                                    submitBtn.disabled = false;
                                }

                                window.alert("Errore di rete. Riprovare.");
                            });
                });
            });
        </script>

    </body>

</html>

<% } %>
