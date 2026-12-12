package com.ict.servlet.session9;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/session9/showCookie")
public class ShowCookieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body><h2>Cookies from Request</h2>");
        Cookie[] cookies = request.getCookies();
        if (cookies == null || cookies.length == 0) {
            out.println("<p>No cookies found.</p>");
        } else {
            out.println("<ul>");
            for (Cookie c : cookies) {
                out.println("<li><b>" + c.getName() + "</b> = " + c.getValue() + "</li>");
            }
            out.println("</ul>");
        }
        out.println("<p><a href='" + request.getContextPath() + "/session9-cookie.html'>Back</a> | ");
        out.println("<a href='" + request.getContextPath() + "/session9/clearCookie'>Clear Cookie</a></p>");
        out.println("</body></html>");
    }
}
