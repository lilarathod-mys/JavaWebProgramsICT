package com.ict.servlet.session2;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Session 2: Servlet Environment Setup
 * Simple HttpServlet that reads a request parameter and responds.
 * Demonstrates doGet() and basic request/response handling.
 */
@WebServlet("/session2/welcome")
public class WelcomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "Guest";
        }

        out.println("<html><body>");
        out.println("<h2>Session 2 - Servlet Environment Setup</h2>");
        out.println("<p>Welcome, <b>" + escape(name) + "</b>!</p>");
        out.println("<p>Your servlet environment is working correctly.</p>");
        out.println("<p><a href='../session2-form.html'>Try again</a> | <a href='../index.html'>Home</a></p>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    private String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}

