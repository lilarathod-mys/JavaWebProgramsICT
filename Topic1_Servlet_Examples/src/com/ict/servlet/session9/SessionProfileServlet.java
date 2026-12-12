package com.ict.servlet.session9;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

@WebServlet("/session9/profile")
public class SessionProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession(false);

        out.println("<html><body><h2>Profile (Session Demo)</h2>");
        if (session != null && session.getAttribute("user") != null) {
            out.println("<p>Welcome, <b>" + session.getAttribute("user") + "</b></p>");
            out.println("<p>Session ID: " + session.getId() + "</p>");
            out.println("<p>Created: " + new Date(session.getCreationTime()) + "</p>");
            out.println("<p>Last accessed: " + new Date(session.getLastAccessedTime()) + "</p>");
            out.println("<p>Max inactive interval: " + session.getMaxInactiveInterval() + " sec</p>");
            out.println("<p><a href='" + request.getContextPath() + "/session9/logout'>Logout</a></p>");
        } else {
            out.println("<p style='color:red'>No active session. Please login.</p>");
            out.println("<p><a href='" + request.getContextPath() + "/session9-login.html'>Login</a></p>");
        }
        out.println("<p><a href='" + request.getContextPath() + "/index.html'>Home</a></p>");
        out.println("</body></html>");
    }
}
