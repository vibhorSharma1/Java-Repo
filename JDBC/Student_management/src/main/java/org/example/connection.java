package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connection {
    //public static  final String Loader_Driver="com.mysql.cj.jdbc.Driver";
    public static  final String URL="jdbc:mysql://localhost:3306/studentdb";
    public static final String User_Name="root";
    public static  final String Password="vibhor@sharma@4311";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,User_Name,Password);
    }
}
