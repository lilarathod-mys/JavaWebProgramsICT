<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
  // You can do processing here before forwarding
  String name = request.getParameter("name");
  if (name == null) name = "Guest";
  request.setAttribute("greeting", "Hello, " + name + " (forwarded)!");
%>
<jsp:forward page="forward-destination.jsp" />
