<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 4 - Bean Scope (page)</title></head>
<body>
  <h2>Session 4: Using Beans - Page Scope</h2>
  <jsp:useBean id="user" class="com.ict.jsp.User" scope="page" />
  <jsp:setProperty name="user" property="name" value="PageScopeUser" />
  <jsp:setProperty name="user" property="email" value="page@example.com" />

  <p>Name: <jsp:getProperty name="user" property="name" /></p>
  <p>Email: <jsp:getProperty name="user" property="email" /></p>

  <p><em>Scope is <b>page</b>, so the bean is available only on this page/request rendering.</em></p>
  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>
