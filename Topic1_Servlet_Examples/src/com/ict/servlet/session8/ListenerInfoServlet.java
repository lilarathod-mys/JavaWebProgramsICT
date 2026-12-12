package com.ict.servlet.session8;

import com.ict.servlet.listeners.SessionCountListener;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

/**
 * PPT: Filters and Listeners (Part 1 & 2)
 * Shows info from listeners (app start time, active session count).
 */
@WebServlet("/session8/listenerInfo")
public class ListenerInfoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Object start = getServletContext().getAttribute("appStartTime");
        HttpSession session = request.getSession(); // creates a session (triggers HttpSessionListener)

        out.println("<html><body>");
        out.println("<h2>Listener Demo (Session 8)</h2>");
        out.println("<p><b>App start time (from ServletContextListener):</b> " + start + "</p>");
        out.println("<p><b>Active sessions (from HttpSessionListener):</b> " + SessionCountListener.getActiveSessions() + "</p>");
        out.println("<p><b>Current session ID:</b> " + session.getId() + "</p>");
        out.println("<p><b>Session created at:</b> " + new Date(session.getCreationTime()) + "</p>");
        out.println("<p>Open this page in another browser/incognito to see active session count change.</p>");
        out.println("<p>Check Tomcat console for RequestLoggingListener and session/listener logs.</p>");
        out.println("<p><a href='" + request.getContextPath() + "/session8/createSession'>Create/Refresh Session</a> | ");
        out.println("<a href='" + request.getContextPath() + "/session8/invalidateSession'>Invalidate Session</a> | ");
        out.println("<a href='" + request.getContextPath() + "/index.html'>Home</a></p>");
        out.println("</body></html>");
    }
}
