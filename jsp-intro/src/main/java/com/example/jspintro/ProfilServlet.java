package com.example.jspintro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** Contrôleur : prépare les données, puis délègue l'affichage à la JSP. */
@WebServlet("/profil")
public class ProfilServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("prenom", "Amina");
        request.setAttribute("age", 21);

        request.getRequestDispatcher("/WEB-INF/views/profil.jsp")
               .forward(request, response);
    }
}
