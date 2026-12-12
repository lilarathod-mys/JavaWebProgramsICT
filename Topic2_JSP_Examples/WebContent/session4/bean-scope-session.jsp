<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 4 - Bean Scope (session)</title></head>
<body>
  <h2>Session 4: Using Beans - Session Scope (Step 1)</h2>
  <form method="post" action="bean-scope-session.jsp">
    <label>Name: <input type="text" name="name" required></label><br><br>
    <label>Email: <input type="email" name="email" required></label><br><br>
    <input type="submit" value="Store in Session Bean">
  </form>

  <jsp:useBean id="user" class="com.ict.jsp.User" scope="session" />
  <%
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    if (name != null && !name.trim().isEmpty()) {
  %>
      <jsp:setProperty name="user" property="name" param="name" />
      <jsp:setProperty name="user" property="email" param="email" />
      <p style="color:green">Bean stored in session.</p>
  <% } %>

  <h3>Current session bean values</h3>
  <p>Name: <jsp:getProperty name="user" property="name" /></p>
  <p>Email: <jsp:getProperty name="user" property="email" /></p>

  <p><a href="bean-scope-session-show.jsp">Open another page (reads same session bean)</a></p>
  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>
