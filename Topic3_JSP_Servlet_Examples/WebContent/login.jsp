<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Login - Topic 3</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 30px; }
    .box { max-width: 420px; padding: 16px; border: 1px solid #ccc; border-radius: 6px; }
    .err { color: #b00020; }
    .msg { color: green; }
    label { display:block; margin-top: 8px; }
    input[type=text], input[type=password] { width: 100%; padding: 8px; box-sizing: border-box; }
    button { margin-top: 12px; padding: 8px 14px; }
  </style>
</head>
<body>
  <h2>Topic 3: JSP & Servlet - Login (Session 1)</h2>
  <div class="box">
    <c:if test="${not empty param.msg}">
      <p class="msg">${param.msg}</p>
    </c:if>
    <c:if test="${not empty error}">
      <p class="err">${error}</p>
    </c:if>
    <form action="${pageContext.request.contextPath}/login" method="post">
      <label>Username</label>
      <input type="text" name="username" value="admin" required>
      <label>Password</label>
      <input type="password" name="password" value="admin123" required>
      <button type="submit">Login</button>
    </form>
    <p><small>Demo credentials: <b>admin / admin123</b></small></p>
  </div>
</body>
</html>

