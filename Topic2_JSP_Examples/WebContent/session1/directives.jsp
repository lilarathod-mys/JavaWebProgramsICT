<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.Date,java.util.List,java.util.Arrays" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 1 - Directives</title></head>
<body>
  <%@ include file="header.jsp" %>

  <h2>Session 1: JSP Directives</h2>

  <h3>Page Directive</h3>
  <p>This page uses the <code>page</code> directive to import Java classes.</p>
  <p>Current date: <%= new Date() %></p>
  <%
    List<String> topics = Arrays.asList("Servlet", "JSP", "MVC", "JSTL");
  %>
  <p>Topics:</p>
  <ul>
    <% for (String t : topics) { %>
      <li><%= t %></li>
    <% } %>
  </ul>

  <h3>Include Directive</h3>
  <p>The header above was included using <code>&lt;%@ include file="header.jsp" %&gt;</code>.</p>
  <p>The include directive inserts the content at translation time (static include).</p>

  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>
