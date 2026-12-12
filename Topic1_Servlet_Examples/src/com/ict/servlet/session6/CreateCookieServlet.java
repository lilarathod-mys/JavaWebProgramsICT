package com.ict.servlet.session6;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Session 6: Working with Cookies
 * Validates user and creates a cookie.
 */
@WebServlet("/session6/createCookie")
public class CreateCookieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String userName = request.getParameter("userName");
        String password = request.getParameter("password");
        if (userName != null) userName = userName.trim();
        if (password != null) password = password.trim();

        if ("jai".equals(userName) && "1234".equals(password)) {
            Cookie cookie = new Cookie("userName", userName);
            cookie.setMaxAge(30 * 60); // 30 minutes
            response.addCookie(cookie);

            out.println("<html><body>");
            out.println("<h2>Session 6 - Cookie Created</h2>");
            out.println("<p>Hello <b>" + userName + "</b>, you are logged in.</p>");
            out.println("<p>Cookie 'userName' has been created (max age 30 minutes).</p>");
            out.println("<form action='getCookie' method='POST'>");
            out.println("<input type='submit' value='Get Cookie'>");
            out.println("</form>");
            out.println("<p><a href='../session6-login.html'>Back</a> | <a href='../index.html'>Home</a></p>");
            out.println("</body></html>");
        } else {
            out.println("<html><body>");
            out.print("<p style='color:red'>Wrong username or password. (hint: jai / 1234)</p>");
            RequestDispatcher rd = request.getRequestDispatcher("/session6-login.html");
            rd.include(request, response);
            out.println("</body></html>");
        }
    }
}

