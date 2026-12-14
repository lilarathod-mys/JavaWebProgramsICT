# Topic 3 - JSP & Servlet Examples (Eclipse + Tomcat)

Login flow (LoginServlet.java
1. http://localhost:8080/Topic3_JSP_Servlet_Examples/ opens login.jsp (as web.xml has <welcome-file>login.jsp</welcome-file>
2. On click of login it calls http://localhost:8080/Topic3_JSP_Servlet_Examples/login --> LoginServlet --> doGet() method to show login.jsp
3. On submit of login form , it calls   doPost() method on LoginServlet . this will login if user/password is correct and show home.jsp.


Student CRUD flow (StudentServlet.java)

**Pre-condition (session guard):**student-list.jsp /student-form.jsp checksession.username. If not logged in, they redirect tologin.jsp?msg=Please+login+first. (Login first viaLoginServlet /admin /admin123.)

1. **Open Student module (list page)**
   - URL:http://localhost:8080/Topic3_JSP_Servlet_Examples/students?action=list  
    
   - Calls StudentServlet (@WebServlet("/students")) →doGet()
   -action=list →list() →dao.findAll() → setsrequest.setAttribute("students", students) → forwards to student-list.jsp
   -student-list.jsp displays rows using JSTL (c:forEach,c:out) and shows action links (Edit/Delete).

2. **Add new student (open form)**
   - Click “+ Add New Student” on student-list.jsp
   - URL:http://localhost:8080/Topic3_JSP_Servlet_Examples/students?action=new
   -StudentServlet.doGet() →action=new → forwards to student-form.jsp (empty form, mode = insert).

3. **Save new student (insert)**
   - Submit the form on student-form.jsp (methodPOST, action/students)
   - Form sends hidden action=insert +name,email,course
   - CallsStudentServlet.doPost() →action=insert →insert()
   -insert() reads parameters, creates Student, calls dao.insert(s), then redirects:
    response.sendRedirect(.../students?action=list&msg=Student+added)
   - Browser follows redirect → Step 1 runs again and list shows the new row + message.

4. **Edit student (open form with existing data)**
   - Click “Edit” for a row instudent-list.jsp
   - URL:http://localhost:8080/Topic3_JSP_Servlet_Examples/students?action=edit&id=<id>
   -StudentServlet.doGet() →action=edit →showEdit()
   -showEdit() readsid, callsdao.findById(id), setsrequest.setAttribute("student", existing), forwards tostudent-form.jsp
   -student-form.jsp detects edit mode (${not empty student}) and pre-fills values; hidden fields becomeaction=update andid.

5. **Update student**
   - Submit the edit form (methodPOST, action/students)
   - Form sendsaction=update +id +name +email +course
   - CallsStudentServlet.doPost() →action=update →update()
   -update() reads parameters, callsdao.update(s), then redirects:
    .../students?action=list&msg=Student+updated
   - Redirect loads the refreshed list.

6. **Delete student**
   - Click “Delete” for a row (JSconfirm() first)
   - URL:http://localhost:8080/Topic3_JSP_Servlet_Examples/students?action=delete&id=<id>
   -StudentServlet.doGet() →action=delete →delete()
   -delete() reads id, calls dao.delete(id), then redirects:
    .../students?action=list&msg=Student+deleted
   - Redirect loads the refreshed list.
   
   
   

**Servlet/DAO notes**
-StudentServlet.init() runs once on first load: createsStudentDAO and callscreateTableIfNotExists() (CREATE TABLE IF NOT EXISTS students ...).
-StudentDAO uses JDBCPreparedStatement for CRUD (insert/update/delete/findById/findAll).
- Console logs (Tomcat/Eclipse) show the actual SQL:[DB] Connecting ... and[SQL][action] ... /params=... /rows=... (fromDBUtil /StudentDAO).


Runnable JSP + Servlet examples for **Topic 3: JSP and SERVLET** (ICT Training).

## Sessions covered
1. **Forms and Session Management** - login form, HttpSession, logout
2. **Database Connectivity** - JDBC viaDBUtil (db-test.jsp)
3. **CRUD operations in database** - Student create/read/update/delete (StudentServlet +StudentDAO)
4. **Listing Data on Web Page** -student-list.jsp
5. **Adding JSTL support** - JSTL tags in JSPs (c:forEach,c:if,c:choose,c:out)
6. **Uploading Files with Servlets and JSP** - multipart upload with@MultipartConfig

## Setup (important)
1. **MySQL (local portable install)**: MySQL is set up underD:\project\softwares\mysql-db.
   - Initialize (first time): runD:\project\softwares\mysql-db\init-mysql.ps1
   - Start server: runD:\project\softwares\mysql-db\start-mysql.ps1
   - Create DB/tables/sample data: runD:\project\softwares\mysql-db\setup-db.ps1
   - Stop server: runD:\project\softwares\mysql-db\stop-mysql.ps1
2. DB credentials are configured in:
   -src/com/ict/app/util/DBUtil.java (default:root /root, db:ict_jsp_servlet, port:3306)
3. Required JARs inWebContent/WEB-INF/lib/ (already included):
   - MySQL Connector/J (mysql-connector-j-8.4.0.jar)
   - Jakarta JSTL (jakarta.servlet.jsp.jstl-api-3.0.0.jar +jakarta.servlet.jsp.jstl-3.0.1.jar)
4. Import into Eclipse:File > Import > Existing Projects into Workspace.
5. Run on Tomcat 11.
6. Open:http://localhost:8080/Topic3_JSP_Servlet_Examples/

## Demo login
- Username:admin
- Password:admin123

## Notes
- Target: Apache Tomcat 11 (Jakarta Servlet). 
- Java 8+.
- The upload folder is created under the deployed webapp (/uploads).
- MySQL connector JAR is already present inWebContent/WEB-INF/lib/. If you use a different MySQL version/port, updateDBUtil.java.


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

