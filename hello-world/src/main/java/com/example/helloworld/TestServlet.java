package com.example.helloworld;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "test", urlPatterns = "/test")
public class TestServlet extends HttpServlet {

    // method=GET; url=/test => "hello world"
    // method=POST; url=/test => "hello test test"

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();

        resp.setContentType("text/html");
        out.println("<h3>hello world</h3>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter b = resp.getWriter();
        //
        HttpSession session = req.getSession();
        int a = (int) session.getAttribute("a");
        a = a + 1;
        session.setAttribute("a", a);
        //
        resp.setContentType("text/html;charset=UTF-8");
        b.println("hello test test");
    }
}
