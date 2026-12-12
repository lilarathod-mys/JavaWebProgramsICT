package com.ict.servlet.session3;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Session 3: Life Cycle of Servlet
 * Demonstrates init(), service/doGet(), and destroy() lifecycle methods.
 * Check the Tomcat console/logs to see lifecycle messages.
 */
@WebServlet("/session3/lifecycle")
public class LifeCycleServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private int hitCount;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        hitCount = 0;
        System.out.println("[LifeCycleServlet] init() called - servlet initialized.");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        hitCount++;
        System.out.println("[LifeCycleServlet] doGet() called - handling request #" + hitCount);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Session 3 - Servlet Life Cycle</h2>");
        out.println("<p><b>Servlet class:</b> " + getClass().getName() + "</p>");
        out.println("<p><b>Servlet name:</b> " + getServletName() + "</p>");
        out.println("<p><b>Initialized at (approx):</b> server startup / first request</p>");
        out.println("<p><b>Current time:</b> " + new Date() + "</p>");
        out.println("<p><b>Hit count (in-memory):</b> " + hitCount + "</p>");
        out.println("<h3>Lifecycle stages</h3>");
        out.println("<ol>");
        out.println("<li><b>init()</b> - called once when servlet is loaded.</li>");
        out.println("<li><b>service()/doGet()/doPost()</b> - called for each request.</li>");
        out.println("<li><b>destroy()</b> - called once when servlet is taken out of service.</li>");
        out.println("</ol>");
        out.println("<p>Refresh this page and watch the Tomcat console for lifecycle logs.</p>");
        out.println("<p><a href='../index.html'>Back to Home</a></p>");
        out.println("</body></html>");
    }

    @Override
    public void destroy() {
        System.out.println("[LifeCycleServlet] destroy() called - servlet is being destroyed. Total hits: " + hitCount);
    }
}

