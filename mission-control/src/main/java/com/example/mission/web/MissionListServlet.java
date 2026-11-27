package com.example.mission.web;

import com.example.mission.model.MissionStatus;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;

/** GET /missions: dashboard. POST /missions: create a mission. */
@WebServlet("/missions")
public class MissionListServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        MissionStatus status = parseStatus(req.getParameter("status"));

        req.setAttribute("missions", missions().search(status, req.getParameter("q")));
        req.setAttribute("counts", missions().countByStatus());
        req.setAttribute("selected", status);
        render(req, resp, "missions");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String codeName = text(req, "codeName", 40);
        String destination = text(req, "destination", 60);
        LocalDate launchDate = parseDate(req.getParameter("launchDate"));

        if (codeName == null || destination == null || launchDate == null) {
            redirect(req, resp, "/missions", "Code name, destination and a valid launch date are required.");
        } else if (missions().codeNameExists(codeName)) {
            redirect(req, resp, "/missions", "This code name is already taken.");
        } else {
            long id = missions().create(codeName, destination, launchDate);
            redirect(req, resp, "/missions/view?id=" + id, null);
        }
    }

    static MissionStatus parseStatus(String value) {
        return Arrays.stream(MissionStatus.values())
                .filter(s -> s.name().equals(value))
                .findFirst()
                .orElse(null);
    }

    private static LocalDate parseDate(String value) {
        try {
            return value == null ? null : LocalDate.parse(value);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
