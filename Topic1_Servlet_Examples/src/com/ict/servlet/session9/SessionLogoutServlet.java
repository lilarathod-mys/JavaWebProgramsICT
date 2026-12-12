package com.ict.servlet.session9;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/session9/logout")
public class SessionLogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) session.invalidate();
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Logged Out</h2>");
        out.println("<p>Session invalidated.</p>");
        out.println("<p><a href='" + request.getContextPath() + "/session9-login.html'>Login again</a></p>");
        out.println("<p><a href='" + request.getContextPath() + "/index.html'>Home</a></p>");
        out.println("</body></html>");
    }
}
