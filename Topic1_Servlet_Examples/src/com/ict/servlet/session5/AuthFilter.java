package com.ict.servlet.session5;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;

/**
 * Session 5: Working with Filters
 * Authentication filter: only allows access when password equals "admin".
 */
@WebFilter("/session5/admin")
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException { }

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        String password = req.getParameter("password");

        if (password != null && password.equals("admin")) {
            chain.doFilter(req, resp); // forward to AdminServlet
        } else {
            resp.setContentType("text/html");
            PrintWriter out = resp.getWriter();
            out.print("<p style='color:red'>Username or password error! (hint: password is 'admin')</p>");
            RequestDispatcher rd = req.getRequestDispatcher("/session5-login.html");
            rd.include(req, resp);
        }
    }

    @Override
    public void destroy() { }
}

