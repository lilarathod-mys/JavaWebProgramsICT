# Topic 3 - JSP & Servlet Examples (Eclipse + Tomcat)

Runnable JSP + Servlet examples for **Topic 3: JSP and SERVLET** (ICT Training).

## Sessions covered
1. **Forms and Session Management** - login form, HttpSession, logout
2. **Database Connectivity** - JDBC via `DBUtil` (`db-test.jsp`)
3. **CRUD operations in database** - Student create/read/update/delete (`StudentServlet` + `StudentDAO`)
4. **Listing Data on Web Page** - `student-list.jsp`
5. **Adding JSTL support** - JSTL tags in JSPs (`c:forEach`, `c:if`, `c:choose`, `c:out`)
6. **Uploading Files with Servlets and JSP** - multipart upload with `@MultipartConfig`

## Setup (important)
1. **MySQL (local portable install)**: MySQL is set up under `D:\project\softwares\mysql-db`.
   - Initialize (first time): run `D:\project\softwares\mysql-db\init-mysql.ps1`
   - Start server: run `D:\project\softwares\mysql-db\start-mysql.ps1`
   - Create DB/tables/sample data: run `D:\project\softwares\mysql-db\setup-db.ps1`
   - Stop server: run `D:\project\softwares\mysql-db\stop-mysql.ps1`
2. DB credentials are configured in:
   - `src/com/ict/app/util/DBUtil.java` (default: `root` / `root`, db: `ict_jsp_servlet`, port: `3306`)
3. Required JARs in `WebContent/WEB-INF/lib/` (already included):
   - MySQL Connector/J (`mysql-connector-j-8.4.0.jar`)
   - Jakarta JSTL (`jakarta.servlet.jsp.jstl-api-3.0.0.jar` + `jakarta.servlet.jsp.jstl-3.0.1.jar`)
4. Import into Eclipse: `File > Import > Existing Projects into Workspace`.
5. Run on Tomcat 11.
6. Open: `http://localhost:8080/Topic3_JSP_Servlet_Examples/`

## Demo login
- Username: `admin`
- Password: `admin123`

## Notes
- Target: Apache Tomcat 11 (Jakarta Servlet). 
- Java 8+.
- The upload folder is created under the deployed webapp (`/uploads`).
- MySQL connector JAR is already present in `WebContent/WEB-INF/lib/`. If you use a different MySQL version/port, update `DBUtil.java`.


## DB commands

mysql -u root -p (password is root)

-- Show all databases
SHOW DATABASES;

-- Select/use a database
USE ict_jsp_servlet;

-- Show current database
SELECT DATABASE();

-- List tables in current database
SHOW TABLES;

SELECT * FROM students;

