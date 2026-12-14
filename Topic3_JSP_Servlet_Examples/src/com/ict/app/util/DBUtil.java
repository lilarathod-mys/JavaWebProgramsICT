package com.ict.app.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Simple JDBC utility for the Topic3 JSP/Servlet demo.
 *
 * Default config is aligned with the local MySQL installed at:
 *   D:\project\softwares\mysql-db
 *
 * Also place mysql-connector-j jar in WebContent/WEB-INF/lib.
 */
public class DBUtil {
    // Update these if your MySQL credentials/port differ.
    private static final String URL =
            "jdbc:mysql://localhost:3306/ict_jsp_servlet"
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("[DB] MySQL driver loaded: com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // For older MySQL driver
            try {
                Class.forName("com.mysql.jdbc.Driver");
                System.out.println("[DB] MySQL driver loaded: com.mysql.jdbc.Driver");
            } catch (ClassNotFoundException ex) {
                System.out.println("[DB] ERROR: MySQL JDBC driver not found. Put mysql-connector-j jar in WEB-INF/lib.");
                ex.printStackTrace();
            }
        }
    }

    public static Connection getConnection() throws SQLException {
        System.out.println("[DB] Connecting to " + URL + " as user=" + USER);
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
