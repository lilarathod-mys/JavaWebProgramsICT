<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 2 - Bean (session scope)</title></head>
<body>
  <h2>Session 2: Reading Bean from Session Scope</h2>
  <jsp:useBean id="u" class="com.ict.jsp.User" scope="session" />
  <p>Name: <jsp:getProperty property="name" name="u" /></p>
  <p>Password: <jsp:getProperty property="password" name="u" /></p>
  <p>Email: <jsp:getProperty property="email" name="u" /></p>
  <p><em>The same bean instance is available because scope="session".</em></p>
  <p><a href="useBean-form.jsp">Back to form</a> | <a href="../index.jsp">Home</a></p>
</body>
</html>
