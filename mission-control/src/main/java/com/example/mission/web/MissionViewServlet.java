package com.example.mission.web;

import com.example.mission.model.Mission;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

/** GET /missions/view?id=1: crew and flight log of one mission. */
@WebServlet("/missions/view")
public class MissionViewServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Optional<Mission> mission = missions().findDetails(id(req, "id"));
        if (mission.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Unknown mission");
            return;
        }
        req.setAttribute("mission", mission.get());
        req.setAttribute("available", astronauts().findAll().stream()
                .filter(a -> mission.get().getCrew().stream().noneMatch(c -> c.getId().equals(a.getId())))
                .toList());
        render(req, resp, "mission");
    }
}
