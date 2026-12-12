package com.ict.servlet.listeners;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * PPT: Filters and Listeners (Part 1)
 * Tracks active sessions using HttpSessionListener.
 */
@WebListener
public class SessionCountListener implements HttpSessionListener {

    private static final AtomicInteger ACTIVE = new AtomicInteger();

    public static int getActiveSessions() {
        return ACTIVE.get();
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        int n = ACTIVE.incrementAndGet();
        System.out.println("[SessionCountListener] Session created: " + se.getSession().getId()
                + " | active=" + n);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        int n = ACTIVE.decrementAndGet();
        if (n < 0) {
            ACTIVE.set(0);
            n = 0;
        }
        System.out.println("[SessionCountListener] Session destroyed: " + se.getSession().getId()
                + " | active=" + n);
    }
}
