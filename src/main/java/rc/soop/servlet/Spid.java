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

import jakarta.persistence.EntityTransaction;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.json.JSONObject;

import rc.soop.entity.UserBando;
import rc.soop.entity.UserValoriReg;
import rc.soop.util.Utility;

public class Spid extends HttpServlet {

    private static final Logger LOGGER
            = Logger.getLogger(Spid.class.getName());

    private final RelyingPartyHandler relyingPartyHandler;

    private HikariDataSource dataSource;

    // =====================================================
    // COSTRUTTORE
    // =====================================================
    public Spid() throws OIDCException {

        RelyingPartyOptions options
                = initializeRelyingPartyOptions();

        PersistenceAdapter persistenceAdapter
                = initializePersistenceAdapter();

        relyingPartyHandler
                = new RelyingPartyHandler(options, persistenceAdapter);
    }

    // =====================================================
    // AVVIO LOGIN
    // =====================================================
    protected void processRequest(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException, OIDCException {

        String provider = request.getParameter("provider");
        String entityId = request.getParameter("entity_id");

        if (provider == null || provider.isBlank()
                || entityId == null || entityId.isBlank()) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Provider o Entity ID non valido"
            );
            return;
        }

        /*
         * IMPORTANTE:
         * Provider ed Entity ID devono corrispondere
         * a valori autorizzati nella configurazione SPID.
         *
         * Non accettare provider arbitrari provenienti
         * dalla richiesta HTTP.
         */
        String profile = "spid";
        String trustAnchor = "";
        String scope = "openid";

        String authURL
                = relyingPartyHandler.getAuthorizeURL(
                        provider,
                        trustAnchor,
                        entityId,
                        scope,
                        profile
                );

