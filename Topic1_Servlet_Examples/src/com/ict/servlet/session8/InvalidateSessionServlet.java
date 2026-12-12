package com.ict.servlet.session8;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/session8/invalidateSession")
public class InvalidateSessionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) session.invalidate();
        // create a fresh view (will create a new session in listenerInfo)
        response.sendRedirect(request.getContextPath() + "/session8/listenerInfo");
    }
}
