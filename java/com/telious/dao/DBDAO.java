package com.telious.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/telious";
    private static final String USER = "root";
    private static final String PASSWORD = "Sabin2003";

    public static Connection getConnection() throws SQLException {
        try {
            //  Load MySQL Driver (VERY IMPORTANT)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found!");
            e.printStackTrace();
        }

        //  Get Connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}