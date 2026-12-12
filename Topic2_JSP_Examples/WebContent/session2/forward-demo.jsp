<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 2 - Forward Demo</title></head>
<body>
  <h2>Session 2: jsp:forward demo</h2>
  <form action="forward-target.jsp" method="get">
    <label>Enter your name: <input type="text" name="name" value="Student"></label>
    <input type="submit" value="Forward">
  </form>
  <p>This form submits to <code>forward-target.jsp</code> which forwards to <code>forward-destination.jsp</code> using <code>&lt;jsp:forward&gt;</code>.</p>
  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>
