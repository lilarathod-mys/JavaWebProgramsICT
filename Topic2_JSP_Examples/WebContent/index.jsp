<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Topic 2 - JSP Examples</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 30px; line-height: 1.5; }
    h1 { color: #1a4d80; }
    .card { border: 1px solid #ccc; padding: 12px 16px; margin: 10px 0; border-radius: 6px; }
    h3 { margin: 0 0 6px 0; }
  </style>
</head>
<body>
  <h1>Topic 2: JSP Examples</h1>
  <p>ICT Training - Java Web Programming (JSP). Run on Apache Tomcat.</p>

  <div class="card">
    <h3>Session 1 - Elements and Directives</h3>
    <ul>
      <li><a href="session1/scripting-elements.jsp">Scripting Elements (scriptlet, expression, declaration)</a></li>
      <li><a href="session1/directives.jsp">Directives (page, include)</a></li>
      <li><a href="session1/header.jsp">Included header (used by directives demo)</a></li>
    </ul>
  </div>

  <div class="card">
    <h3>Session 2 - Action Elements</h3>
    <ul>
      <li><a href="session2/useBean-form.jsp">jsp:useBean / setProperty / getProperty (form)</a></li>
      <li><a href="session2/forward-demo.jsp">jsp:forward demo</a></li>
      <li><a href="session2/include-action.jsp">jsp:include action demo</a></li>
    </ul>
  </div>

  <div class="card">
    <h3>Session 3 - Creating Custom Tags</h3>
    <ul>
      <li><a href="session3/custom-tags.jsp">Custom Tags (today, cube, power)</a></li>
    </ul>
  </div>

  <div class="card">
    <h3>Session 4 - Using Beans</h3>
    <ul>
      <li><a href="session4/bean-scope-page.jsp">Bean scope: page</a></li>
      <li><a href="session4/bean-scope-session.jsp">Bean scope: session (step 1)</a></li>
    </ul>
  </div>

  <div class="card">
    <h3>Session 5 - JSTL Introduction</h3>
    <p><em>Requires JSTL jars in WEB-INF/lib (jakarta.servlet.jsp.jstl-api-3.0.0.jar + jakarta.servlet.jsp.jstl-3.0.1.jar). See README.</em></p>
    <ul>
      <li><a href="session5/jstl-core.jsp">JSTL Core intro (c:out, c:set, c:if, c:forEach)</a></li>
    </ul>
  </div>

  <div class="card">
    <h3>Session 6 - JSP Expression Language</h3>
    <ul>
      <li><a href="session6/el-demo.jsp">EL basics (param, header, implicit objects)</a></li>
    </ul>
  </div>

  <div class="card">
    <h3>Session 7 - JSTL Tags</h3>
    <ul>
      <li><a href="session7/jstl-tags.jsp">JSTL core tags (choose/when/otherwise, forTokens, url)</a></li>
    </ul>
  </div>

  <div class="card">
    <h3>Session 8 - Working with XML</h3>
    <p><em>Requires JSTL jars (standard + jstl) in WEB-INF/lib.</em></p>
    <ul>
      <li><a href="session8/jstl-xml.jsp">JSTL XML tags (x:parse, x:out, x:forEach)</a></li>
    </ul>
  </div>
</body>
</html>

