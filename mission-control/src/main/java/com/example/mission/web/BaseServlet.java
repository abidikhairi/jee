package com.example.mission.web;

import com.example.mission.repo.AstronautRepository;
import com.example.mission.repo.MissionRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/** Shared controller helpers: repositories, forward to a view, flash messages, validation. */
abstract class BaseServlet extends HttpServlet {

    protected MissionRepository missions() {
        return (MissionRepository) getServletContext().getAttribute(AppListener.MISSIONS);
    }

    protected AstronautRepository astronauts() {
        return (AstronautRepository) getServletContext().getAttribute(AppListener.ASTRONAUTS);
    }

    /** Views live under WEB-INF: the browser cannot call them directly. */
    protected void render(HttpServletRequest req, HttpServletResponse resp, String view)
            throws ServletException, IOException {
        moveFlash(req);
        req.getRequestDispatcher("/WEB-INF/views/" + view + ".jsp").forward(req, resp);
    }

    /** Post/Redirect/Get: the error message survives the redirect in the session. */
    protected void redirect(HttpServletRequest req, HttpServletResponse resp, String path, String error)
            throws IOException {
        if (error != null) {
            req.getSession().setAttribute("flash", error);
        }
        resp.sendRedirect(req.getContextPath() + path);
    }

    private void moveFlash(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("flash") != null) {
            req.setAttribute("error", session.getAttribute("flash"));
            session.removeAttribute("flash");
        }
    }

    /** Returns the trimmed parameter, or null if it is missing, blank or too long. */
    protected static String text(HttpServletRequest req, String name, int maxLength) {
        String value = req.getParameter(name);
        if (value == null || value.isBlank() || value.strip().length() > maxLength) {
            return null;
        }
        return value.strip();
    }

    /** Returns the parameter as a positive id, or -1 (which matches no row). */
    protected static long id(HttpServletRequest req, String name) {
        try {
            return Long.parseLong(req.getParameter(name));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
