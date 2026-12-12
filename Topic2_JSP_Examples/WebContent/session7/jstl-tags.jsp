<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 7 - JSTL Tags</title></head>
<body>
  <h2>Session 7: JSTL Core Tags</h2>

  <h3>c:choose / c:when / c:otherwise</h3>
  <c:set var="score" value="82" />
  <p>Score: ${score}</p>
  <c:choose>
    <c:when test="${score >= 90}"><p>Grade: A</p></c:when>
    <c:when test="${score >= 75}"><p>Grade: B</p></c:when>
    <c:when test="${score >= 50}"><p>Grade: C</p></c:when>
    <c:otherwise><p>Grade: F</p></c:otherwise>
  </c:choose>

  <h3>c:forTokens</h3>
  <c:set var="csv" value="Java,Servlet,JSP,JDBC,Spring" />
  <p>Input: ${csv}</p>
  <ul>
    <c:forTokens items="${csv}" delims="," var="token">
      <li>${token}</li>
    </c:forTokens>
  </ul>

  <h3>c:url and c:param</h3>
  <c:url var="myUrl" value="jstl-tags.jsp">
    <c:param name="source" value="jstl" />
  </c:url>
  <p>Generated URL: ${myUrl}</p>
  <p><a href="${myUrl}">Open with param</a></p>
  <p>source param = ${param.source}</p>

  <h3>c:catch</h3>
  <c:catch var="err">
    <%= 10 / 0 %>
  </c:catch>
  <c:if test="${not empty err}">
    <p style="color:red">Caught exception: ${err}</p>
  </c:if>

  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>

