package com.ict.servlet.session4;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Session 4: Understanding Java Beans
 * Demonstrates creating and using a JavaBean from a servlet.
 */
@WebServlet("/session4/beanDemo")
public class BeanDemoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        Employee emp = new Employee();
        try {
            emp.setId(Integer.parseInt(request.getParameter("id")));
        } catch (NumberFormatException e) {
            emp.setId(0);
        }
        emp.setName(request.getParameter("name"));
        emp.setDepartment(request.getParameter("department"));

        // Store bean in request scope and forward to JSP for display
        request.setAttribute("employee", emp);
        request.getRequestDispatcher("/session4-bean-result.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body><p>Use the form to submit employee data.</p>");
        out.println("<p><a href='../session4-bean-form.html'>Go to form</a></p></body></html>");
    }
}

