<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 1 - Scripting Elements</title></head>
<body>
  <h2>Session 1: JSP Scripting Elements</h2>

  <h3>1. Declaration (&lt;%! ... %&gt;)</h3>
  <%! 
    int visitCount = 0;
    public int square(int n) { return n * n; }
  %>
  <p>Declaration defines methods/variables at class level.</p>

  <h3>2. Scriptlet (&lt;% ... %&gt;)</h3>
  <%
    visitCount++;
    String name = request.getParameter("name");
    if (name == null || name.trim().isEmpty()) name = "Student";
    out.println("<p>Hello from scriptlet, <b>" + name + "</b>!</p>");
    out.println("<p>Page visit count (since server start): " + visitCount + "</p>");
  %>

  <h3>3. Expression (&lt;%= ... %&gt;)</h3>
  <p>Current time: <%= new java.util.Date() %></p>
  <p>Square of 7 (using declared method): <%= square(7) %></p>
  <p>Request parameter 'name': <%= request.getParameter("name") %></p>

  <form method="get" action="scripting-elements.jsp">
    <label>Enter your name: <input type="text" name="name"></label>
    <input type="submit" value="Greet">
  </form>

  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>
