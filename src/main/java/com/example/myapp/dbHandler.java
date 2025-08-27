package com.example.myapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class dbHandler extends configs {
    static Connection dbConnection;
    private String userName;

    public static Connection getDbConnection() throws ClassNotFoundException, SQLException {

        String connectionString = "jdbc:mysql://" + dbHost + ":" + dbPort +
                "/" + dbName +
                "?useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8";


        Class.forName("com.mysql.cj.jdbc.Driver");

        dbConnection = DriverManager.getConnection(connectionString, dbUser, dbPass);
        return dbConnection;
    }


    public void signUpUser(User user) {

        String insert = "INSERT INTO " + Const.USER_TABLE + "(" +
                Const.USER_FIRSTNAME + "," + Const.USER_SURNAME + "," +
                Const.USER_USERNAME + "," + Const.USER_PASSWORD + "," +
                Const.USER_LOCATION + "," + Const.USER_GENDER + ")" +
                "VALUES(?,?,?,?,?,?)";

        try (Connection connection = getDbConnection();
             PreparedStatement prSt = connection.prepareStatement(insert)) {

            prSt.setString(1, user.getFirstName());
            prSt.setString(2, user.getSurName());
            prSt.setString(3, user.getUserName());
            prSt.setString(4, user.getPassword());
            prSt.setString(5, user.getLocation());
            prSt.setString(6, user.getGender());

            prSt.executeUpdate();

        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error when adding user: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public boolean getUser(User user){
        Connection connection = null;
        PreparedStatement prSt = null;
        ResultSet resSet = null;

        try {
            connection = getDbConnection();
            String select = "SELECT COUNT(*) FROM " + Const.USER_TABLE + " WHERE " +
                    Const.USER_USERNAME + "=? AND " + Const.USER_PASSWORD + "=?";

            prSt = connection.prepareStatement(select);
            prSt.setString(1, user.getUserName());
            prSt.setString(2, user.getPassword());

            resSet = prSt.executeQuery();

            if (resSet.next()) {
                return resSet.getInt(1) > 0;
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resSet != null) resSet.close();
                if (prSt != null) prSt.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }
}
