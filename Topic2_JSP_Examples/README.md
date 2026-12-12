# Topic 2 - JSP Examples (Eclipse + Tomcat)

Runnable JSP examples for **Topic 2: JSP** (ICT Training).

## Sessions covered
1. **Elements and Directives** - scripting elements, page/include directives
2. **Action Elements** - `jsp:useBean`, `jsp:setProperty`, `jsp:getProperty`, `jsp:forward`, `jsp:include`
3. **Creating Custom Tags** - tag handler classes + TLD (`today`, `cube`, `power`)
4. **Using Beans** - bean scopes (page, session)
5. **JSTL Introduction** - core tags (`c:set`, `c:out`, `c:if`, `c:forEach`)
6. **JSP Expression Language** - EL params, implicit objects, operators
7. **JSTL Tags** - `c:choose`, `c:forTokens`, `c:url`, `c:catch`
8. **Working with XML** - JSTL XML tags (`x:parse`, `x:out`, `x:forEach`)

## How to run
1. Import into Eclipse: `File > Import > Existing Projects into Workspace` and select this folder.
2. Configure Apache Tomcat 9 runtime in Eclipse.
3. Run on Server.
4. Open: `http://localhost:8080/Topic2_JSP_Examples/`

## JSTL dependency (required for Sessions 5, 7, 8)
Download `jakarta.servlet.jsp.jstl-api-3.0.0.jar + jakarta.servlet.jsp.jstl-3.0.1.jar` and place it in `WebContent/WEB-INF/lib/`.
- Maven coords (for reference): `jakarta.servlet:jstl:1.2`
- If using Jakarta Tomcat 10+, use the Jakarta JSTL jars instead.

## Notes
- Target: Tomcat 9 (jakarta.servlet / JSP 2.3).
- Java 1.8+.

