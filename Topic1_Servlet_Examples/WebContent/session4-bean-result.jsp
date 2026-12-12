<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.ict.servlet.session4.Employee" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Bean Result</title></head>
<body>
  <h2>Session 4 - Java Bean Result</h2>
  <%
    Employee emp = (Employee) request.getAttribute("employee");
    if (emp != null) {
  %>
    <p><b>ID:</b> <%= emp.getId() %></p>
    <p><b>Name:</b> <%= emp.getName() %></p>
    <p><b>Department:</b> <%= emp.getDepartment() %></p>
    <p>The servlet populated the <code>Employee</code> bean and forwarded it to this JSP.</p>
  <% } else { %>
    <p>No employee data found. Please submit the form.</p>
  <% } %>
  <p><a href="session4-bean-form.html">Back to form</a> | <a href="index.html">Home</a></p>
</body>
</html>
