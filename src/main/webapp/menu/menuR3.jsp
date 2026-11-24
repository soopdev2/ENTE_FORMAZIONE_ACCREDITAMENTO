<%-- 
    Document   : menu1
    Created on : 25-mag-2016, 11.04.18
    Author     : raffaele
--%>

<%@page import="rc.soop.action.Constant"%>

<nav class="mb-4" aria-label="Menu amministratore">

    <ul class="nav nav-pills flex-column flex-sm-row gap-2">

        <li class="nav-item">

            <a class="nav-link" href="bando_repag.jsp">
                Homepage
            </a>

        </li>

        <li class="nav-item">

            <a class="nav-link" href="bando_visdoc.jsp">
                Consultazione
            </a>

        </li>

        <% if (Constant.faq) { %>

            <li class="nav-item">

                <a class="nav-link active" href="faq.jsp" aria-current="page">
                    FAQ
                </a>

            </li>

        <% } %>

    </ul>

</nav>
