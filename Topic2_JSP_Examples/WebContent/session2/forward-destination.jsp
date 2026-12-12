<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Forward Destination</title></head>
<body>
  <h2>Session 2: Forward Destination</h2>
  <p><b>Greeting:</b> <%= request.getAttribute("greeting") %></p>
  <p><b>Name param:</b> <%= request.getParameter("name") %></p>
  <p>This page was reached via <code>jsp:forward</code>.</p>
  <p><a href="forward-demo.jsp">Back</a> | <a href="../index.jsp">Home</a></p>
</body>
</html>
