<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<p><b>Fragment:</b> <%= request.getParameter("msg") %></p>
<p>Time inside fragment: <%= new java.util.Date() %></p>
