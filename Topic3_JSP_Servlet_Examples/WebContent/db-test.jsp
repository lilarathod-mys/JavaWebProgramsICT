<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*,com.ict.app.util.DBUtil" %>
<%
  if (session.getAttribute("username") == null) {
      response.sendRedirect(request.getContextPath() + "/login.jsp?msg=Please+login+first");
      return;
  }
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>DB Test</title></head>
<body>
  <h2>Session 2: Database Connectivity Test</h2>
  <%
    try (Connection con = DBUtil.getConnection()) {
        out.println("<p style='color:green'><b>Connected successfully!</b></p>");
        out.println("<p>Database: " + con.getCatalog() + "</p>");
        out.println("<p>Product: " + con.getMetaData().getDatabaseProductName() + "</p>");
    } catch (Exception e) {
        out.println("<p style='color:red'><b>Connection failed.</b></p>");
        out.println("<pre>" + e + "</pre>");
        out.println("<p>Check DBUtil settings and make sure MySQL is running and the JDBC driver jar is in WEB-INF/lib.</p>");
    }
  %>
  <p><a href="home.jsp">Back to Home</a></p>
</body>
</html>
