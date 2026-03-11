package com.kovanlabs.intern;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCconnection {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbcConnection";
        String username = "root";
        String password = "123456";

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to MySQL database!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
