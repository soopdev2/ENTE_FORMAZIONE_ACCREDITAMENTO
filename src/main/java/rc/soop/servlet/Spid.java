package rc.soop.servlet;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import it.spid.cie.oidc.callback.RelyingPartyLogoutCallback;
import it.spid.cie.oidc.config.RelyingPartyOptions;
import it.spid.cie.oidc.exception.OIDCException;
import it.spid.cie.oidc.handler.RelyingPartyHandler;
import it.spid.cie.oidc.model.AuthnRequest;
import it.spid.cie.oidc.model.AuthnToken;
import it.spid.cie.oidc.persistence.JdbcPersistenceAdapter;
import it.spid.cie.oidc.persistence.PersistenceAdapter;
import it.spid.cie.oidc.util.ArrayUtil;

import java.io.IOException;
import java.util.*;
import java.util.logging.Level;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.util.logging.Logger;
import org.json.JSONObject;
import rc.soop.entity.UserBando;
import rc.soop.entity.UserValoriReg;
import rc.soop.util.Utility;
import static rc.soop.util.Utility.connessioneDB;

public class Spid extends HttpServlet {

    private final RelyingPartyHandler relyingPartyHandler;

    public Spid() throws OIDCException {
        RelyingPartyOptions options = initializeRelyingPartyOptions();
        PersistenceAdapter persistenceAdapter = initializePersistenceAdapter();
        relyingPartyHandler = new RelyingPartyHandler(options, persistenceAdapter);
    }

    // ========================== AVVIO LOGIN ==========================
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, OIDCException {
        String provider = request.getParameter("provider");
        String entity_id = request.getParameter("entity_id");
        String profile = "spid";
        String trustAnchor = "";
        String scope = "openid";

        String authURL = relyingPartyHandler.getAuthorizeURL(provider, trustAnchor, entity_id, profile, scope);
        response.sendRedirect(authURL);
    }

    // ========================== CALLBACK SPID ==========================
    private void handleCallback(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String code = req.getParameter("code");
        String state = req.getParameter("state");

        try {
            JSONObject userInfo = relyingPartyHandler.getUserInfo(state, code);

            // ===================== DATI PRINCIPALI SPID =====================
            String nome = userInfo.optString("given_name");
            String cognome = userInfo.optString("family_name");
            String codiceFiscale = userInfo.optString("fiscal_number");
            String email = userInfo.optString("email");
            String cell = userInfo.optString("phone_number");
            String birthdate = userInfo.optString("birthdate");
            String placeOfBirth = userInfo.optString("place_of_birth");
            String gender = userInfo.optString("gender");

            // ===================== DATI SECONDARI SPID =====================
            Map<String, String> extraValues = new LinkedHashMap<>();
            extraValues.put("ivaCode", userInfo.optString("ivaCode"));
            extraValues.put("company_name", userInfo.optString("company_name"));
            extraValues.put("registered_office", userInfo.optString("registered_office"));
            extraValues.put("digital_address", userInfo.optString("digital_address"));
            extraValues.put("domicile_streetAddress", userInfo.optString("domicile_streetAddress"));
            extraValues.put("domicile_postalCode", userInfo.optString("domicile_postalCode"));
            extraValues.put("domicile_municipality", userInfo.optString("domicile_municipality"));
            extraValues.put("domicile_province", userInfo.optString("domicile_province"));
            extraValues.put("domicile_nation", userInfo.optString("domicile_nation"));
            extraValues.put("address_streetAddress", userInfo.optString("address_streetAddress"));
            extraValues.put("address_postalCode", userInfo.optString("address_postalCode"));
            extraValues.put("address_municipality", userInfo.optString("address_municipality"));
            extraValues.put("address_province", userInfo.optString("address_province"));
            extraValues.put("address_nation", userInfo.optString("address_nation"));

            // ===================== GESTIONE UTENTE =====================
            UserBando user;
            boolean nuovoUtente = false;

            try {
                user = Utility.connessioneDB.em.createQuery("SELECT u FROM UserBando u WHERE u.cf = :cf", UserBando.class)
                        .setParameter("cf", codiceFiscale)
                        .getResultStream()
                        .findFirst()
                        .orElse(null);
            } catch (Exception e) {
                e.printStackTrace();
                user = null;
            }

            if (user == null) {
                user = new UserBando();
                user.setCodiceBando("BAEN1");
                user.setCf(codiceFiscale);
                user.setNome(nome);
                user.setCognome(cognome);
                user.setDataNascita(birthdate);
                user.setLuogoNascita(placeOfBirth);
                user.setSesso(gender);
                user.setStato("1");
                user.setDatareg(new Date().toString());
                nuovoUtente = true;
            }

            // Aggiorna dati principali
            user.setMail(email);
            user.setCell(cell);
            user.setPassword("SPID");

            // ===================== TRANSAZIONE DB =====================
            connessioneDB.em.getTransaction().begin();

            if (nuovoUtente) {
                connessioneDB.em.persist(user);
            } else {
                connessioneDB.em.merge(user);
            }

            connessioneDB.em.createQuery("DELETE FROM UserValoriReg v WHERE v.username = :u")
                    .setParameter("u", user.getUsername())
                    .executeUpdate();

            Date dataReg = new Date();
            for (Map.Entry<String, String> entry : extraValues.entrySet()) {
                if (entry.getValue() != null && !entry.getValue().isBlank()) {
                    UserValoriReg val = new UserValoriReg();
                    val.setCodbando(user.getCodiceBando());
                    val.setUsername(user.getUsername());
                    val.setCampo(entry.getKey());
                    val.setValore(entry.getValue());
                    val.setDatareg(dataReg.toString());
                    connessioneDB.em.persist(val);
                }
            }

            connessioneDB.em.getTransaction().commit();
            connessioneDB.em.close();

            // ===================== SESSIONE =====================
            HttpSession session = req.getSession();
            session.setAttribute("userSPID", user);

            if ("1".equals(user.getStato())) {
                req.getRequestDispatcher("/completaProfilo.jsp").forward(req, resp);
            } else {
                resp.sendRedirect(req.getContextPath() + "/home.jsp");
            }

        } catch (OIDCException e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Errore callback SPID: " + e.getMessage());
        }
    }

