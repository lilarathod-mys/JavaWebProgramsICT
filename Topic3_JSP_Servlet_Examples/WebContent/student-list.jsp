<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%
  if (session.getAttribute("username") == null) {
      response.sendRedirect(request.getContextPath() + "/login.jsp?msg=Please+login+first");
      return;
  }
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Student List</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 30px; }
    table { border-collapse: collapse; width: 100%; max-width: 900px; }
    th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
    th { background: #f3f3f3; }
    .top { display:flex; justify-content:space-between; align-items:center; max-width:900px; }
    .msg { color: green; }
    .actions a { margin-right: 8px; }
  </style>
</head>
<body>
  <div class="top">
    <h2>Session 3/4/5: Student List (CRUD + JSTL)</h2>
    <div>
      <a href="${pageContext.request.contextPath}/home.jsp">Home</a> |
      <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
  </div>

  <c:if test="${not empty param.msg}">
    <p class="msg">${param.msg}</p>
  </c:if>

  <p><a href="${pageContext.request.contextPath}/students?action=new">+ Add New Student</a></p>

  <c:choose>
    <c:when test="${empty students}">
      <p>No students found. Add one.</p>
    </c:when>
    <c:otherwise>
      <table>
        <tr>
          <th>ID</th>
          <th>Name</th>
          <th>Email</th>
          <th>Course</th>
          <th>Actions</th>
        </tr>
        <c:forEach var="s" items="${students}">
          <tr>
            <td>${s.id}</td>
            <td><c:out value="${s.name}" /></td>
            <td><c:out value="${s.email}" /></td>
            <td><c:out value="${s.course}" /></td>
            <td class="actions">
              <a href="${pageContext.request.contextPath}/students?action=edit&id=${s.id}">Edit</a>
              <a href="${pageContext.request.contextPath}/students?action=delete&id=${s.id}"
                 onclick="return confirm('Delete this student?');">Delete</a>
            </td>
          </tr>
        </c:forEach>
      </table>
    </c:otherwise>
  </c:choose>

  <p style="margin-top:16px;color:#555;">This page uses JSTL (<code>c:if</code>, <code>c:choose</code>, <code>c:forEach</code>, <code>c:out</code>) for Session 5.</p>
</body>
</html>

