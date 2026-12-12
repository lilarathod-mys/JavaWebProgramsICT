<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 2 - jsp:include</title></head>
<body>
  <h2>Session 2: jsp:include action demo</h2>
  <p>The box below is included at request time using <code>&lt;jsp:include&gt;</code>:</p>
  <div style="border:1px solid #888; padding:10px; margin:10px 0;">
    <jsp:include page="include-fragment.jsp">
      <jsp:param name="msg" value="Hello from jsp:include!" />
    </jsp:include>
  </div>
  <p><em>Difference: include directive is static (translation time); jsp:include is dynamic (request time).</em></p>
  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>