    // ========================== LOGOUT ==========================
    private void handleLogout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        UserBando user = (UserBando) req.getSession().getAttribute("userSPID");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String userKey = user.getCf();

        try {
            String redirectURL = relyingPartyHandler.performLogout(userKey, new RelyingPartyLogoutCallback() {
                public void onLogoutSuccess() {
                    req.getSession().invalidate();
                }

                public void onLogoutError(OIDCException e) {
                    e.printStackTrace();
                }

                @Override
                public void logout(String userKey, AuthnRequest authnRequest, AuthnToken authnToken) {
                }
            });

            resp.sendRedirect(redirectURL);

        } catch (OIDCException e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }

    // ========================== CONFIGURAZIONE ==========================
    // ========================== FUNZIONE : TRACCIAMENTO DATI E RICHIESTE AUTH SPID==========================
    private PersistenceAdapter initializePersistenceAdapter() {
        JdbcPersistenceAdapter jdbcPersistenceAdapter = new JdbcPersistenceAdapter();
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setJdbcUrl("jdbc:mysql://127.0.0.1:3306/spid");
        hikariConfig.setUsername("spid");
        hikariConfig.setPassword("spid");
        hikariConfig.setDriverClassName("com.mysql.cj.jdbc.Driver");
        HikariDataSource dataSource = new HikariDataSource(hikariConfig);
        jdbcPersistenceAdapter.setDataSource(dataSource);
        jdbcPersistenceAdapter.setTablePrefix("spid_");
        jdbcPersistenceAdapter.setLoggingLevel(Level.INFO);
        return jdbcPersistenceAdapter;
    }

    private RelyingPartyOptions initializeRelyingPartyOptions() {
        Map<String, String> spidProviders = new HashMap<>();
        spidProviders.put("SPID_PROVIDER_SUBJECT_ID", "TRUST_ANCHOR");

        Map<String, List<String>> trustMarkIssuers = new HashMap<>();
        trustMarkIssuers.put("https://registry.agid.gov.it/openid_relying_party/public/", Arrays.asList(
                "https://registry.spid.agid.gov.it/",
                "https://public.intermediate.spid.it/"
        ));

        return new RelyingPartyOptions()
                .setDefaultTrustAnchor("DEFAULT_TRUST_ANCHOR")
                .setClientId("RELYING_PARTY_SUBJECT_ID")
                .setSPIDProviders(spidProviders)
                .setTrustAnchors(ArrayUtil.asSet("TRUST_ANCHOR"))
                .setApplicationName("Sample RP")
                .setRedirectUris(ArrayUtil.asSet("http://localhost:8080/nomeApp/spid?callback=true"))
                .setJWK("RELYING_PARTY_JWK_STRING")
                .setTrustMarks("RELYING_PARTY_TRUST_MARKS")
                .setTrustMarkIssuers(trustMarkIssuers);
    }

// <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            if (request.getParameter("callback") != null) {
                handleCallback(request, response);
            } else if ("logout".equals(request.getParameter("action"))) {
                handleLogout(request, response);
            } else {
                processRequest(request, response);

            }
        } catch (OIDCException ex) {
            Logger.getLogger(Spid.class
                    .getName()).log(Level.SEVERE, null, ex);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Errore OIDC: " + ex.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            processRequest(request, response);

        } catch (OIDCException ex) {
            Logger.getLogger(Spid.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
