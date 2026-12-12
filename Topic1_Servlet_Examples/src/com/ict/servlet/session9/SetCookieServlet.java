package com.ict.servlet.session9;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/session9/setCookie")
public class SetCookieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        if (username == null || username.trim().isEmpty()) username = "guest";
        Cookie cookie = new Cookie("username", username.trim());
        cookie.setMaxAge(60 * 60); // 1 hour
        cookie.setPath(request.getContextPath());
        cookie.setHttpOnly(true);
        response.addCookie(cookie);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body><h2>Cookie Set</h2>");
        out.println("<p>Cookie 'username' = <b>" + username + "</b> (maxAge=1 hour)</p>");
        out.println("<p><a href='" + request.getContextPath() + "/session9/showCookie'>Show Cookie</a></p>");
        out.println("<p><a href='" + request.getContextPath() + "/session9-cookie.html'>Back</a></p>");
        out.println("</body></html>");
    }
}
