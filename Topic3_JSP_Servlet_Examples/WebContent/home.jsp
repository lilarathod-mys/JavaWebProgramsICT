<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%
  // Session guard (Session 1: Forms and Session management)
  if (session.getAttribute("username") == null) {
      response.sendRedirect(request.getContextPath() + "/login.jsp?msg=Please+login+first");
      return;
  }
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Home - Topic 3</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 30px; }
    .card { border:1px solid #ccc; padding: 12px 16px; margin: 10px 0; border-radius:6px; }
    .top { display:flex; justify-content:space-between; align-items:center; }
  </style>
</head>
<body>
  <div class="top">
    <h2>Topic 3: JSP & Servlet Examples</h2>
    <div>
      Logged in as: <b>${sessionScope.username}</b> |
      <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
  </div>

  <div class="card">
    <h3>Session 1 - Forms and Session Management</h3>
    <p>Login form posts to <code>LoginServlet</code>, session stores username, logout invalidates session.</p>
    <p><a href="login.jsp">Login page</a></p>
  </div>

  <div class="card">
    <h3>Session 2 - Database Connectivity</h3>
    <p>JDBC connection via <code>DBUtil</code> (MySQL). Configure DB credentials in <code>com.ict.app.util.DBUtil</code>.</p>
    <p><a href="db-test.jsp">Test DB Connection</a></p>
  </div>

  <div class="card">
    <h3>Session 3 - CRUD Operations in Database</h3>
    <p>Student CRUD using <code>StudentServlet</code> + <code>StudentDAO</code> (PreparedStatement).</p>
    <p><a href="${pageContext.request.contextPath}/students?action=list">Manage Students</a></p>
  </div>

  <div class="card">
    <h3>Session 4 - Listing Data on Web Page</h3>
    <p>Student list is rendered on a JSP page from servlet data.</p>
    <p><a href="${pageContext.request.contextPath}/students?action=list">View Student List</a></p>
  </div>

  <div class="card">
    <h3>Session 5 - Adding JSTL Support</h3>
    <p>List page uses JSTL (<code>c:forEach</code>, <code>c:if</code>, <code>c:out</code>). Add <code>jakarta.servlet.jsp.jstl-api-3.0.0.jar + jakarta.servlet.jsp.jstl-3.0.1.jar</code> to <code>WEB-INF/lib</code>.</p>
  </div>

  <div class="card">
    <h3>Session 6 - Uploading Files with Servlets and JSP</h3>
    <p>Multipart upload using <code>@MultipartConfig</code>.</p>
    <p><a href="upload.jsp">Upload a File</a></p>
  </div>
</body>
</html>

