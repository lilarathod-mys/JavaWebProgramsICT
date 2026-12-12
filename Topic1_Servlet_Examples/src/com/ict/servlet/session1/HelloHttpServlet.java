package com.ict.servlet.session1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Session 1: Basic Understanding of Servlets
 * Example of a servlet by inheriting HttpServlet (most commonly used).
 * URL: /session1/hello
 */
@WebServlet("/session1/hello")
public class HelloHttpServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Session 1 - Hello HttpServlet</h2>");
        out.println("<p>Welcome to Servlet programming!</p>");
        out.println("<p>This servlet extends HttpServlet and handles GET requests using doGet().</p>");
        out.println("<p><a href='../index.html'>Back to Home</a></p>");
        out.println("</body></html>");
    }
}

