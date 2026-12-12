package com.ict.servlet.session5;

import java.io.IOException;
import java.util.Date;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;

/**
 * Session 5: Working with Filters
 * A simple logging/timing filter that runs before and after the target servlet.
 */
@WebFilter("/session5/*")
public class LoggingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("[LoggingFilter] initialized");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        long before = System.currentTimeMillis();
        System.out.println("[LoggingFilter] BEFORE request at " + new Date());

        // pass the request along the filter chain
        chain.doFilter(request, response);

        long after = System.currentTimeMillis();
        System.out.println("[LoggingFilter] AFTER request. Total time = " + (after - before) + " ms");
    }

    @Override
    public void destroy() {
        System.out.println("[LoggingFilter] destroyed");
    }
}

