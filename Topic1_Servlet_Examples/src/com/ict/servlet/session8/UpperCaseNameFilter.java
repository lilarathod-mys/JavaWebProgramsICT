package com.ict.servlet.session8;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import java.io.IOException;

/**
 * PPT: Filters and Listeners (Part 2) - Working with Filters
 * Demonstrates request wrapping: transforms the 'name' parameter to UPPER CASE.
 */
@WebFilter("/session8/greet")
public class UpperCaseNameFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpReq = (HttpServletRequest) request;
        HttpServletRequest wrapped = new HttpServletRequestWrapper(httpReq) {
            @Override
            public String getParameter(String name) {
                String value = super.getParameter(name);
                if ("name".equals(name) && value != null) {
                    return value.trim().toUpperCase();
                }
                return value;
            }
        };
        chain.doFilter(wrapped, response);
    }
}
