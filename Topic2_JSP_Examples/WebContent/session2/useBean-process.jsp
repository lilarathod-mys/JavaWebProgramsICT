<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 2 - useBean Result</title></head>
<body>
  <h2>Session 2: useBean Result</h2>

  <jsp:useBean id="u" class="com.ict.jsp.User" scope="session" />
  <jsp:setProperty property="*" name="u" />

  <p>Record saved in bean (scope=session):</p>
  <table border="1" cellpadding="6">
    <tr><th>Name</th><td><jsp:getProperty property="name" name="u" /></td></tr>
    <tr><th>Password</th><td><jsp:getProperty property="password" name="u" /></td></tr>
    <tr><th>Email</th><td><jsp:getProperty property="email" name="u" /></td></tr>
  </table>

  <p><a href="useBean-show.jsp">View bean on another page (session scope)</a></p>
  <p><a href="useBean-form.jsp">Back to form</a> | <a href="../index.jsp">Home</a></p>
</body>
</html>
