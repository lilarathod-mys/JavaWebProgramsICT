<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 2 - useBean Form</title></head>
<body>
  <h2>Session 2: JSP Action Elements - useBean / setProperty / getProperty</h2>
  <form action="useBean-process.jsp" method="post">
    <table>
      <tr><td>Name:</td><td><input type="text" name="name" required></td></tr>
      <tr><td>Password:</td><td><input type="password" name="password" required></td></tr>
      <tr><td>Email:</td><td><input type="email" name="email" required></td></tr>
      <tr><td></td><td><input type="submit" value="Register"></td></tr>
    </table>
  </form>
  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>