        response.sendRedirect(authURL);
    }

    // =====================================================
    // CALLBACK SPID
    // =====================================================
    private void handleCallback(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException, ServletException {

        String code = req.getParameter("code");
        String state = req.getParameter("state");

        if (code == null || code.isBlank()
                || state == null || state.isBlank()) {

            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Parametri callback mancanti"
            );
            return;
        }

        try {

            // Recupero informazioni utente tramite OIDC
            JSONObject userInfo
                    = relyingPartyHandler.getUserInfo(state, code);

            // =============================================
            // DATI PRINCIPALI SPID
            // =============================================
            String nome
                    = userInfo.optString("given_name", null);

            String cognome
                    = userInfo.optString("family_name", null);

            String codiceFiscale
                    = userInfo.optString("fiscal_number", null);

            String email
                    = userInfo.optString("email", null);

            String cell
                    = userInfo.optString("phone_number", null);

            String birthdate
                    = userInfo.optString("birthdate", null);

            String placeOfBirth
                    = userInfo.optString("place_of_birth", null);

            String gender
                    = userInfo.optString("gender", null);

            // Verifica codice fiscale
            if (codiceFiscale == null
                    || codiceFiscale.isBlank()) {

                resp.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Codice fiscale non presente nei dati SPID"
                );
                return;
            }

            codiceFiscale = codiceFiscale.trim()
                    .toUpperCase(Locale.ITALY);

            // =============================================
            // DATI SECONDARI SPID
            // =============================================
            Map<String, String> extraValues
                    = new LinkedHashMap<>();

            extraValues.put("ivaCode",
                    userInfo.optString("ivaCode", null));

            extraValues.put("company_name",
                    userInfo.optString("company_name", null));

            extraValues.put("registered_office",
                    userInfo.optString("registered_office", null));

            extraValues.put("digital_address",
                    userInfo.optString("digital_address", null));

            extraValues.put("domicile_streetAddress",
                    userInfo.optString("domicile_streetAddress", null));

            extraValues.put("domicile_postalCode",
                    userInfo.optString("domicile_postalCode", null));

            extraValues.put("domicile_municipality",
                    userInfo.optString("domicile_municipality", null));

            extraValues.put("domicile_province",
                    userInfo.optString("domicile_province", null));

            extraValues.put("domicile_nation",
                    userInfo.optString("domicile_nation", null));

            extraValues.put("address_streetAddress",
                    userInfo.optString("address_streetAddress", null));

            extraValues.put("address_postalCode",
                    userInfo.optString("address_postalCode", null));

            extraValues.put("address_municipality",
                    userInfo.optString("address_municipality", null));

            extraValues.put("address_province",
                    userInfo.optString("address_province", null));

            extraValues.put("address_nation",
                    userInfo.optString("address_nation", null));

            // =============================================
            // GESTIONE UTENTE
            // =============================================
            UserBando user = saveUser(
                    codiceFiscale,
                    nome,
                    cognome,
                    birthdate,
                    placeOfBirth,
                    gender,
                    email,
                    cell,
                    extraValues
            );

            // =============================================
            // SESSIONE
            // =============================================
            HttpSession oldSession = req.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = req.getSession(true);

            session.setAttribute("userSPID", user);

            session.setMaxInactiveInterval(1800);

            // =============================================
            // REDIRECT
            // =============================================
            if ("1".equals(user.getStato())) {

                req.getRequestDispatcher(
                        "/completaProfilo.jsp"
                ).forward(req, resp);

            } else {

                resp.sendRedirect(
                        req.getContextPath() + "/home.jsp"
                );
            }

        } catch (OIDCException e) {

            LOGGER.log(Level.SEVERE,
                    "Errore autenticazione OIDC", e);

            resp.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Autenticazione SPID non riuscita"
            );

        } catch (Exception e) {

            LOGGER.log(Level.SEVERE,
                    "Errore gestione callback SPID", e);

            if (!resp.isCommitted()) {

                resp.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Errore durante l'autenticazione SPID"
                );
            }
        }
    }

    // =====================================================
    // SALVATAGGIO UTENTE
    // =====================================================
    private UserBando saveUser(
            String codiceFiscale,
            String nome,
            String cognome,
            String birthdate,
            String placeOfBirth,
            String gender,
            String email,
            String cell,
            Map<String, String> extraValues) {

        /*
         * Manteniamo il modello originale del progetto.
         */
        EntityTransaction transaction
                = Utility.connessioneDB.em.getTransaction();

        try {

            transaction.begin();

            // =============================================
            // RICERCA UTENTE
            // =============================================
            List<UserBando> results
                    = Utility.connessioneDB.em.createQuery(
                            "SELECT u FROM UserBando u "
                            + "WHERE u.cf = :cf",
                            UserBando.class
                    )
                            .setParameter("cf", codiceFiscale)
                            .setMaxResults(1)
                            .getResultList();

            UserBando user;

            boolean nuovoUtente = results.isEmpty();

            if (nuovoUtente) {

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

                Utility.connessioneDB.em.persist(user);

            } else {

                user = results.get(0);
            }

            // =============================================
            // AGGIORNAMENTO DATI PRINCIPALI
            // =============================================
            user.setMail(email);
            user.setCell(cell);

            /*
             * Non impostiamo più una password comune
             * ("SPID") per tutti gli utenti.
             *
             * L'autenticazione viene effettuata tramite OIDC.
             */
            // =============================================
            // SINCRONIZZAZIONE DATABASE
            // =============================================
            Utility.connessioneDB.em.flush();

            String username = user.getUsername();

            if (username == null || username.isBlank()) {

                throw new IllegalStateException(
                        "Username utente non disponibile dopo il salvataggio"
                );
            }

            // =============================================
            // CANCELLAZIONE DATI SECONDARI PRECEDENTI
            // =============================================
            Utility.connessioneDB.em.createQuery(
                    "DELETE FROM UserValoriReg v "
                    + "WHERE v.username = :u"
            )
                    .setParameter("u", username)
                    .executeUpdate();

            // =============================================
            // INSERIMENTO DATI SECONDARI
            // =============================================
            Date dataReg = new Date();

            for (Map.Entry<String, String> entry
                    : extraValues.entrySet()) {

                String valore = entry.getValue();

                if (valore != null && !valore.isBlank()) {

                    UserValoriReg val
                            = new UserValoriReg();

                    val.setCodbando(user.getCodiceBando());
                    val.setUsername(username);
                    val.setCampo(entry.getKey());
                    val.setValore(valore);
                    val.setDatareg(dataReg.toString());

                    Utility.connessioneDB.em.persist(val);
                }
            }

            // =============================================
            // COMMIT
            // =============================================
            transaction.commit();

            return user;

        } catch (Exception e) {

            if (transaction.isActive()) {
                transaction.rollback();
            }

            LOGGER.log(Level.SEVERE,
                    "Errore transazione salvataggio utente SPID", e);

            throw new RuntimeException(
                    "Errore durante il salvataggio dell'utente SPID",
                    e
            );
        }
    }

    // =====================================================
    // LOGOUT
    // =====================================================
    private void handleLogout(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null) {

            resp.sendRedirect(
                    req.getContextPath() + "/login.jsp"
            );
            return;
        }

        UserBando user
                = (UserBando) session.getAttribute("userSPID");

        if (user == null) {

            session.invalidate();

            resp.sendRedirect(
                    req.getContextPath() + "/login.jsp"
            );
            return;
        }

        String userKey = user.getCf();

        try {

            String redirectURL
                    = relyingPartyHandler.performLogout(
                            userKey,
                            new RelyingPartyLogoutCallback() {

                        public void onLogoutSuccess() {

                            HttpSession current
                                    = req.getSession(false);

                            if (current != null) {
                                current.invalidate();
                            }
                        }

                        public void onLogoutError(OIDCException e) {

                            LOGGER.log(Level.WARNING,
                                    "Errore logout SPID", e);
                        }

                        @Override
                        public void logout(
                                String userKey,
                                AuthnRequest authnRequest,
                                AuthnToken authnToken) {
                        }
                    });

            session.invalidate();

            resp.sendRedirect(redirectURL);

        } catch (OIDCException e) {

            LOGGER.log(Level.SEVERE,
                    "Errore durante logout SPID", e);

            if (!resp.isCommitted()) {

                resp.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Errore durante il logout"
                );
            }
        }
    }

    // =====================================================
    // CONFIGURAZIONE DATABASE OIDC
    // =====================================================
    private PersistenceAdapter initializePersistenceAdapter() {

        JdbcPersistenceAdapter jdbcPersistenceAdapter
                = new JdbcPersistenceAdapter();

        HikariConfig hikariConfig = new HikariConfig();

        hikariConfig.setJdbcUrl(
                "jdbc:mysql://127.0.0.1:3306/spid"
        );

        hikariConfig.setUsername("spid");

        hikariConfig.setPassword("spid");

        hikariConfig.setDriverClassName(
                "com.mysql.cj.jdbc.Driver"
        );

        dataSource = new HikariDataSource(hikariConfig);

        jdbcPersistenceAdapter.setDataSource(dataSource);

        jdbcPersistenceAdapter.setTablePrefix("spid_");

        jdbcPersistenceAdapter.setLoggingLevel(Level.INFO);

        return jdbcPersistenceAdapter;
    }

    // =====================================================
    // CONFIGURAZIONE SPID / OIDC
    // =====================================================
    private RelyingPartyOptions initializeRelyingPartyOptions() {

        Map<String, String> spidProviders
                = new HashMap<>();

        spidProviders.put(
                "SPID_PROVIDER_SUBJECT_ID",
                "TRUST_ANCHOR"
        );

        Map<String, List<String>> trustMarkIssuers
                = new HashMap<>();

        trustMarkIssuers.put(
                "https://registry.agid.gov.it/openid_relying_party/public/",
                Arrays.asList(
                        "https://registry.spid.agid.gov.it/",
                        "https://public.intermediate.spid.it/"
                )
        );

        return new RelyingPartyOptions()
                .setDefaultTrustAnchor("DEFAULT_TRUST_ANCHOR")
                .setClientId("RELYING_PARTY_SUBJECT_ID")
                .setSPIDProviders(spidProviders)
                .setTrustAnchors(
                        ArrayUtil.asSet("TRUST_ANCHOR")
                )
                .setApplicationName("Sample RP")
                .setRedirectUris(
                        ArrayUtil.asSet(
                                "http://localhost:8080/nomeApp/spid?callback=true"
                        )
                )
                .setJWK("RELYING_PARTY_JWK_STRING")
                .setTrustMarks("RELYING_PARTY_TRUST_MARKS")
                .setTrustMarkIssuers(trustMarkIssuers);
    }

    // =====================================================
    // HTTP GET
    // =====================================================
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            if ("true".equals(request.getParameter("callback"))) {

                handleCallback(request, response);

            } else if ("logout".equals(
                    request.getParameter("action"))) {

                handleLogout(request, response);

            } else {

                processRequest(request, response);
            }

        } catch (OIDCException ex) {

            LOGGER.log(Level.SEVERE,
                    "Errore OIDC", ex);

            if (!response.isCommitted()) {

                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Errore OIDC"
                );
            }
        }
    }

    // =====================================================
    // HTTP POST
    // =====================================================
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            processRequest(request, response);

        } catch (OIDCException ex) {

            LOGGER.log(Level.SEVERE,
                    "Errore OIDC", ex);

            if (!response.isCommitted()) {

                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Errore OIDC"
                );
            }
        }
    }

    // =====================================================
    // DISTRUZIONE SERVLET
    // =====================================================
    @Override
    public void destroy() {

        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }

        super.destroy();
    }

    // =====================================================
    // INFORMAZIONI SERVLET
    // =====================================================
    @Override
    public String getServletInfo() {
        return "SPID Authentication Servlet";
    }
}
