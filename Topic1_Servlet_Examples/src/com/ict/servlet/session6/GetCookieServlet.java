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
 * Session 6: Reads cookies from the request and displays them.
 */
@WebServlet("/session6/getCookie")
public class GetCookieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Session 6 - Read Cookies</h2>");

        Cookie[] cookies = request.getCookies();
        if (cookies == null || cookies.length == 0) {
            out.println("<p>No cookies found.</p>");
        } else {
            out.println("<table border='1' cellpadding='6'><tr><th>Name</th><th>Value</th><th>MaxAge</th></tr>");
            for (Cookie cookie : cookies) {
                out.println("<tr><td>" + cookie.getName() + "</td><td>" + cookie.getValue()
                        + "</td><td>" + cookie.getMaxAge() + "</td></tr>");
            }
            out.println("</table>");
        }

        out.println("<p>Click below to delete cookies.</p>");
        out.println("<form action='deleteCookie' method='POST'>");
        out.println("<input type='submit' value='Delete Cookies'>");
        out.println("</form>");
        out.println("<p><a href='../session6-login.html'>Login again</a> | <a href='../index.html'>Home</a></p>");
        out.println("</body></html>");
    }
}

