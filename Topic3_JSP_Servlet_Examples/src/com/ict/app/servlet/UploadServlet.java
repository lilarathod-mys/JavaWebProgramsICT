package com.ict.app.servlet;

import java.io.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

/**
 * Session 6: Uploading files with Servlets and JSP.
 * Uses @MultipartConfig (Servlet 3.0+).
 */
@WebServlet("/upload")
@MultipartConfig(fileSizeThreshold = 1024 * 1024,      // 1 MB
        maxFileSize = 1024 * 1024 * 10,                 // 10 MB
        maxRequestSize = 1024 * 1024 * 15)              // 15 MB
public class UploadServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        // Ensure uploads directory exists (under deployed webapp)
        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        StringBuilder report = new StringBuilder();
        for (Part part : request.getParts()) {
            String fileName = getFileName(part);
            if (fileName == null || fileName.trim().isEmpty()) {
                continue; // form field, not a file
            }
            String safeName = new File(fileName).getName(); // avoid path traversal
            String savePath = uploadPath + File.separator + safeName;
            part.write(savePath);
            report.append("<li>").append(escape(safeName))
                  .append(" (" ).append(part.getSize()).append(" bytes) -> ").append(escape(savePath)).append("</li>");
        }

        request.setAttribute("message", "File upload completed.");
        request.setAttribute("report", report.toString());
        request.getRequestDispatcher("/upload-result.jsp").forward(request, response);
    }

    private String getFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        if (contentDisp == null) return null;
        for (String token : contentDisp.split(";")) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf('=') + 1).trim().replace("\"", "");
            }
        }
        return null;
    }

    private String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}

