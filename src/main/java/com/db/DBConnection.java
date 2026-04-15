package com.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection conn = null;

        try {
            // ✅ MariaDB Driver
            Class.forName("org.mariadb.jdbc.Driver");

            conn = DriverManager.getConnection(
                "jdbc:mariadb://localhost:3306/student_db1",
                "root",
                ""   // ✅ your password is empty
            );

            System.out.println("✅ MariaDB Connected Successfully");

        } catch (Exception e) {
            System.out.println("❌ MariaDB Connection Failed");
            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }

        return conn;
    }
}