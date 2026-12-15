/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package rc.soop.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

import rc.soop.entity.UserBando;
import static rc.soop.util.Utility.connessioneDB;

/**
 *
 * @author Aldo
 */
public class CompletaProfiloServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cf = request.getParameter("cf");
        String nome = request.getParameter("nome");
        String cognome = request.getParameter("cognome");
        String mail = request.getParameter("mail");
        String cell = request.getParameter("cell");

        try {
            UserBando user = connessioneDB.em.createQuery("SELECT u FROM UserBando u WHERE u.cf = :cf", UserBando.class)
                    .setParameter("cf", cf)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);

            if (user != null) {
                // 🔹 Aggiorna i campi mancanti
                connessioneDB.em.getTransaction().begin();
                if (nome != null && !nome.isEmpty()) {
                    user.setNome(nome);
                }
                if (cognome != null && !cognome.isEmpty()) {
                    user.setCognome(cognome);
                }
                if (mail != null && !mail.isEmpty()) {
                    user.setMail(mail);
                }
                if (cell != null && !cell.isEmpty()) {
                    user.setCell(cell);
                }
                
                user.setStato("2");
                connessioneDB.em.merge(user);
                connessioneDB.em.getTransaction().commit();
            }

            HttpSession session = request.getSession();
            session.setAttribute("userSPID", user);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Errore aggiornamento profilo");
            return;
        } finally {
            connessioneDB.em.close();
        }

        // 🔹 Redirect alla home
        response.sendRedirect(request.getContextPath() + "/home.jsp");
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
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Non usato, redirect alla home
        response.sendRedirect(request.getContextPath() + "/home.jsp");
    }

    @Override
    public String getServletInfo() {
        return "Servlet per completare il profilo SPID e aggiornare il DB";
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
}
