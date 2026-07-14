package com.example.healthbridge;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySqlConnection {

    private static final String URL =
            "jdbc:mysql://mysql5036.site4now.net:3306/db_a5656d_hbridge?useSSL=false&serverTimezone=UTC";

    private static final String USER = "a5656d_hbridge";

    private static final String PASSWORD = "health@surya123";

    public static Connection getConnection() {

        try {

            try {
                Class.forName("com.mysql.jdbc.Driver");
                System.out.println("Driver Loaded");
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }

            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}
