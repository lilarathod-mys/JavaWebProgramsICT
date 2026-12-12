<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 6 - JSP EL</title></head>
<body>
  <h2>Session 6: JSP Expression Language (EL)</h2>

  <form method="get" action="el-demo.jsp">
    <label>Name: <input type="text" name="name" value="${param.name}"></label>
    <label>City: <input type="text" name="city" value="${param.city}"></label>
    <input type="submit" value="Submit">
  </form>

  <h3>Param values</h3>
  <p>Name: ${param.name}</p>
  <p>City: ${param.city}</p>

  <h3>Implicit objects</h3>
  <p>Context path: ${pageContext.request.contextPath}</p>
  <p>HTTP method: ${pageContext.request.method}</p>
  <p>Header (User-Agent): ${header["User-Agent"]}</p>
  <p>Cookie JSESSIONID: ${cookie.JSESSIONID.value}</p>

  <h3>EL operators</h3>
  <p>5 + 3 = ${5 + 3}</p>
  <p>10 gt 7 = ${10 gt 7}</p>
  <p>empty param.name = ${empty param.name}</p>

  <%
    // set some scoped attributes for demo
    request.setAttribute("course", "Java Web Programming");
    session.setAttribute("trainer", "ICT Faculty");
  %>
  <h3>Scoped attributes</h3>
  <p>Request scope course: ${requestScope.course}</p>
  <p>Session scope trainer: ${sessionScope.trainer}</p>

  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>
