package com.ict.servlet.session5;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Session 5: Working with Filters
 * Target servlet for LoggingFilter.
 */
@WebServlet("/session5/hello")
public class HelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Session 5 - Filter Demo</h2>");
        out.println("<p>Welcome to servlet (served after LoggingFilter ran).</p>");
        out.println("<p>Check the Tomcat console for BEFORE/AFTER filter messages.</p>");
        out.println("<p><a href='../index.html'>Back to Home</a></p>");
        out.println("</body></html>");
    }
}

