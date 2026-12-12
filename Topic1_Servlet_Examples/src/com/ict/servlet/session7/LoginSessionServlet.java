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
 * Session 7: Managing User Session (HttpSession)
 * Creates a session and stores user info.
 */
@WebServlet("/session7/login")
public class LoginSessionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String password = request.getParameter("password");

        if ("admin".equals(password)) {
            HttpSession session = request.getSession(); // creates if not exists
            session.setAttribute("userName", name);
            session.setMaxInactiveInterval(10 * 60); // 10 minutes

            out.println("<html><body>");
            out.println("<h2>Session 7 - Login Successful</h2>");
            out.println("<p>Welcome, <b>" + escape(name) + "</b>.</p>");
            out.println("<p>Session ID: " + session.getId() + "</p>");
            out.println("<p>New session: " + session.isNew() + "</p>");
            out.println("<p><a href='profile'>View Profile (same session)</a></p>");
            out.println("<p><a href='logout'>Logout</a></p>");
            out.println("</body></html>");
        } else {
            out.println("<html><body>");
            out.println("<p style='color:red'>Invalid password. (hint: admin)</p>");
            out.println("<p><a href='../session7-login.html'>Try again</a></p>");
            out.println("</body></html>");
        }
    }

    private String escape(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}

