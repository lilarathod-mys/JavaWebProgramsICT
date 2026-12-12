package com.ict.servlet.listeners;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.util.Date;

/**
 * PPT: Filters and Listeners (Part 1)
 * Demonstrates ServletContextListener (application startup/shutdown events).
 */
@WebListener
public class AppStartupListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();
        ctx.setAttribute("appStartTime", new Date());
        System.out.println("[AppStartupListener] Application started at " + new Date());
        System.out.println("[AppStartupListener] Context path: " + ctx.getContextPath());
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("[AppStartupListener] Application stopped at " + new Date());
    }
}
