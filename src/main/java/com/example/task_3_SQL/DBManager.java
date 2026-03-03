package com.example.task_3_SQL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DBManager {

    private static Connection connection;

    static {
        try {
            Class.forName("org.postgresql.Driver");
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/SQL_Task1", "postgres", "satorugod1");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static {

    }

    public static ArrayList<ApplicationRequest> getAllRequests() {
        ArrayList<ApplicationRequest> requests = new ArrayList<>();

        try {
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM orda.requests");

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                ApplicationRequest request = new ApplicationRequest();
                request.setId(resultSet.getLong("id"));
                request.setUserName(resultSet.getString("user_name"));
                request.setCourseName(resultSet.getString("course_name"));
                request.setCommentary(resultSet.getString("commentary"));
                request.setPhone(resultSet.getString("phone"));
                request.setHandled(resultSet.getBoolean("handled"));

                requests.add(request);

            }
            resultSet.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return requests;
    }

    public static void updateRequest(ApplicationRequest request) {
        try {
            PreparedStatement statement = connection.prepareStatement("UPDATE orda.requests SET user_name=?, " + " course_name=?, commentary=?, phone=?, handled=? WHERE id=?");
            statement.setString(1, request.getUserName());
            statement.setString(2, request.getCourseName());
            statement.setString(3, request.getCommentary());
            statement.setString(4, request.getPhone());
            statement.setBoolean(5, request.isHandled());
            statement.setLong(6, request.getId());

            statement.executeUpdate();
            statement.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteRequest(long id) {
        try {
            PreparedStatement statement = connection.prepareStatement("DELETE FROM orda.requests WHERE id=?");
            statement.setLong(1, id);

            statement.executeUpdate();
            statement.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void addRequest(ApplicationRequest req) {
        try {

            PreparedStatement statement = connection.prepareStatement("INSERT INTO orda.requests (user_name, " +
                    "course_name, commentary, phone, handled) VALUES (?, ?, ?, ?, ?)");
            statement.setString(1, req.getUserName());
            statement.setString(2, req.getCourseName());
            statement.setString(3, req.getCommentary());
            statement.setString(4, req.getPhone());
            statement.setBoolean(5, req.isHandled());

            statement.executeUpdate();
            statement.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ApplicationRequest getRequest(Long id) {
        ApplicationRequest request = null;

        try {
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM orda.requests WHERE id = ?");
            statement.setLong(1, id);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                request = new ApplicationRequest();
                request.setId(resultSet.getLong("id"));
                request.setUserName(resultSet.getString("user_name"));
                request.setCourseName(resultSet.getString("course_name"));
                request.setCommentary(resultSet.getString("commentary"));
                request.setPhone(resultSet.getString("phone"));
                request.setHandled(resultSet.getBoolean("handled"));
            }
            resultSet.close();
            statement.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return request;
    }
}
