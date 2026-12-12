# Java Web Programs (ICT Training) - Stage 2

This folder contains Eclipse-importable **Dynamic Web Projects** for the Stage 2 PPTs:

- Topic1_Servlet_Examples  (Servlet sessions 1-7)
- Topic2_JSP_Examples      (JSP sessions 1-8)
- Topic3_JSP_Servlet_Examples (JSP+Servlet sessions 1-6)

## How to import in Eclipse
1. Eclipse: **File > Import > Existing Projects into Workspace**
2. Root directory: D:\project\sourceCode\JavaWebProgramsICT
3. Select all projects and Finish.
4. Ensure **Apache Tomcat 9.0** runtime is configured.
5. Right click a project > **Run As > Run on Server**.

## Important dependencies (manual)
Some examples need jars placed in the project's WebContent/WEB-INF/lib/:

- **Topic2 & Topic3 (JSTL pages):** jakarta.servlet.jsp.jstl-api-3.0.0.jar + jakarta.servlet.jsp.jstl-3.0.1.jar (for Tomcat 11 / Jakarta namespace)
- **Topic3 (DB examples):** MySQL Connector/J (mysql-connector-j-8.x.x.jar)

Also configure DB credentials in:
Topic3_JSP_Servlet_Examples/src/com/ict/app/util/DBUtil.java
and run Topic3_JSP_Servlet_Examples/database.sql in MySQL.

## Default URLs (after running on Tomcat)
- http://localhost:8080/Topic1_Servlet_Examples/
- http://localhost:8080/Topic2_JSP_Examples/
- http://localhost:8080/Topic3_JSP_Servlet_Examples/

## Notes
- Projects target **Tomcat 9 (Servlet 3.1 / javax.*)** and Java 8.
- If you use Tomcat 10+, switch to Jakarta (jakarta.*) APIs and Jakarta JSTL jars.

