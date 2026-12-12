package com.ict.servlet.session8;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/session8/greet")
public class GreetServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String name = request.getParameter("name");
        if (name == null || name.isEmpty()) name = "GUEST";
        out.println("<html><body>");
        out.println("<h2>Filter Demo - Name Transform</h2>");
        out.println("<p>Hello, <b>" + name + "</b>!</p>");
        out.println("<p>(The UpperCaseNameFilter converted the name parameter to upper case before the servlet saw it.)</p>");
        out.println("<form method='get' action='" + request.getContextPath() + "/session8/greet'>");
        out.println("Name: <input name='name' value='student'/> <button type='submit'>Greet</button>");
        out.println("</form>");
        out.println("<p><a href='" + request.getContextPath() + "/index.html'>Home</a></p>");
        out.println("</body></html>");
    }
}
