package com.ict.servlet.session7;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Session 7: Invalidates the session (logout).
 */
@WebServlet("/session7/logout")
public class LogoutSessionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        out.println("<html><body>");
        out.println("<h2>Session 7 - Logged Out</h2>");
        out.println("<p>You have been logged out successfully. Session invalidated.</p>");
        out.println("<p><a href='../session7-login.html'>Login again</a> | <a href='../index.html'>Home</a></p>");
        out.println("</body></html>");
    }
}

