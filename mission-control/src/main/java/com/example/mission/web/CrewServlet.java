package com.example.mission.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** GET /crew: astronauts and their missions. POST /crew: recruit an astronaut. */
@WebServlet("/crew")
public class CrewServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("astronauts", astronauts().findAllWithMissions());
        render(req, resp, "crew");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = text(req, "name", 60);
        String specialty = text(req, "specialty", 40);
        if (name == null || specialty == null) {
            redirect(req, resp, "/crew", "Name and specialty are required.");
            return;
        }
        astronauts().create(name, specialty);
        redirect(req, resp, "/crew", null);
    }
}
