package com.ict.servlet.session7;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Session 7: Displays session data if logged in.
 */
@WebServlet("/session7/profile")
public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false); // don't create new
        out.println("<html><body>");
        out.println("<h2>Session 7 - Profile</h2>");

        if (session != null && session.getAttribute("userName") != null) {
            String name = (String) session.getAttribute("userName");
            out.println("<p>Welcome back, <b>" + name + "</b>.</p>");
            out.println("<p>Session ID: " + session.getId() + "</p>");
            out.println("<p>Creation time: " + new Date(session.getCreationTime()) + "</p>");
            out.println("<p>Last accessed: " + new Date(session.getLastAccessedTime()) + "</p>");
            out.println("<p>Max inactive interval (sec): " + session.getMaxInactiveInterval() + "</p>");
            out.println("<p><a href='logout'>Logout</a></p>");
        } else {
            out.println("<p>You are not logged in.</p>");
            out.println("<p><a href='../session7-login.html'>Login</a></p>");
        }
        out.println("<p><a href='../index.html'>Home</a></p>");
        out.println("</body></html>");
    }
}

