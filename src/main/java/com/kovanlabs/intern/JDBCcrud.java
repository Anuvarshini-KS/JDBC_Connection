package com.kovanlabs.intern;

import java.sql.*;

public class JDBCcrud {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbcConnection";
        String username = "root";
        String password = "123456";

        try {

            Connection conn = DriverManager.getConnection(url, username, password);

            //Create Table
            String createTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "name VARCHAR(100)," +
                    "email VARCHAR(100))";

            Statement stmt = conn.createStatement();
            stmt.execute(createTable);

            System.out.println("Table Created");

            //Insert User
            String insertQuery = "INSERT INTO users(name,email) VALUES (?,?)";

            PreparedStatement ps = conn.prepareStatement(insertQuery);
            ps.setString(1, "Anu");
            ps.setString(2, "anu@gmail.com");

            ps.executeUpdate();

            System.out.println("User Inserted");

            //Select Users
            String selectQuery = "SELECT * FROM users";

            PreparedStatement ps2 = conn.prepareStatement(selectQuery);

            ResultSet rs = ps2.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");

                System.out.println(id + " " + name + " " + email);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
