package com.bankingmanagementsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class User {
    private static final String url = "jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=bankingSystem;integratedSecurity=true;encrypt=false";
    private static final String username = "Hammad Shaikh";
    private static final String password = "";

    public static void main(String[] args) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        try {
            Connection connection = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}