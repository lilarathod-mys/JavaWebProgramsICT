<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
  if (session.getAttribute("username") == null) {
      response.sendRedirect(request.getContextPath() + "/login.jsp?msg=Please+login+first");
      return;
  }
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Upload Result</title></head>
<body>
  <h2>Upload Result</h2>
  <p style="color:green">${message}</p>
  <h3>Uploaded files</h3>
  <ul>
    ${report}
  </ul>
  <p><a href="upload.jsp">Upload another</a> | <a href="home.jsp">Home</a></p>
</body>
</html>
