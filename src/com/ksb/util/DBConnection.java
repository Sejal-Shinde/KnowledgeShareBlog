package com.ksb.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // TODO: replace with your Oracle DB credentials & JDBC URL
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private static final String USER = "ksb_user";
    private static final String PASS = "ksb_password";

    static {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
