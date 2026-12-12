# Topic 1 - Servlet Examples (Eclipse + Tomcat)

This project contains runnable examples for **Topic 1: Servlet** from the ICT training material.

## Sessions covered
1. **Basic Understanding of Servlets** - `GenericServlet` and `HttpServlet` examples
2. **Servlet Environment Setup** - form + servlet (doGet/doPost)
3. **Life Cycle of Servlet** - `init()`, `doGet()`, `destroy()` with console logs
4. **Understanding Java Beans** - `Employee` bean used by a servlet + JSP
5. **Working with Filters** - logging filter and authentication filter
6. **Working with Cookies** - create/read/delete cookies
7. **Managing User Session** - `HttpSession` login/profile/logout

## How to import & run in Eclipse
1. Open Eclipse (Enterprise Java / IDE for Enterprise Java Developers).
2. `File > Import > Existing Projects into Workspace`.
3. Select root directory: `D:\project\sourceCode\JavaWebProgramsICT\Topic1_Servlet_Examples`.
4. Make sure Apache Tomcat 9 is configured in Eclipse (`Window > Preferences > Server > Runtime Environments`).
5. Right-click project > `Run As > Run on Server` > choose Tomcat 9.
6. Open: `http://localhost:8080/Topic1_Servlet_Examples/`

## Notes
- Uses Servlet 3.1 annotations (`@WebServlet`, `@WebFilter`) so no manual servlet mapping is required.
- Target runtime: **Apache Tomcat 9.0** (jakarta.servlet API).
- Java: 1.8+.

