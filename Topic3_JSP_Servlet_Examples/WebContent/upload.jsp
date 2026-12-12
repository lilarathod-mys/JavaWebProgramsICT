<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
  if (session.getAttribute("username") == null) {
      response.sendRedirect(request.getContextPath() + "/login.jsp?msg=Please+login+first");
      return;
  }
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>File Upload</title>
  <style>body{font-family:Arial,sans-serif;margin:30px;} .box{border:1px solid #ccc;padding:16px;max-width:520px;border-radius:6px;}</style>
</head>
<body>
  <h2>Session 6: Uploading Files with Servlets and JSP</h2>
  <div class="box">
    <form action="${pageContext.request.contextPath}/upload" method="post" enctype="multipart/form-data">
      <label>Select file to upload:</label><br><br>
      <input type="file" name="file" required><br><br>
      <button type="submit">Upload</button>
    </form>
  </div>
  <p><a href="home.jsp">Back to Home</a></p>
</body>
</html>
