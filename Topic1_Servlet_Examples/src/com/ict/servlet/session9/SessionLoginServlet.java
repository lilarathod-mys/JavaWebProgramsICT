package com.ict.servlet.session9;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * PPT: Cookies and Session (Part 2)
 * Session-based login demo (HttpSession).
 */
@WebServlet("/session9/login")
public class SessionLoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        if ("admin".equals(user) && "admin123".equals(pass)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("user", user);
            session.setMaxInactiveInterval(10 * 60); // 10 minutes
            out.println("<html><body>");
            out.println("<h2>Login Successful (Session)</h2>");
            out.println("<p>Welcome, <b>" + user + "</b></p>");
            out.println("<p>Session ID: " + session.getId() + "</p>");
            out.println("<p><a href='" + request.getContextPath() + "/session9/profile'>Go to Profile</a></p>");
            out.println("<p><a href='" + request.getContextPath() + "/session9/logout'>Logout</a></p>");
            out.println("</body></html>");
        } else {
            out.println("<html><body>");
            out.println("<p style='color:red'>Invalid credentials (try admin / admin123)</p>");
            out.println("<p><a href='" + request.getContextPath() + "/session9-login.html'>Back</a></p>");
            out.println("</body></html>");
        }
    }
}
