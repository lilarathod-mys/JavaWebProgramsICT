package com.ict.servlet.session1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

/**
 * Session 1: Basic Understanding of Servlets
 * Example of a servlet by inheriting GenericServlet.
 * URL: /firstGeneric
 */
@WebServlet("/session1/firstGeneric")
public class FirstGenericServlet extends GenericServlet {
    private static final long serialVersionUID = 1L;

    @Override
    public void service(ServletRequest req, ServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<html><body>");
        out.println("<h2>Session 1 - Basic Understanding of Servlets</h2>");
        out.println("<p><b>Hello Lilavati Generic Servlet!</b></p>");
        out.println("<p>This servlet extends GenericServlet and overrides service().</p>");
        out.println("<p><a href='../index.html'>Back to Home</a></p>");
        out.println("</body></html>");
    }
}

