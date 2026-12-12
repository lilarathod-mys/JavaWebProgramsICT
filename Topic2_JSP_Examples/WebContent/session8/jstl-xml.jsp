<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.xml" prefix="x" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Session 8 - JSTL XML</title></head>
<body>
  <h2>Session 8: Working with XML (JSTL XML Tags)</h2>
  <p><strong>Note:</strong> Requires JSTL jars in <code>WEB-INF/lib</code>. Also some Tomcat setups need xalan/serializer jars for XML tags.</p>

  <c:set var="booksXml">
    <books>
      <book>
        <title>Java Servlets</title>
        <author>Author A</author>
        <price>450</price>
      </book>
      <book>
        <title>JSP Complete</title>
        <author>Author B</author>
        <price>399</price>
      </book>
      <book>
        <title>JDBC Mastery</title>
        <author>Author C</author>
        <price>550</price>
      </book>
    </books>
  </c:set>

  <x:parse xml="${booksXml}" var="doc" />

  <h3>First book title (x:out)</h3>
  <p>Title: <x:out select="$doc/books/book[1]/title" /></p>
  <p>Author: <x:out select="$doc/books/book[1]/author" /></p>

  <h3>All books (x:forEach)</h3>
  <table border="1" cellpadding="6">
    <tr><th>Title</th><th>Author</th><th>Price</th></tr>
    <x:forEach select="$doc/books/book" var="b">
      <tr>
        <td><x:out select="$b/title" /></td>
        <td><x:out select="$b/author" /></td>
        <td><x:out select="$b/price" /></td>
      </tr>
    </x:forEach>
  </table>

  <h3>Conditional (x:if)</h3>
  <x:if select="$doc/books/book[price > 500]">
    <p>There is at least one book priced above 500.</p>
  </x:if>

  <p><a href="../index.jsp">Back to Home</a></p>
</body>
</html>

