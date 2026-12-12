package com.ict.servlet.session5;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Session 5: Protected admin servlet (guarded by AuthFilter).
 */
@WebServlet("/session5/admin")
public class AdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String name = request.getParameter("name");
        if (name == null || name.trim().isEmpty()) name = "Admin";
        out.println("<html><body>");
        out.println("<h2>Welcome, " + name + "!</h2>");
        out.println("<p>You have passed the AuthFilter.</p>");
        out.println("<p><a href='../index.html'>Back to Home</a></p>");
        out.println("</body></html>");
    }
}

