<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 5 - JSTL Introduction</title></head>
<body>
  <h2>Session 5: JSTL Introduction (Core Tags)</h2>
  <p><strong>Note:</strong> JSTL requires <code>jakarta.servlet.jsp.jstl-api-3.0.0.jar + jakarta.servlet.jsp.jstl-3.0.1.jar</code> (or JSTL 1.2 jars) in <code>WEB-INF/lib</code>.</p>

  <h3>c:set and c:out</h3>
  <c:set var="name" value="ICT Student" />
  <p>Name: <c:out value="${name}" /></p>
  <p>Default value example: <c:out value="${j}" default="(no value)" /></p>

  <h3>c:if</h3>
  <c:set var="marks" value="45" />
  <p>Marks: <c:out value="${marks}" /></p>
  <c:if test="${marks >= 50}">
    <p style="color:green">Result: Pass</p>
  </c:if>
  <c:if test="${marks < 50}">
    <p style="color:red">Result: Fail</p>
  </c:if>

  <h3>c:forEach</h3>
  <%
    String[] courses = {"Java", "Servlet", "JSP", "Spring"};
    request.setAttribute("courses", courses);
  %>
  <ul>
    <c:forEach var="cname" items="${courses}">
      <li><c:out value="${cname}" /></li>
    </c:forEach>
  </ul>

  <h3>c:forEach with begin/end</h3>
  <p>
    <c:forEach var="i" begin="1" end="5">
      ${i}&nbsp;
    </c:forEach>
  </p>

  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>

