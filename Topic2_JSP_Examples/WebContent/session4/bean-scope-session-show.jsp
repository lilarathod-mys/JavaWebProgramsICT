<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 4 - Session Bean (show)</title></head>
<body>
  <h2>Session 4: Session Bean - Another Page</h2>
  <jsp:useBean id="user" class="com.ict.jsp.User" scope="session" />
  <p>Name: <jsp:getProperty name="user" property="name" /></p>
  <p>Email: <jsp:getProperty name="user" property="email" /></p>
  <p><em>If you set values on the previous page, they appear here because scope is session.</em></p>
  <p><a href="bean-scope-session.jsp">Back</a> | <a href="../index.jsp">Home</a></p>
</body>
</html>
