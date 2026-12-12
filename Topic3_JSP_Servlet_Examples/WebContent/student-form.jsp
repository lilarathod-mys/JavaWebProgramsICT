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
  <title>Student Form</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 30px; }
    label { display:block; margin-top:8px; }
    input[type=text], input[type=email] { width: 320px; padding: 8px; }
    button { margin-top: 12px; padding: 8px 14px; }
  </style>
</head>
<body>
  <h2>Session 3: Student Form (Create / Update)</h2>

  <c:set var="isEdit" value="${not empty student}" />
  <form action="${pageContext.request.contextPath}/students" method="post">
    <input type="hidden" name="action" value="${isEdit ? 'update' : 'insert'}" />
    <c:if test="${isEdit}">
      <input type="hidden" name="id" value="${student.id}" />
    </c:if>

    <label>Name</label>
    <input type="text" name="name" value="${student.name}" required>

    <label>Email</label>
    <input type="email" name="email" value="${student.email}" required>

    <label>Course</label>
    <input type="text" name="course" value="${student.course}" required>

    <br>
    <button type="submit">${isEdit ? 'Update' : 'Save'}</button>
    <a href="${pageContext.request.contextPath}/students?action=list">Cancel</a>
  </form>
</body>
</html>

