package com.ict.servlet.session9;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/session9/clearCookie")
public class ClearCookieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Cookie cookie = new Cookie("username", "");
        cookie.setMaxAge(0); // delete
        cookie.setPath(request.getContextPath());
        response.addCookie(cookie);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body><h2>Cookie Cleared</h2>");
        out.println("<p>Cookie 'username' deleted (maxAge=0).</p>");
        out.println("<p><a href='" + request.getContextPath() + "/session9-cookie.html'>Back</a></p>");
        out.println("</body></html>");
    }
}
