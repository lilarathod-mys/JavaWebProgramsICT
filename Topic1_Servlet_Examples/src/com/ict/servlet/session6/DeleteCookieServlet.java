package com.ict.servlet.session6;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Session 6: Deletes cookies by setting maxAge to 0.
 */
@WebServlet("/session6/deleteCookie")
public class DeleteCookieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookie.setMaxAge(0);
                response.addCookie(cookie);
            }
        }

        out.println("<html><body>");
        out.println("<h2>Session 6 - Cookies Deleted</h2>");
        out.println("<p>All cookies have been cleared (maxAge set to 0).</p>");
        out.println("<p><a href='../session6-login.html'>Login again</a> | <a href='../index.html'>Home</a></p>");
        out.println("</body></html>");
    }
}

