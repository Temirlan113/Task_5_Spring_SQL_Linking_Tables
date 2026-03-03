package com.example.task_3_SQL;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnector {

    private static Connection connection;
    private static String login = "postgres";
    private static String password = "satorugod1";
    private static String url = "jdbc:postgresql://localhost:5432/SQL_Task1?currentSchema=orda1";

    static {
        try {
            Class.forName("org.postgresql.Driver");
            connection = DriverManager.getConnection(url, login, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
