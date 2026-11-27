package com.example.mission.web;

import com.example.mission.model.MissionStatus;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** POST actions on one mission. Each one ends with a redirect (Post/Redirect/Get). */
@WebServlet({"/missions/status", "/missions/crew", "/missions/log", "/missions/delete"})
public class MissionActionServlet extends BaseServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        long id = id(req, "id");
        String error = null;
        boolean found;

        switch (req.getServletPath()) {
            case "/missions/status" -> {
                MissionStatus status = MissionListServlet.parseStatus(req.getParameter("status"));
                if (status == null) {
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown status");
                    return;
                }
                found = missions().changeStatus(id, status);
            }
            case "/missions/crew" -> found = missions().assign(id, id(req, "astronautId"));
            case "/missions/log" -> {
                String message = text(req, "message", 280);
                if (message == null) {
                    error = "A log message must contain 1 to 280 characters.";
                    found = true;
                } else {
                    found = missions().addLogEntry(id, message);
                }
            }
            default -> {
                if (missions().delete(id)) {
                    redirect(req, resp, "/missions", null);
                    return;
                }
                found = false;
            }
        }

        if (found) {
            redirect(req, resp, "/missions/view?id=" + id, error);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
