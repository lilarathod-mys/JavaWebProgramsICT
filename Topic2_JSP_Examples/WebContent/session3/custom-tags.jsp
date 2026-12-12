<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://ict.example.com/mytags" prefix="m" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 3 - Custom Tags</title></head>
<body>
  <h2>Session 3: Creating Custom Tags</h2>
  <p>This page uses custom tags defined in <code>WEB-INF/tlds/mytags.tld</code>.</p>

  <h3>1. &lt;m:today /&gt; (no attributes)</h3>
  <p>Current date and time: <b><m:today /></b></p>

  <h3>2. &lt;m:cube number="5" /&gt; (with attribute)</h3>
  <p>Cube of 5 = <b><m:cube number="5" /></b></p>
  <p>Cube of 3 = <b><m:cube number="3" /></b></p>

  <h3>3. &lt;m:power number="2" power="5" /&gt;</h3>
  <p>2 ^ 5 = <b><m:power number="2" power="5" /></b></p>
  <p>3 ^ 4 = <b><m:power number="3" power="4" /></b></p>

  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>
