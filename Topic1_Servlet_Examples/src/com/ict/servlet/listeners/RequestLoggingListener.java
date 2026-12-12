package com.ict.servlet.listeners;

import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpServletRequest;

/**
 * PPT: Filters and Listeners (Part 2)
 * Demonstrates ServletRequestListener (per-request lifecycle events).
 */
@WebListener
public class RequestLoggingListener implements ServletRequestListener {

    @Override
    public void requestInitialized(ServletRequestEvent sre) {
        HttpServletRequest req = (HttpServletRequest) sre.getServletRequest();
        System.out.println("[RequestLoggingListener] Request START: " + req.getMethod() + " " + req.getRequestURI());
        req.setAttribute("requestStartTime", System.currentTimeMillis());
    }

    @Override
    public void requestDestroyed(ServletRequestEvent sre) {
        HttpServletRequest req = (HttpServletRequest) sre.getServletRequest();
        Object start = req.getAttribute("requestStartTime");
        long ms = 0;
        if (start instanceof Long) {
            ms = System.currentTimeMillis() - ((Long) start);
        }
        System.out.println("[RequestLoggingListener] Request END: " + req.getRequestURI() + " (" + ms + " ms)");
    }
}
